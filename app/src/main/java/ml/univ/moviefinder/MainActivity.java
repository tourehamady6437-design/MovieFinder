package ml.univ.moviefinder;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager;
import java.util.ArrayList;
import java.util.List;

import ml.univ.moviefinder.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MovieFinder";
    private ActivityMainBinding binding;
private MovieAdapter movieAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        movieAdapter = new MovieAdapter();
        int spanCount = getResources().getInteger(R.integer.span_count);
        binding.rvMovies.setLayoutManager(new GridLayoutManager(this, spanCount));
        binding.rvMovies.setAdapter(movieAdapter);
        binding.btnSearch.setOnClickListener(v -> onSearchClicked());
    }

    private void onSearchClicked() {
        String query = binding.etQuery.getText().toString().trim();
        Log.d(TAG, "Recherche : " + query);
        binding.tvMessage.setText(getString(R.string.msg_searching, query));

        List<Movie> results = new ArrayList<>();
        for (Movie m : FakeData.movies()) {
            if (m.getTitle().toLowerCase().contains(query.toLowerCase())) {
                results.add(m);
            }
        }

     movieAdapter.setMovies(results);
        binding.tvMessage.setText(results.isEmpty()
                ? getString(R.string.msg_no_result)
                : getString(R.string.msg_welcome));
    }

}