$(document).ready(function () {
    loadCustomerTable();
});

function saveCustomer() {
    let customer = {
        // cId: $('#customerId').val().trim(),
        cName: $('#customerName').val().trim(),
        cAddress: $('#customerAddress').val().trim()
    };

    if (!customer.cName || !customer.cAddress) {
        alert("Please fill all fields");
        return;
    }

    $.ajax({
        url: "http://localhost:8080/api/v1/customer",
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(customer),
        success: function () {
            alert("Customer saved");
            loadCustomerTable();
            clearCustomerFields();
        }
    });
}

function updateCustomer() {
    let customer = {
        cId: $('#customerId').val().trim(),
        cName: $('#customerName').val().trim(),
        cAddress: $('#customerAddress').val().trim()
    };

    $.ajax({
        url: `http://localhost:8080/api/v1/customer/${customer.cId}`,
        method: "PUT",
        contentType: "application/json",
        data: JSON.stringify(customer),
        success: function () {
            alert("Customer updated");
            loadCustomerTable();
            clearCustomerFields();
        }
    });
}

function deleteCustomer() {
    let cId = $('#customerId').val().trim();

    $.ajax({
        url: `http://localhost:8080/api/v1/customer/${cId}`,
        method: "DELETE",
        success: function () {
            alert("Customer deleted");
            loadCustomerTable();
            clearCustomerFields();
        }
    });
}

function loadCustomerTable() {
    $.ajax({
        url: "http://localhost:8080/api/v1/customer",
        method: "GET",
        success: function (res) {
            console.log(res.data)
            console.log(res.status)
            console.log(res.message)
            $('#customerTable tbody').empty();

            res.data.forEach(c => {
                $('#customerTable tbody').append(`
                    <tr>
                        <td>${formatId("C", c.cId)}</td>
                        <td>${c.cName}</td>
                        <td>${c.cAddress}</td>
                    </tr>
                `);
            });
        }
    });
}

function clearCustomerFields() {
    $('#customerId,#customerName,#customerAddress').val("");
}

$('#customerTable').on('click', 'tr', function () {
    let td = $(this).children();
    $('#customerId').val(td.eq(0).text().replace("C", ""));
    $('#customerName').val(td.eq(1).text());
    $('#customerAddress').val(td.eq(2).text());
});

function formatId(prefix, id) {
    if (id == null) return "";
    return prefix + String(id).padStart(3, '0');
}
