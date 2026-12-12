package btth.edu.tnhum2so;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText edtA, edtB, edtKetQua;
    Button btnCong;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ các thành phần giao diện
        edtA = findViewById(R.id.editTextText);
        edtB = findViewById(R.id.editTextText2);
        edtKetQua = findViewById(R.id.editTextText3);
        btnCong = findViewById(R.id.button);

        // Xử lý sự kiện khi nhấn nút Cộng
        btnCong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String a = edtA.getText().toString().trim();
                String b = edtB.getText().toString().trim();

                // Kiểm tra dữ liệu nhập
                if (a.isEmpty() || b.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Vui lòng nhập đầy đủ hai số!",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // Chuyển dữ liệu sang kiểu số
                    double soA = Double.parseDouble(a);
                    double soB = Double.parseDouble(b);

                    // Tính tổng
                    double tong = soA + soB;

                    // Hiển thị kết quả
                    edtKetQua.setText(String.valueOf(tong));

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this,
                            "Vui lòng nhập dữ liệu là số!",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}