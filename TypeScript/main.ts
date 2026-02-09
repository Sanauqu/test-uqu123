import { Card } from "./card";
import { newRecentMistakesFirstSorter } from "./newRecentMistakesFirstSorter";

const cards: Card[] = [
  new Card("Card 1", false), 
  new Card("Card 2", true),  
  new Card("Card 3", false), 
  new Card("Card 4", true)   
];

console.log("Before:");
cards.forEach(c => console.log(c.toString()));

const organizer = newRecentMistakesFirstSorter();
const organized = organizer.organize(cards);

console.log("\nAfter (mistakes first):");
organized.forEach(c => console.log(c.toString()));
