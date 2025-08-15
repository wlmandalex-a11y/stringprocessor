package com.codingtest.stringmanipulation;

import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;


public final class StringProcessor {

    private static final RemovalProcessor removalProcessor = new RemovalProcessor();
    private static final ReplacementProcessor replacementProcessor = new ReplacementProcessor();
    private StringProcessor() {
        throw new IllegalStateException("Utility class");
    }

    public static List<String> processRemoval(String input) {

        return removalProcessor.processFully(input);
    }

    public static List<String> processReplacement(String input) {
        return replacementProcessor.processFully(input);
    }



    private static StageResult processOneStep(String input, SubStrHandler handler) {
        if (StringUtils.isEmpty(input) || input.length() < 3) {
            return new StageResult(input, false, StringUtils.EMPTY);
        }

        StringBuilder sb = new StringBuilder();
        int charProcessingStartPosition = 0;
        int totalLength = input.length();
        boolean isStrBlockChanged = false;
        String reason = StringUtils.EMPTY;

        while (charProcessingStartPosition < totalLength) {
            char currentChar = input.charAt(charProcessingStartPosition);
            int charComparingPosition = charProcessingStartPosition + 1;
            while (charComparingPosition < totalLength && input.charAt(charComparingPosition) == currentChar) {
                charComparingPosition++;
            }
            int consecutiveAppearanceCount = charComparingPosition - charProcessingStartPosition;

            if (consecutiveAppearanceCount >= 3) {
                //keep this block because we need to print out the result each time we found a char has repeated consecutively for 3 times.
                isStrBlockChanged = true;
                reason = handler.handleBlock(currentChar, consecutiveAppearanceCount, sb);
                sb.append(input.substring(charComparingPosition));
                break;
            } else {
                sb.append(input, charProcessingStartPosition, charComparingPosition);
                charProcessingStartPosition = charComparingPosition;
            }
        }

        return new StageResult(sb.toString(), isStrBlockChanged, reason);
    }

    private static class RemovalProcessor {
        public List<String> processFully(String input) {
            List<String> steps = new ArrayList<>();
            String current = input;
            boolean changed;
            //each time we changed the string, then we need to do the removal stage again, in case there has appeared new string with 3 chars appeared consecutively
            do {
                StageResult result = removalPerStage(current);
                changed = result.isChanged;
                if (changed) {
                    current = result.result;
                    steps.add(current);
                }
            } while (changed);
            return steps;
        }

        private StageResult removalPerStage(String input) {
            return processOneStep(input, (ch, count, sb) -> StringUtils.EMPTY);
        }
    }

    private static class ReplacementProcessor {
        public List<String> processFully(String input) {
            List<String> stages = new ArrayList<>();
            String current = input;
            boolean changed;
            do {
                StageResult result = replacementPerStage(current);
                changed = result.isChanged;
                if (changed) {
                    current = result.result;
                    if (StringUtils.isNotEmpty(result.reason)) {
                        stages.add(current + ", " + result.reason);
                    } else {
                        stages.add(current);
                    }
                }
            } while (changed);
            return stages;
        }

        private StageResult replacementPerStage(String input) {
            return processOneStep(input, (ch, count, sb) -> {
                if (ch != 'a') {
                    char replacement = (char) (ch - 1);
                    sb.append(replacement);
                    //return the reason
                    return String.valueOf(ch).repeat(count) + " is replaced by " + replacement;
                }
                //TODO： what if we meet aaa, what should be the replacement???
                return StringUtils.EMPTY;
            });
        }
    }
}