package com.renato.fraude_api;

import java.util.List;

public record AnalysisResult(boolean suspicious, int score, List<String> reasons) {

}
