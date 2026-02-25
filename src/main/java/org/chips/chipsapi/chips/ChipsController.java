package org.chips.chipsapi.chips;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping(path = "api/v1/chips")
public class ChipsController {

    private final ChipService chipService;

    @Autowired
    public ChipsController(ChipService chipService) {
        this.chipService = chipService;
    }
    @GetMapping()
    public List<Chip> getAllChips() {
        return chipService.chips();
    }
    @GetMapping(path = "get/{chipId}")
    public Chip getChipById(@PathVariable Long chipId) {
        return chipService.chipById(chipId);
    }
    @GetMapping(path = "add/{chipName}/{chipPrice}")
    public void addChip(@PathVariable String chipName, @PathVariable String chipPrice) {
        chipService.addChip(chipName, chipPrice);
    }
    @GetMapping(path = "delete/{chipId}")
    public void deleteChip(@PathVariable Long chipId) {
        chipService.deleteChip(chipId);
    }
    @GetMapping(path = "update/{chipId}/{chipName}/{chipPrice}")
    public void updateChip(@PathVariable Long chipId, @PathVariable String chipName, @PathVariable String chipPrice) {
        chipService.updateChip(chipId, chipName, chipPrice);
    }
}