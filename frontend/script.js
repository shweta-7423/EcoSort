const API_URL = "/api/search";

const wasteItems = [
    {
        name: "Banana peel",
        category: "Wet Waste",
        icon: "🍌"
    },
    {
        name: "Plastic bottle",
        category: "Dry Waste",
        icon: "🧴"
    },
    {
        name: "Battery",
        category: "E-Waste",
        icon: "🔋"
    },
    {
        name: "Newspaper",
        category: "Dry Waste",
        icon: "📰"
    },
    {
        name: "Broken glass",
        category: "Dry Waste",
        icon: "🫙"
    },
    {
        name: "Chocolate wrapper",
        category: "Dry Waste",
        icon: "🍫"
    }
];

const input = document.getElementById("wasteInput");
const result = document.getElementById("result");
const itemsContainer = document.getElementById("wasteItems");


// Display waste items using functional programming

function displayItems(category = "All") {

    const filteredItems = wasteItems.filter(item =>
        category === "All" || item.category === category
    );

    itemsContainer.innerHTML = filteredItems.map(item => `
        <button class="waste-item" data-search="${item.name}">
            <span class="item-icon">${item.icon}</span>
            <div>
                <strong>${item.name}</strong>
                <small>${item.category}</small>
            </div>
        </button>
    `).join("");
}


// Display messages

function showMessage(message) {

    result.hidden = false;
    result.textContent = message;

    result.scrollIntoView({
        behavior: "smooth",
        block: "center"
    });
}


// Search waste using Java backend

async function searchWaste(value = input.value) {

    const query = value.trim();

    if (query === "") {
        showMessage("Please enter a waste item.");
        return;
    }

    input.value = query;

    try {

        let response = await fetch(
            `${API_URL}?item=${encodeURIComponent(query)}`
        );

        // Support alternative battery name

        if (response.status === 404 &&
            query.toLowerCase() === "battery") {

            response = await fetch(
                `${API_URL}?item=used%20battery`
            );
        }

        if (response.status === 404) {
            showMessage(
                "Waste item not found. Try another item."
            );
            return;
        }

        if (!response.ok) {
            throw new Error("Server error");
        }

        const data = await response.json();

        displayResult(data, query);

    } catch (error) {

        showMessage(
            "Unable to connect to the Java backend. " +
            "Make sure the server is running on port 8080."
        );
    }
}


// Display classification result

function displayResult(data, query) {

    const name = data.name || data.item || query;

    const category = data.category;

    const instruction =
        data.instruction || data.instructions ||
        data.disposal || data.guide ||
        "Follow your local waste collection guidelines.";

    let recyclingStatus;

    if (category === "Wet Waste") {

        recyclingStatus = "Compostable where accepted";

    } else if (category === "E-Waste") {

        recyclingStatus = "Authorised collection required";

    } else if (data.recyclable === true ||
               data.recyclable === "true" ||
               data.recyclable === "Yes") {

        recyclingStatus = "Recyclable where accepted";

    } else {

        recyclingStatus = "Not recyclable / special handling";
    }

    const tagClass = {
        "Wet Waste": "tag-wet",
        "Dry Waste": "tag-dry",
        "E-Waste": "tag-ewaste"
    };

    const matchedItem = wasteItems.find(item =>
        item.name.toLowerCase() === query.toLowerCase()
    );

    const icon = matchedItem ? matchedItem.icon : "♻️";

    result.hidden = false;

    result.innerHTML = `
        <span class="result-label">
            SEGREGATION RESULT
        </span>

        <h2 id="resultName"></h2>

        <span id="resultCategory" class="tag"></span>

        <p>
            <strong>Recycling status:</strong>
            <span id="recyclingStatus"></span>
        </p>

        <strong>How to dispose?</strong>

        <p id="disposalInstruction"></p>

        <small>
            Always follow your local waste collection rules.
        </small>
    `;

    document.getElementById("resultName").textContent =
        `${icon} ${name}`;

    const categoryTag =
        document.getElementById("resultCategory");

    categoryTag.textContent = category;

    categoryTag.classList.add(
        tagClass[category] || "tag-dry"
    );

    document.getElementById("recyclingStatus").textContent =
        recyclingStatus;

    document.getElementById("disposalInstruction").textContent =
        instruction;

    result.scrollIntoView({
        behavior: "smooth",
        block: "center"
    });
}


// Event-driven programming: search button and Enter key

document.getElementById("searchForm")
    .addEventListener("submit", function(event) {

        event.preventDefault();

        searchWaste();
    });


// Quick search and category filtering

document.addEventListener("click", function(event) {

    const button = event.target.closest("button");

    if (!button) return;

    if (button.dataset.search) {

        searchWaste(button.dataset.search);
    }

    if (button.dataset.filter) {

        const category = button.dataset.filter;

        displayItems(category);

        document.querySelectorAll(".filters button")
            .forEach(btn => {

                btn.classList.toggle(
                    "active",
                    btn.dataset.filter === category
                );
            });

        document.getElementById("explore")
            .scrollIntoView({
                behavior: "smooth"
            });
    }
});


// Initial display

displayItems();