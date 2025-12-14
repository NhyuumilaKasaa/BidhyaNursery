const questions = document.querySelectorAll(".faq-question");

questions.forEach(question => {
  const answer = question.nextElementSibling;
  answer.style.display = 'none'; // Ensure hidden by default
  
  question.addEventListener('click', () => {
    const isActive = question.classList.contains('active');
    
    // Close all questions
    questions.forEach(q => {
      q.classList.remove('active');
      q.nextElementSibling.style.display = 'none';
    });

    // Toggle current question
    if (!isActive) {
      question.classList.add('active');
      answer.style.display = 'block';
    }
  });
});