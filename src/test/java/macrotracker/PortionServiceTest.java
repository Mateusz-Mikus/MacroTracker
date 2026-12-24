package macrotracker;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PortionServiceTest {

    @Mock
    private PortionRepository portionRepository;

    @Mock
    private ProductService productService;

    @Mock
    private DailyLogService dailyLogService;

    @InjectMocks
    private PortionService portionService;

    @Test
    public void addPortion_shouldReturnNull_whenProductDoesNotExist(){
        when(productService.findByName("Nieistniejący")).thenReturn(null);

        Portion result = portionService.addPortion("Nieistniejący", 100, null);

        assertNull(result);


    }

}
