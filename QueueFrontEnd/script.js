console.log("JS CONNECTED");

document.getElementById("tokenForm")
.addEventListener("submit", function(e){

    e.preventDefault();

    console.log("FORM WORKING");

    let citizen = {
        name: document.getElementById("name").value,
        category: document.getElementById("category").value,
        shopId: document.getElementById("shopId").value
    };

    fetch("http://localhost:8080/ration/book", {
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(citizen)
    })
    .then(res=>res.json())
    .then(data=>{
        document.getElementById("result")
        .innerText="Token Number: "+data.tokenNumber;
    });

});