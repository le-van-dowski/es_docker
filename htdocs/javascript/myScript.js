// JAVASCRIPT TOOLTIPS

var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]')) //crea un array con tutti gli elementi che presentano l'attributo 'data-bs-toggle="tooltip"'
var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) { //per ogni elemento nell'array viene creata e inizializzata una tooltip di bootstrap 
    return new bootstrap.Tooltip(tooltipTriggerEl)
})

// JAVASCRIPT ACCORDION
var acc = document.getElementsByClassName("accordion"); //seleziona tutti gli elementi con la classe "accordion"
var i;

for (i = 0; i < acc.length; i++) {
    acc[i].addEventListener("click", function () { //le funzioni seguenti vengono eseguite al click di un elemento dell'accordion
        this.classList.toggle("active"); //attiva l'elemento cliccato
        var panel = this.nextElementSibling; // assegna a panel l'elemento da visualizzare
        if (panel.style.maxHeight) {
            panel.style.maxHeight = null; //nasconde l'elemento se questo è già visualizzato (maxHeight settata)
        } else {
            panel.style.maxHeight = panel.scrollHeight + "px"; //altrimenti visualizza l'elemento impostando un'altezza intera (che mostra tutto il contenuto)
        }
    });
}

window.onscroll = function(){
    navbar_cambio()
};

function navbar_cambio(){
    let scroll = document.documentElement.scrollTop;
    let n = document.getElementById("tNavigation");
    if(scroll > 10){
        n.className = "bg-dark";
    }else{
        n
    }
    
}
