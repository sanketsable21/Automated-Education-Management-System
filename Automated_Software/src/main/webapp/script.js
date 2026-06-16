/**
 * 
 */
const home = document.getElementById('home');
const studentSection = document.getElementById('studentSection');
const staffSection = document.getElementById('staffSection');

document.getElementById('studentBtn').addEventListener('click', () => {
  slideTo(studentSection);
});

document.getElementById('staffBtn').addEventListener('click', () => {
  slideTo(staffSection);
});

document.querySelectorAll('.backBtn').forEach(btn => {
  btn.addEventListener('click', () => {
    slideTo(home);
  });
});

function slideTo(target) {
  // Hide all pages
  document.querySelectorAll('.page').forEach(page => page.classList.remove('active'));
  // Show target
  target.classList.add('active');
}
