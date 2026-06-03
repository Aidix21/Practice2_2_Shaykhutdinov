package com.example.practice2_2_shaykhutdinov;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class FragmentsActivity extends AppCompatActivity {

    private Button showStaticBtn, showDynamicBtn, showContainerBtn;
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fragments);

        showStaticBtn = findViewById(R.id.showStaticFragmentBtn);
        showDynamicBtn = findViewById(R.id.showDynamicFragmentBtn);
        showContainerBtn = findViewById(R.id.showContainerFragmentBtn);

        fragmentManager = getSupportFragmentManager();

        // Статический фрагмент

        showStaticBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Находим статический фрагмент по ID и показываем его
                Fragment staticFragment = fragmentManager.findFragmentById(R.id.staticFragment);
                if (staticFragment != null) {
                    FragmentTransaction transaction = fragmentManager.beginTransaction();
                    // Показываем все фрагменты, скрываем другие
                    for (Fragment fragment : fragmentManager.getFragments()) {
                        transaction.hide(fragment);
                    }
                    transaction.show(staticFragment);
                    transaction.commit();
                }
            }
        });

        // Динамический фрагмент FragmentManager
        showDynamicBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DynamicFragment dynamicFragment = new DynamicFragment();
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                // Скрываем статический фрагмент
                Fragment staticFragment = fragmentManager.findFragmentById(R.id.staticFragment);
                if (staticFragment != null) {
                    transaction.hide(staticFragment);
                }
                // Заменяем или добавляем динамический фрагмент
                transaction.replace(R.id.fragmentContainer, dynamicFragment, "dynamicFragment");
                transaction.addToBackStack(null); // Добавляем в стек для возврата
                transaction.commit();
            }
        });

        // FragmentContainerView
        showContainerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ContainerFragment containerFragment = new ContainerFragment();
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                // Скрываем статический фрагмент
                Fragment staticFragment = fragmentManager.findFragmentById(R.id.staticFragment);
                if (staticFragment != null) {
                    transaction.hide(staticFragment);
                }
                // Используем replace с FrameLayout, FragmentContainerView
                transaction.replace(R.id.fragmentContainer, containerFragment, "containerFragment");
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });
    }

    // Обработка кнопки "Назад" для навигации между фрагментами
    @Override
    public void onBackPressed() {
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStack();
        } else {
            super.onBackPressed();
        }
    }
}