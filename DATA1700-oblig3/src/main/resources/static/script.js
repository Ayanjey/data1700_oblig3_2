//making how the button should work
let points = 1;
let PointperSecond = 1;
let theClicker = 0;
let theCLickerPerSec = 0;

//henter elementet fra index.html
const BUTTON = document.getElementById("clickbutton")
//bruker async for å programmet skjønner hva som tar tid

async function updateTheupgdrades(){
    const answer = await fetch("/api/upgrade"); //kaller på responsen
    const DataList = await answer.json(); //henter json data

    console.log(DataList); //her brukes dataen etter den blir hentet

}
updateTheupgdrades()