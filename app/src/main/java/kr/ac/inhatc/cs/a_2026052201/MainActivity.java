package kr.ac.inhatc.cs.a_2026052201;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.ui.NavigationUiSaveStateControl;

import com.google.android.material.navigation.NavigationView;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {
    // UI 컴포넌트 관리용 객체 변수 선언
    Toolbar toolbar;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    // non-UI 컴포넌트
    NavController navController;
    AppBarConfiguration appBarConfiguration;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // UI 컴포넌트 관리용 객체 변수 초기화
        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.drawer);
        navigationView = findViewById(R.id.navigationView);

        // toolbar 초기화
        initToolbar();

        // Navigation View 관련
        // 1. FragmentManager
        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.fragmentContainerView);
        // getSupportFragmentManager - 프레그먼트 관리자
        // 관리자가 findFragmentById()를 호출 - 프레그먼트가 위치할 자리 찾기
        // NavHostFragment로 캐스팅해서 NavHostFragment 타입의 객체로 받는다.
        // 2. 프래그먼트가 들어갈 자리가 있을 때
        if (navHostFragment != null) {  // 프레그먼트를 표시할 자리가 있을 때
            // NavController 가져오기
            navController = navHostFragment.getNavController();  // nav_graph 파일 사용
            // AppBarConfiguration 설정 (DrawerLayout과 연결)
            appBarConfiguration =
                    new AppBarConfiguration.Builder(navController.getGraph())
                            // navController.getGraph()는 nav_graph 파일의 내용을 가지고 온다.
                            // getGraph()를 사용하면 메뉴 선택시 뒤로 가기 화살표가 표시되고
                            // 아래와 같이 사용하는 프래그먼트 목록을 풀어서 쓰면 햄버거 버튼이 고정된다.
                            // 이 경우 onSupportNavigateUp 이벤트가 실행되지 않는다.
//                            appBarConfiguration = new AppBarConfiguration.Builder(
//                             R.id.homeFragment, R.id.settingsFragment,
//                             R.id.listFragment, R.id.aboutFragment)  // menu.xml 파일에 있는 각 메뉴 item
                            .setOpenableLayout(drawerLayout)  // 서랍(메뉴판)을 열고 닫을 수 있도록 한다.
                            .build();
            // 3.
            // Toolbar를 NavController와 연결 - 툴바에 메뉴 표시
            NavigationUI.setupActionBarWithNavController(
                    MainActivity.this, navController, appBarConfiguration);
            // 4.
            // NavigationView를 NavController와 연결
            NavigationUI.setupWithNavController(navigationView, navController);
        }
    }// end of onCreate

    private void initToolbar() {
        toolbar.setTitle("Navigation View");
        toolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbar);  // action bar == app bar == toolbar
        //Objects.requireNonNull(getSupportActionBar()).setDisplayShowTitleEnabled(true);
        if(getSupportActionBar() != null){
            getSupportActionBar().setDisplayShowTitleEnabled(true);
        }
    }


}



