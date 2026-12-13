document.addEventListener("DOMContentLoaded",()=>{
 const signup=document.getElementById("signupForm");
 if(signup)signup.addEventListener("submit",async e=>{e.preventDefault();const msg=document.getElementById("message");msg.textContent="Creating account...";try{const data=await api("/auth/signup",{method:"POST",body:JSON.stringify({fullName:document.getElementById("fullName").value,email:document.getElementById("email").value,password:document.getElementById("password").value,branch:document.getElementById("branch").value})});saveSession(data);location.href="login.html";}catch(err){showError("message",err);}});
 const login=document.getElementById("loginForm");
 if(login)login.addEventListener("submit",async e=>{e.preventDefault();const msg=document.getElementById("message");msg.textContent="Signing in...";try{const data=await api("/auth/login",{method:"POST",body:JSON.stringify({email:document.getElementById("email").value,password:document.getElementById("password").value})});saveSession(data);location.href="dashboard.html";}catch(err){showError("message",err);}});
});
