import { Card } from "./card";
import { CardOrganizer } from "./cardOrganizer";

export function newRecentMistakesFirstSorter(): CardOrganizer {
  return {
    organize(cards: Card[]): Card[] {
      const mistakes: Card[] = [];
      const correct: Card[] = [];

      // stable partition
      for (const c of cards) {
        if (c.wasWrongInLastRound()) {
          mistakes.push(c);
        } else {
          correct.push(c);
        }
      }

      return [...mistakes, ...correct];
    }
  };
}
