import { Card } from "./card";

export interface CardOrganizer {
  organize(cards: Card[]): Card[];
}
