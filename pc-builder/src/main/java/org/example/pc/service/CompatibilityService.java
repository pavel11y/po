package org.example.pc.service;

import org.example.pc.dto.CompatibilityResult;
import org.example.pc.model.ComponentType;
import org.example.pc.model.ProductModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CompatibilityService {

    public CompatibilityResult check(List<ProductModel> components) {
        CompatibilityResult result = new CompatibilityResult();
        result.setCompatible(true);

        Map<ComponentType, ProductModel> byType = components.stream()
                .filter(p -> p.getComponentType() != null)
                .collect(Collectors.toMap(
                        ProductModel::getComponentType,
                        p -> p,
                        (a, b) -> a));

        for (ComponentType type : ComponentType.values()) {
            if (!byType.containsKey(type)) {
                result.addWarning("Отсутствует компонент: " + type.getDisplayName());
            }
        }

        ProductModel cpu = byType.get(ComponentType.CPU);
        ProductModel mb = byType.get(ComponentType.MOTHERBOARD);
        ProductModel ram = byType.get(ComponentType.RAM);
        ProductModel gpu = byType.get(ComponentType.GPU);
        ProductModel psu = byType.get(ComponentType.PSU);
        ProductModel pcCase = byType.get(ComponentType.CASE);

        if (cpu != null && mb != null && cpu.getSocket() != null && mb.getSocket() != null) {
            if (!cpu.getSocket().equalsIgnoreCase(mb.getSocket())) {
                result.setCompatible(false);
                result.addError("Сокет процессора (" + cpu.getSocket()
                        + ") не совпадает с сокетом материнской платы (" + mb.getSocket() + ")");
            }
        }

        if (ram != null && mb != null && ram.getRamType() != null && mb.getRamType() != null) {
            if (!ram.getRamType().equalsIgnoreCase(mb.getRamType())) {
                result.setCompatible(false);
                result.addError("ОЗУ " + ram.getRamType()
                        + " не поддерживается материнской платой (нужно " + mb.getRamType() + ")");
            }
        }

        if (psu != null && psu.getWattage() != null) {
            int totalTdp = 0;
            if (cpu != null && cpu.getTdp() != null) totalTdp += cpu.getTdp();
            if (gpu != null && gpu.getTdp() != null) totalTdp += gpu.getTdp();
            totalTdp += 100;
            int needed = (int) Math.ceil(totalTdp * 1.3);
            if (psu.getWattage() < needed) {
                result.setCompatible(false);
                result.addError("Мощности БП (" + psu.getWattage()
                        + " Вт) недостаточно. Рекомендуется ≥ " + needed + " Вт");
            }
        }

        if (mb != null && pcCase != null && pcCase.getSupportedFormFactors() != null
                && mb.getFormFactor() != null) {
            String supported = pcCase.getSupportedFormFactors().toUpperCase();
            if (!supported.contains(mb.getFormFactor().toUpperCase())) {
                result.setCompatible(false);
                result.addError("Материнская плата формата " + mb.getFormFactor()
                        + " не помещается в корпус");
            }
        }

        return result;
    }
}