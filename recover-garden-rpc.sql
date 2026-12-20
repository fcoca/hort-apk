-- =====================================================================
--  RECUPERACIÓ AMB CODI · El meu hort
--
--  Per què: la funció Edge «recover-garden» respon sempre «Error intern
--  de recuperació» (HTTP 500), també amb un codi correcte. Aquesta funció
--  SQL fa la mateixa feina dins la base de dades, sense claus secretes,
--  i l'app la fa servir automàticament quan la funció Edge falla.
--
--  Com s'executa: Supabase -> SQL Editor -> New query -> enganxa aquest
--  text sencer -> Run. Es pot executar més d'una vegada.
-- =====================================================================
create or replace function public.recover_garden(p_hash text) returns jsonb
language plpgsql security definer set search_path = '' as $$
declare
  uid  uuid := auth.uid();
  src  uuid;
  data jsonb;
begin
  if uid is null then
    raise exception 'Cal una sessió anònima vàlida' using errcode = '28000';
  end if;
  if p_hash is null or p_hash !~ '^[0-9a-f]{64}$' then
    raise exception 'El codi de recuperació no és vàlid' using errcode = '22023';
  end if;
  select g.user_id, g.payload into src, data
    from public.garden_sync g where g.recovery_hash = p_hash for update;
  if src is null then
    raise exception 'No hi ha cap hort desat amb aquest codi' using errcode = 'P0002';
  end if;
  -- Trasllada la còpia a la identitat anònima d'aquest dispositiu, perquè
  -- pugui tornar-la a pujar. El codi continua sent el mateix.
  if src <> uid then
    delete from public.garden_sync g where g.user_id = uid;
    update public.garden_sync g set user_id = uid where g.user_id = src;
  end if;
  return data;
end $$;
revoke all on function public.recover_garden(text) from public, anon;
grant execute on function public.recover_garden(text) to authenticated;
