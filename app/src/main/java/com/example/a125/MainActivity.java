package com.example.a125;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView usersRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        usersRecyclerView = findViewById(R.id.usersRecyclerView);


        List<User> users = new ArrayList<>();


        users.add(new User("Jan", "Kowalski", R.drawable.ic_avatar1));
        users.add(new User("Anna", "Nowak", R.drawable.ic_avatar2));
        users.add(new User("Piotr", "Zieliński", R.drawable.ic_avatar3));
        users.add(new User("Maria", "Wiśniewska", R.drawable.ic_avatar4));
        users.add(new User("Tomasz", "Wójcik", R.drawable.ic_avatar5));
        users.add(new User("Katarzyna", "Kamińska", R.drawable.ic_avatar1));
        users.add(new User("Michał", "Lewandowski", R.drawable.ic_avatar2));
        users.add(new User("Magdalena", "Dąbrowska", R.drawable.ic_avatar3));
        users.add(new User("Paweł", "Krawczyk", R.drawable.ic_avatar4));
        users.add(new User("Agnieszka", "Piotrowska", R.drawable.ic_avatar5));


        UserAdapter adapter = new UserAdapter(users);


        usersRecyclerView.setAdapter(adapter);


        usersRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));


    }
}