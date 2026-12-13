// If the Spring Boot server runs on another machine, change this URL.
const API_BASE = "http://localhost:8080/api";
function getToken(){return localStorage.getItem("sb_token");}
function getProfile(){try{return JSON.parse(localStorage.getItem("sb_profile")||"null");}catch(e){return null;}}
function escapeHtml(value){
 return String(value??"").replace(/[&<>"']/g,ch=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[ch]));
}
async function api(path, options={}){
 const headers={"Content-Type":"application/json",...(options.headers||{})};
 if(getToken()) headers.Authorization="Bearer "+getToken();
 const response=await fetch(API_BASE+path,{...options,headers});
 const raw=await response.text();let data={};
 try{data=raw?JSON.parse(raw):{};}catch(e){data={message:raw};}
 if(response.status===401 && !path.startsWith("/auth/")){logout();return;}
 if(!response.ok)throw new Error(data.message||data.error||`Request failed (${response.status})`);
 return data;
}
function saveSession(data){localStorage.setItem("sb_token",data.token);localStorage.setItem("sb_profile",JSON.stringify(data));}
function logout(){localStorage.removeItem("sb_token");localStorage.removeItem("sb_profile");location.href="index.html";}
function requireLogin(){if(!getToken()||!getProfile()){location.href="login.html";return false;}return true;}
function showError(id,error){const el=document.getElementById(id);if(el)el.textContent=error.message||String(error);}
