document.addEventListener('DOMContentLoaded', function() {
  document.querySelectorAll('.floating-label-wrapper input, .floating-label-wrapper select').forEach(function(field) {
    var wrapper = field.closest('.floating-label-wrapper');
    function updateState() {
      if (field.value && field.value.length > 0) {
        wrapper.classList.add('has-value');
      } else {
        wrapper.classList.remove('has-value');
      }
    }
    field.addEventListener('input', updateState);
    updateState();
  });

  var passwordInput = document.getElementById('passwordInput');
  if (passwordInput) {
    var strengthFill = document.getElementById('strengthFill');
    var strengthLabel = document.getElementById('strengthLabel');
    passwordInput.addEventListener('input', function() {
      var value = passwordInput.value;
      var score = 0;
      if (value.length >= 8) {
        score++;
      }
      if (/[0-9]/.test(value)) {
        score++;
      }
      if (/[a-z]/.test(value)) {
        score++;
      }
      if (/[A-Z]/.test(value)) {
        score++;
      }
      if (strengthFill) {
        strengthFill.style.width = (score * 25) + '%';
        strengthFill.setAttribute('data-score', score);
      }
      if (strengthLabel) {
        var labels = ['', 'Faible', 'Moyen', 'Bon', 'Fort'];
        strengthLabel.textContent = labels[score] || '';
      }
    });
  }

  document.querySelectorAll('.alert-success, .alert-dismissible').forEach(function(element) {
    setTimeout(function() {
      element.style.transition = 'opacity 0.5s';
      element.style.opacity = '0';
      setTimeout(function() {
        if (element.parentNode) {
          element.parentNode.removeChild(element);
        }
      }, 500);
    }, 4000);
  });

  document.querySelectorAll('a[href^="#"]').forEach(function(anchor) {
    anchor.addEventListener('click', function(event) {
      event.preventDefault();
      var target = document.querySelector(anchor.getAttribute('href'));
      if (target) {
        target.scrollIntoView({ behavior: 'smooth' });
      }
    });
  });

  document.querySelectorAll('.event-card-image').forEach(function(img) {
    img.onerror = function() {
      this.style.background = 'linear-gradient(135deg, #4F46E5, #FF6B6B)';
      this.style.objectFit = 'cover';
      this.src = '';
    };
  });
});
