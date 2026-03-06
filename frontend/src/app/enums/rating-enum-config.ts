import { Rating } from "./rating-enum";

export const RATING_CONFIG: Record<
  Exclude<Rating, Rating.NAO_AVALIADO>,
  { emoji: string; color: string; percent: number }
> = {
  PESSIMO:   { emoji: '😡', color: '#ff0000', percent: 10 },
  RUIM:      { emoji: '😕', color: '#ff9900', percent: 30 },
  REGULAR:   { emoji: '😐', color: '#ffff00', percent: 50 },
  BOM:       { emoji: '🙂', color: '#99ff00', percent: 75 },
  EXCELENTE: { emoji: '🤩', color: '#00ff00', percent: 100 },
};
