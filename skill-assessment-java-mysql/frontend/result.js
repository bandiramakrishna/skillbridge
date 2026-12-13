document.addEventListener("DOMContentLoaded",()=>{
 if(!requireLogin())
    return;let r;try{r=JSON.parse(localStorage.getItem("sb_result"));
}catch(e){}if(!r){location.href="dashboard.html";return;}
 document.getElementById("resultTitle").textContent=r.percentage>=80?"Excellent work!":r.percentage>=50?"Good progress!":"Keep practicing!";document.getElementById("score").textContent=r.percentage+"%";document.getElementById("scoreline").textContent=`${r.courseName}: ${r.score} correct out of ${r.total} questions`;
 document.getElementById("weak").innerHTML=r.weakTopics.length?r.weakTopics.map(t=>`<article class="course"><span class="pill">PRACTICE NEEDED</span><h3>${escapeHtml(t.topic)}</h3><p>${escapeHtml(t.message)}</p></article>`).join(""):'<p class="success">Great! You answered every question correctly.</p>';
 document.getElementById("review").innerHTML=r.answers.map((a,i)=>`<article class="question"><div class="qtop"><b>QUESTION ${i+1}</b><span class="pill">${escapeHtml(a.topic)}</span></div><h3>${escapeHtml(a.questionText)}</h3><p class="${a.correct?"good":"bad"}">${a.correct?"Correct":"Incorrect"} · Your answer: ${a.selectedOption==null?"Not answered":escapeHtml(a.options[a.selectedOption])}</p>${!a.correct?`<p class="good">Correct answer: ${escapeHtml(a.options[a.correctOption])}</p>`:""}<small>${escapeHtml(a.explanation)}</small></article>`).join("");
 document.getElementById("recommendations").innerHTML=r.recommendations.map(x=>`<article class="course"><div class="courseicon">→</div><h3>${escapeHtml(x.courseName)}</h3><p>${escapeHtml(x.reason)}</p></article>`).join("");
});
