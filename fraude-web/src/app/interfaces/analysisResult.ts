export interface AnalysisResult {
    suspicious: boolean;
    score: number;
    reasons: string[];
}