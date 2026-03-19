package Project.MacFridgeAI.controller;

import Project.MacFridgeAI.model.FoodItemModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import Project.MacFridgeAI.service.FoodItemService;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodItemController {

    private FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @PostMapping
    public ResponseEntity<FoodItemModel> criar (@RequestBody FoodItemModel foodItem){
        FoodItemModel salvo = foodItemService.salvar(foodItem);
        return ResponseEntity.ok(salvo);
    }

    @GetMapping
    public ResponseEntity<List<FoodItemModel>> listar(){
        List<FoodItemModel> lista = foodItemService.listar();
        return ResponseEntity.ok(lista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItemModel> atualizar(@RequestBody FoodItemModel foodItemModel, @PathVariable Long id) {
        return foodItemService.listarPeloID(id)
                .map(itemExistente -> {
                    foodItemModel.setId(itemExistente.getId());
                    FoodItemModel atualizado = foodItemService.atualizar(foodItemModel);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id){
        foodItemService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
