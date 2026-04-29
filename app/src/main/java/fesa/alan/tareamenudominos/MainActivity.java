package fesa.alan.tareamenudominos;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final MenuItem[] menuItems = {
            new MenuItem("Pizzas", ApiConfig.imageUrl("pizzas", "pizza.jpg"), R.drawable.pizza),
            new MenuItem("Pollo", ApiConfig.imageUrl("pollo", "pollo.jpg"), R.drawable.pollo),
            new MenuItem("Adicionales", ApiConfig.imageUrl("adicionales", "adicionales.jpg"), R.drawable.adicionales),
            new MenuItem("Bebidas", ApiConfig.imageUrl("bebidas", "bebidas.jpg"), R.drawable.bebidas)
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.cardPizzas).setOnClickListener(v -> showSelected(menuItems[0]));
        findViewById(R.id.buttonPizzas).setOnClickListener(v -> showSelected(menuItems[0]));
        findViewById(R.id.cardPollo).setOnClickListener(v -> showSelected(menuItems[1]));
        findViewById(R.id.buttonPollo).setOnClickListener(v -> showSelected(menuItems[1]));
        findViewById(R.id.cardAdicionales).setOnClickListener(v -> showSelected(menuItems[2]));
        findViewById(R.id.buttonAdicionales).setOnClickListener(v -> showSelected(menuItems[2]));
        findViewById(R.id.cardBebidas).setOnClickListener(v -> showSelected(menuItems[3]));
        findViewById(R.id.buttonBebidas).setOnClickListener(v -> showSelected(menuItems[3]));
    }

    private void showSelected(MenuItem item) {
        Toast.makeText(this, "Seleccionaste: " + item.getTitle(), Toast.LENGTH_SHORT).show();
    }
}