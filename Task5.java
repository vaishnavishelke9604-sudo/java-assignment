import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Task5 {

    private static final Logger logger =
            LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {

        try {

            // FIX: Use IllegalArgumentException for expected validation failures
            if (doc == null) {
                throw new IllegalArgumentException("Document is null");
            }

            String content = doc.extractContent();

            // FIX: Prevent NullPointerException and validate empty content safely
            if (content == null || content.trim().isEmpty()) {
                throw new IllegalArgumentException("Empty content");
            }

            return runValidationRules(content);

        } catch (IllegalArgumentException e) {

            // FIX: Replace printStackTrace with proper SLF4J warn logging
            logger.warn("Validation failed: {}", e.getMessage());

            // FIX: Never return null from validation method
            return ValidationResult.invalid(e.getMessage());

        } catch (Exception e) {

            // FIX: Log unexpected runtime errors separately with stack trace
            logger.error("Unexpected error during validation", e);

            return ValidationResult.invalid("Unexpected validation error");
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult result = validate(doc);

                // FIX: Prevent NullPointerException before calling isValid()
                if (result != null && result.isValid()) {
                    saveResult(result);
                }

            } catch (Exception e) {

                // FIX: Do not swallow exceptions silently
                logger.error("Batch validation failed for document", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        return new ValidationResult();
    }

    private void saveResult(ValidationResult result) {
        // save logic
    }
}
