const fs=require("node:fs");
const path=require("node:path");
const root=path.join(__dirname,"..","assets","stitch-fonts");
const dest=path.join(__dirname,"..","assets","fonts");
fs.mkdirSync(dest,{recursive:true});
for(const name of ["lato-regular","lato-bold","crimson-pro","source-code-pro"]){
 const src=path.join(root,name+".ttf.b64");
 const data=Buffer.from(fs.readFileSync(src,"utf8").replace(/\s/g,""),"base64");
 if(data.length<10000)throw Error("Invalid font: "+name);
 fs.writeFileSync(path.join(dest,name+".ttf"),data);
}
console.log("Stitch fonts prepared");
