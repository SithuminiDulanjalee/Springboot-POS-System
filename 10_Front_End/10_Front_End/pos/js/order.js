$(document).ready(function () {
    loadCustomers();
    loadItems();
    loadOrderTable();

    // set today date
    $('#orderDate').val(new Date().toISOString().split('T')[0]);
});

function loadCustomers() {
    $.get("http://localhost:8080/api/v1/customer", function (res) {
        $('#customerSelect').empty();
        res.data.forEach(c =>
            $('#customerSelect').append(
                `<option value="${c.cId}">
${formatId("C", c.cId)} - ${c.cName}
</option>`
            )
        );
    });
}

function loadItems() {
    $.get("http://localhost:8080/api/v1/item", function (res) {
        $('#itemSelect').empty();
        res.data.forEach(i =>
            $('#itemSelect').append(
                `<option value="${i.itemId}">
    ${formatId("I", i.itemId)} - ${i.itemName}
</option>`
            )
        );
    });
}

function placeOrder() {

    let order = {
        orderDate: $('#orderDate').val(),
        customerId: $('#customerSelect').val(),
        itemId: $('#itemSelect').val(),
        qty: parseInt($('#orderQty').val())
    };

    $.ajax({
        url: "http://localhost:8080/api/v1/order",
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(order),
        success: function () {
            alert("Order placed successfully");
            clearOrderForm();
            loadOrderTable();
        }
    });
}

function loadOrderTable() {
    $.get("http://localhost:8080/api/v1/order", function (res) {

        $('#orderTable tbody').empty();

        res.data.forEach(o => {
            $('#orderTable tbody').append(`
                <tr>
                    <td>${formatId("O", o[0])}</td>
                    <td>${o[1]}</td>
                    <td>${o[2]} - ${o[3]}</td>
                    <td>${o[4]} - ${o[5]}</td>
                    <td>${o[6]}</td>
                    <td>${o[7].toFixed(2)}</td>
                    <td>
            <button class="btn btn-danger btn-sm"
                onclick="deleteOrder(${o[0]})">
                Delete
            </button>
        </td>
                </tr>
            `);
        });
    });
}

function deleteOrder(id) {

    if (!confirm("Are you sure you want to delete this order?")) {
        return;
    }

    $.ajax({
        url: `http://localhost:8080/api/v1/order/${id}`,
        method: "DELETE",
        success: function () {
            alert("Order Deleted Successfully");
            loadOrderTable();
        }
    });
}
function clearOrderForm() {
    $('#orderId').val("");
    $('#orderDate').val(new Date().toISOString().split('T')[0]);
    $('#customerSelect').val("");
    $('#itemSelect').val("");
    $('#orderQty').val("");
}
function formatId(prefix, id) {
    if (id == null) return "";
    return prefix + String(id).padStart(3, '0');
}
