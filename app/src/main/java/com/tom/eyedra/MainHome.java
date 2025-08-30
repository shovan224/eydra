package com.tom.eyedra;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainHome extends AppCompatActivity {

    private CardView cardEyeglasses, cardSunglasses;
    private TextView txtTitle;
    private ImageView btnSearch, btnFavorites, btnProfile;
    private LinearLayout navHome, navSearch, navFavorites, navProfile, navCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);

        LinearLayout mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        initializeViews();
        setupAnimations();
        setupClickListeners();
    }

    private void initializeViews() {
        cardEyeglasses = findViewById(R.id.cardEyeglasses);
        cardSunglasses = findViewById(R.id.cardSunglasses);
        txtTitle = findViewById(R.id.txtTitle);

        btnSearch = findViewById(R.id.btnSearch);
        btnFavorites = findViewById(R.id.btnFavorites);
        btnProfile = findViewById(R.id.btnProfile);

        navHome = findViewById(R.id.navHome);
        navSearch = findViewById(R.id.navSearch);
        navFavorites = findViewById(R.id.navFavorites);
        navProfile = findViewById(R.id.navProfile);
        navCart = findViewById(R.id.navCart);
    }

    private void setupAnimations() {
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        Animation slideUp = createSlideUpAnimation();

        if (txtTitle != null) {
            txtTitle.startAnimation(fadeIn);
        }

        if (cardEyeglasses != null) {
            cardEyeglasses.postDelayed(() -> {
                if (cardEyeglasses != null) {
                    cardEyeglasses.startAnimation(slideUp);
                }
            }, 200);
        }

        if (cardSunglasses != null) {
            cardSunglasses.postDelayed(() -> {
                if (cardSunglasses != null) {
                    cardSunglasses.startAnimation(slideUp);
                }
            }, 400);
        }
    }

    private Animation createSlideUpAnimation() {
        Animation slideUp = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left);
        slideUp.setDuration(600);
        return slideUp;
    }

    private void setupClickListeners() {
        if (cardEyeglasses != null) {
            cardEyeglasses.setOnClickListener(v -> {
                animateCardClick(cardEyeglasses);
                openCategory("Eyeglasses");
            });
        }

        if (cardSunglasses != null) {
            cardSunglasses.setOnClickListener(v -> {
                animateCardClick(cardSunglasses);
                openCategory("Sunglasses");
            });
        }

        if (btnSearch != null) {
            btnSearch.setOnClickListener(v -> {
                animateButtonClick(btnSearch);
                handleHeaderAction("Search");
            });
        }

        if (btnFavorites != null) {
            btnFavorites.setOnClickListener(v -> {
                animateButtonClick(btnFavorites);
                handleHeaderAction("Favorites");
            });
        }

        if (btnProfile != null) {
            btnProfile.setOnClickListener(v -> {
                animateButtonClick(btnProfile);
                handleHeaderAction("Profile");
            });
        }

        if (navHome != null) {
            navHome.setOnClickListener(v -> {
                animateNavClick(navHome);
                handleNavigation("Home");
            });
        }

        if (navSearch != null) {
            navSearch.setOnClickListener(v -> {
                animateNavClick(navSearch);
                handleNavigation("Search");
            });
        }

        if (navFavorites != null) {
            navFavorites.setOnClickListener(v -> {
                animateNavClick(navFavorites);
                handleNavigation("Favorites");
            });
        }

        if (navProfile != null) {
            navProfile.setOnClickListener(v -> {
                animateNavClick(navProfile);
                handleNavigation("Profile");
            });
        }

        if (navCart != null) {
            navCart.setOnClickListener(v -> {
                animateNavClick(navCart);
                handleNavigation("Cart");
            });
        }
    }

    private void animateCardClick(CardView card) {
        if (card != null) {
            card.animate()
                    .scaleX(0.95f)
                    .scaleY(0.95f)
                    .setDuration(100)
                    .withEndAction(() -> {
                        if (card != null) {
                            card.animate()
                                    .scaleX(1.0f)
                                    .scaleY(1.0f)
                                    .setDuration(100);
                        }
                    });
        }
    }

    private void animateButtonClick(ImageView button) {
        if (button != null) {
            button.animate()
                    .scaleX(0.8f)
                    .scaleY(0.8f)
                    .setDuration(100)
                    .withEndAction(() -> {
                        if (button != null) {
                            button.animate()
                                    .scaleX(1.0f)
                                    .scaleY(1.0f)
                                    .setDuration(100);
                        }
                    });
        }
    }

    private void animateNavClick(LinearLayout navItem) {
        if (navItem != null) {
            navItem.animate()
                    .scaleX(0.9f)
                    .scaleY(0.9f)
                    .setDuration(100)
                    .withEndAction(() -> {
                        if (navItem != null) {
                            navItem.animate()
                                    .scaleX(1.0f)
                                    .scaleY(1.0f)
                                    .setDuration(100);
                        }
                    });
        }
    }

    private void openCategory(String category) {
        Intent intent = new Intent(MainHome.this, ProductGridActivity.class);
        intent.putExtra("CATEGORY", category);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    private void handleHeaderAction(String action) {
        switch (action) {
            case "Search":
                break;
            case "Favorites":
                break;
            case "Profile":
                break;
        }
    }

    private void handleNavigation(String section) {
        switch (section) {
            case "Home":
                break;
            case "Search":
                break;
            case "Favorites":
                break;
            case "Profile":
                break;
            case "Cart":
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}
