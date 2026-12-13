document.addEventListener("DOMContentLoaded", async () => {
    if (!requireLogin()) return;

    const courseId = localStorage.getItem("sb_course_id");

    if (!courseId) {
        location.href = "dashboard.html";
        return;
    }

    document.getElementById("courseTitle").textContent =
        localStorage.getItem("sb_course_name") + " Assessment";

    try {
        const qs = await api(`/courses/${courseId}/questions`);

        if (!qs) return;

        const area = document.getElementById("questions");

        area.innerHTML = qs.map((q, i) => `
            <article class="question">
                <div class="qtop">
                    <b>QUESTION ${i + 1}</b>
                    <span class="pill">${escapeHtml(q.topic)}</span>
                </div>

                <h3>${escapeHtml(q.questionText)}</h3>

                <div class="options">
                    ${q.options.map((o, j) => `
                        <label>
                            <input
                                type="radio"
                                name="q${escapeHtml(q.id)}"
                                value="${j}"
                            >
                            ${String.fromCharCode(65 + j)}. ${escapeHtml(o)}
                        </label>
                    `).join("")}
                </div>
            </article>
        `).join("");

        document.getElementById("assessmentForm").addEventListener("submit", async (e) => {
            e.preventDefault();

            const answers = {};

            qs.forEach(q => {
                const selected = area.querySelector(
                    `input[name="q${q.id}"]:checked`
                );

                if (selected) {
                    answers[q.id] = Number(selected.value);
                }
            });

            try {
                const result = await api(`/assessments/${courseId}/submit`, {
                    method: "POST",
                    body: JSON.stringify({ answers })
                });

                if (!result) return;

                localStorage.setItem("sb_result", JSON.stringify(result));

                location.href = "result.html";

            } catch (err) {
                showError("message", err);
            }
        });

    } catch (e) {
        showError("message", e);
    }
});