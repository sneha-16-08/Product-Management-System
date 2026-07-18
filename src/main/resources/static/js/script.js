const API_URL = "/api/products";


// =============================
// Get All Products
// =============================

function getAllProducts(){


fetch(API_URL)

.then(response => response.json())

.then(products => {


let rows="";


products.forEach(product => {


rows += `

<tr>

<td>${product.productId}</td>

<td>${product.productName}</td>

<td>${product.category}</td>

<td>${product.price}</td>

<td>${product.quantity}</td>


<td>

<button onclick="deleteProduct(${product.productId})">
Delete
</button>


<a href="update-product.html?id=${product.productId}">
<button>
Update
</button>
</a>


</td>


</tr>

`;


});


document.getElementById("productTable").innerHTML = rows;


});


}



// call when index page opens

if(document.getElementById("productTable")){

getAllProducts();

}



// =============================
// Add Product
// =============================


let form=document.getElementById("productForm");


if(form){


form.addEventListener("submit",function(e){


e.preventDefault();



let product={


productName:
document.getElementById("productName").value,


category:
document.getElementById("category").value,


price:
document.getElementById("price").value,


quantity:
document.getElementById("quantity").value


};



fetch(API_URL,{

method:"POST",

headers:{

"Content-Type":"application/json"

},

body:JSON.stringify(product)


})


.then(response=>response.json())

.then(data=>{


alert("Product Added Successfully");

window.location.href="index.html";


});


});


}



// =============================
// Delete Product
// =============================


function deleteProduct(id){


fetch(API_URL+"/"+id,{

method:"DELETE"

})


.then(response=>response.text())

.then(data=>{


alert(data);

location.reload();


});


}