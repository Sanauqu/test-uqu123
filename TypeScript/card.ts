export class Card {
  question: string;
  wrongLastRound: boolean;

  constructor(question: string, wrongLastRound: boolean) {
    this.question = question;
    this.wrongLastRound = wrongLastRound;
  }

  wasWrongInLastRound(): boolean {
    return this.wrongLastRound;
  }

  toString(): string {
    return this.question + (this.wrongLastRound ? " (WRONG)" : " (CORRECT)");
  }
}
