let deleteButtons = document.getElementsByClassName('delete-button')
const token = document.querySelector('meta[name="_csrf"]').content;
const header = document.querySelector('meta[name="_csrf_header"]').content;


for (const button of deleteButtons) {
    button.addEventListener('click', deleteBrand)
}

async function deleteBrand(event) {
    const brand = event.target.closest(".col")
    const id = brand.id
    console.log(id)

    const response = await fetch(`/api/brands/${id}`,
        {
            method: 'DELETE',
            headers: {
                [header]: token
            }
        })
    if (response.status === 204) {
        brand.remove()
    }
}

const search = document.getElementById('search');
const dropdown = document.createElement('ul');
dropdown.className = 'dropdown-menu';
dropdown.style.position = 'absolute';
dropdown.style.zIndex = '1000';
dropdown.style.width = `${search.offsetWidth}px`;
dropdown.style.display = 'none';
dropdown.style.padding = '5px 0';

document.body.appendChild(dropdown);

const brandsContainer = document.querySelector('.row');

search.addEventListener('input', getBrandByName);
search.addEventListener('blur', () => setTimeout(() => clearDropdown(), 200));

async function getBrandByName(event) {
    const input = search.value.trim();

    if (input === '') {
        clearDropdown();
        return;
    }

    try {
        const response = await fetch(`/api/brands/${input}`, { method: 'GET' });

        if (response.ok) {
            const brands = await response.json();
            updateDropdown(brands);
        } else {
            clearDropdown();
        }
    } catch (error) {
        console.error('Error fetching brands:', error);
        clearDropdown();
    }
}

function updateDropdown(brands) {
    clearDropdown();

    if (brands.length === 0) return;

    const rect = search.getBoundingClientRect();
    dropdown.style.top = `${window.scrollY + rect.bottom + 5}px`;
    dropdown.style.left = `${window.scrollX + rect.left}px`;
    dropdown.style.width = `${rect.width}px`;

    brands.forEach(brand => {
        const item = document.createElement('li');
        item.className = 'dropdown-item';
        item.textContent = brand.brandName;
        item.addEventListener('click', () => {
            search.value = brand.brandName;
            clearDropdown();
        });

        dropdown.appendChild(item);
    });

    dropdown.style.display = 'block';
}

function clearDropdown() {
    dropdown.innerHTML = '';
    dropdown.style.display = 'none';
}

const brandNameInput = document.getElementById("brandName");
const countryOfOriginInput = document.getElementById("countryOfOrigin");
const ceoInput = document.getElementById("ceo");
const addButton = document.getElementById("addButton");
const brandContainer = document.querySelector(".row");

async function addNewBrand() {

    clearErrors();
    const response = await fetch("/api/brands", {
        method: "POST",
        headers: {
            "Accept": "application/json",
            "Content-Type": "application/json",
            [header]: token
        },
        body: JSON.stringify({
            brandName: brandNameInput.value,
            countryOfOrigin: countryOfOriginInput.value,
            ceo: ceoInput.value
        })
    });

    if (response.status === 201) {
        const createdBrand = await response.json();
        addBrandToContainer({
            id: createdBrand.id,
            brandName: createdBrand.brandName,
            countryOfOrigin: createdBrand.countryOfOrigin,
            ceo: createdBrand.ceo
        });


        brandNameInput.value = "";
        countryOfOriginInput.value = "";
        ceoInput.value = "";
    }
    else if (response.status === 400) {
        const errors = await response.json();
        showErrors(errors);
    }
}

function showErrors(errors) {
    Object.keys(errors).forEach(key => {
        const inputField = document.getElementById(key);
        if (inputField) {
            inputField.classList.add("is-invalid");
            inputField.title = errors[key]; // Show error on hover
        }
    });
}

function clearErrors() {
    document.querySelectorAll(".form-control").forEach(input => {
        input.classList.remove("is-invalid");
        input.title = ""; // Clear tooltip
    });
}


/**
 * Adds a new brand card dynamically to the page.
 * @param {{id: number, brandName: string, countryOfOrigin: string, ceo: string}} brand
 */
function addBrandToContainer(brand) {
    const brandElement = document.createElement("div");
    brandElement.className = "col";
    brandElement.id = brand.id;
    brandElement.innerHTML = `
        <div class="card h-100 position-relative">
            <img src="/images/brands.png" class="card-img-top" alt="Brand Image">
            <button class="delete-button btn-sm bg-danger border-0 rounded position-absolute top-0 end-0 m-3">
                <i class="bi bi-trash text-white"></i>
            </button>
            <a href="/allbrands/details?brandId=${brand.id}" class="card h-100">
                <div class="card-body">
                    <h5 class="card-title">${brand.brandName}</h5>
                </div>
            </a>
        </div>
    `;

    brandContainer.appendChild(brandElement);

    deleteButtons = brandElement.getElementsByClassName("delete-button");
    for (const button of deleteButtons) {
        button.addEventListener('click', deleteBrand)
    }
}



addButton.addEventListener("click", addNewBrand);
