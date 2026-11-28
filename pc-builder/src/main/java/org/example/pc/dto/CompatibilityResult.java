package org.example.pc.dto;

import java.util.ArrayList;
import java.util.List;

public class CompatibilityResult {
    private boolean compatible = true;
    private List<String> errors = new ArrayList<>();
    private List<String> warnings = new ArrayList<>();

    public boolean isCompatible() { return compatible; }
    public void setCompatible(boolean compatible) { this.compatible = compatible; }
    public List<String> getErrors() { return errors; }
    public void setErrors(List<String> errors) { this.errors = errors; }
    public List<String> getWarnings() { return warnings; }
    public void setWarnings(List<String> warnings) { this.warnings = warnings; }
    public void addError(String e) { errors.add(e); }
    public void addWarning(String w) { warnings.add(w); }
}