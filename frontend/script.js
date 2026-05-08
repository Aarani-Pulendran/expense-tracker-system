const API_URL = "http://localhost:8080/api/expenses";

async function addExpense() {

    const expense = {
        title: document.getElementById("title").value,
        amount: document.getElementById("amount").value,
        date: document.getElementById("date").value,
        category: {
            id: document.getElementById("category").value
        }
    };

    await fetch(API_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(expense)
    });

    document.getElementById("title").value = "";
    document.getElementById("amount").value = "";
    document.getElementById("date").value = "";

    loadExpenses();
}

async function loadExpenses() {

    const response = await fetch(API_URL);

    const expenses = await response.json();

    let rows = "";

    expenses.forEach(expense => {

        rows += `
            <tr>
                <td>${expense.title}</td>
                <td>Rs. ${expense.amount}</td>
                <td>${expense.date}</td>
                <td>${expense.category.name}</td>
            </tr>
        `;
    });

    document.getElementById("expenseTable").innerHTML = rows;
}

loadExpenses();