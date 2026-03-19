package Project.MacFridgeAI.service;

import Project.MacFridgeAI.model.FoodItemModel;
import org.springframework.stereotype.Service;
import Project.MacFridgeAI.repository.FoodItemRepository;

import java.util.List;
import java.util.Optional;

@Service
public class FoodItemService {

    private FoodItemRepository foodItemRepository;

    public FoodItemService(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    public FoodItemModel salvar(FoodItemModel foodItem){
        return foodItemRepository.save(foodItem);
    }

    public List<FoodItemModel> listar(){
        return foodItemRepository.findAll();
    }

    public Optional<FoodItemModel> listarPeloID(Long id){
        return foodItemRepository.findById(id);
    }

    public void excluir(Long id){
        foodItemRepository.deleteById(id);
    }

    public  FoodItemModel atualizar(FoodItemModel foodItemModel){
        return foodItemRepository.save(foodItemModel);
    }
}
