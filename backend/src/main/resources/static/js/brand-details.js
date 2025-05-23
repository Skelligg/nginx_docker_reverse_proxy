const token = document.querySelector('meta[name="_csrf"]').content;
const header = document.querySelector('meta[name="_csrf_header"]').content;


document.addEventListener('DOMContentLoaded', () => {
    const changeCeoForm = document.getElementById('change-ceo-form');
    const ceoNameSpan = document.getElementById('ceo-name');
    const newCeoInput = document.getElementById('new-ceo');
    const brandId = document.querySelector('.brandId').id;
    const errorMessageDiv = document.getElementById('ceo-error-message');

    changeCeoForm.addEventListener('submit', async (event) => {
        event.preventDefault(); // Prevent the default form submission

        const newCeo = newCeoInput.value.trim();

        // Reset validation error state
        newCeoInput.classList.remove('is-invalid');
        newCeoInput.classList.add('is-valid');
        errorMessageDiv.style.display = 'none'; // Hide error message if there's no error

        // Check if the new CEO name is blank
        if (newCeo === "") {
            // Show an error message if the CEO name is blank
            newCeoInput.classList.remove('is-valid');
            newCeoInput.classList.add('is-invalid');
            errorMessageDiv.style.display = 'block';
            return;
        }

        try {
            const response = await fetch(`/api/brands/${brandId}`, {
                method: 'PATCH',
                headers: {
                    'Content-Type': 'application/json',
                    [header]: token
                },
                body: JSON.stringify({
                    ceo: newCeo
                })
            });

            if (response.ok) {
                // Update the CEO name on the page
                ceoNameSpan.textContent = newCeo;

                // Close the modal
                const modal = bootstrap.Modal.getInstance(document.getElementById('changeCeoModal'));
                modal.hide();

                // Optionally, you can clear the input field
                newCeoInput.value = '';
                newCeoInput.classList.remove('is-valid');  // Remove any "is-valid" class after form submission
            } else if (response.status === 400) {
                // If the server returns 400, show an error message to the user
                newCeoInput.classList.remove('is-valid');
                newCeoInput.classList.add('is-invalid');
                errorMessageDiv.textContent = "Invalid CEO name. Please provide a valid name.";
                errorMessageDiv.style.display = 'block';
            } else {
                // Handle other errors (e.g., server not found, etc.)
                newCeoInput.classList.remove('is-valid');
                newCeoInput.classList.add('is-invalid');
                errorMessageDiv.textContent = "Failed to update the CEO. Please try again.";
                errorMessageDiv.style.display = 'block';
            }
        } catch (error) {
            console.error('Error updating CEO:', error);
            newCeoInput.classList.remove('is-valid');
            newCeoInput.classList.add('is-invalid');
            errorMessageDiv.textContent = "An error occurred. Please try again.";
            errorMessageDiv.style.display = 'block';
        }
    });
});
