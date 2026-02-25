package org.chips.chipsapi.chips;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

@Service
public class ChipService {

    private final ChipRepository chipRepository;

    @Autowired
    public ChipService(ChipRepository chipRepository) {
        this.chipRepository = chipRepository;
    }

    public List<Chip> chips() {
        return chipRepository.findAll();
    }
    public Chip chipById(Long id) {
        return chipRepository.findById(id).orElse(null);
    }
    public boolean addChip(String chipName, String chipPrice) {
        Optional<String> unknownValueChipName = Optional.ofNullable(trimChipName(chipName));
        Optional<BigDecimal> unknownValueChipPrice = Optional.ofNullable(roundChipPrice(chipPrice));
        if (unknownValueChipName.isPresent() && unknownValueChipPrice.isPresent()) {
            chipRepository.save(new Chip(unknownValueChipName.get(), unknownValueChipPrice.get()));
            return true;
        } else {
            return false;
        }
    }
    public boolean deleteChip(Long id) {
        Optional<Chip> chip = chipRepository.findById(id);
        if (chip.isPresent()) {
            chipRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
    @Transactional
    public boolean updateChip(Long id, String chipName, String chipPrice) {
        Optional<Chip> chip = chipRepository.findById(id);
        if (chip.isPresent()) {
            Optional<String> unknownValueChipName = Optional.ofNullable(trimChipName(chipName));
            Optional<BigDecimal> unknownValueChipPrice = Optional.ofNullable(roundChipPrice(chipPrice));
            if (unknownValueChipName.isPresent() && unknownValueChipPrice.isPresent()) {
                chip.get().setChipName(unknownValueChipName.get());
                chip.get().setChipPrice(unknownValueChipPrice.get());
                chipRepository.save(chip.get());
                return true;
            } else if (unknownValueChipName.isPresent()) {
                chip.get().setChipName(unknownValueChipName.get());
                chipRepository.save(chip.get());
                return true;
            } else if (unknownValueChipPrice.isPresent()) {
                chip.get().setChipPrice(unknownValueChipPrice.get());
                chipRepository.save(chip.get());
                return true;
            }
        }
        return false;
    }

    private String trimChipName(String chipName) {
        if (chipName == null) {
            return null;
        }
        chipName = chipName.trim().toLowerCase();
        if (chipName.equals("null")) {
            return null;
        } else if (chipName.isBlank()) {
            return null;
        } else {
            return chipName;
        }
    }
    private BigDecimal roundChipPrice(String chipPrice) {
        if (chipPrice == null) {
            return null;
        }
        chipPrice = chipPrice.trim().toLowerCase();
        if (chipPrice.equals("null")) {
            return null;
        } else if (chipPrice.isBlank()) {
            return null;
        } else {
            try {
                BigDecimal chipPriceBigDecimal = new BigDecimal(chipPrice);
                return chipPriceBigDecimal.setScale(2, RoundingMode.HALF_UP);
            }  catch (NumberFormatException e) {
                return null;
            }
        }
    }
}
