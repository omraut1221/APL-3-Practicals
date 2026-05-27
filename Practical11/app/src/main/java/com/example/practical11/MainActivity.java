package com.example.practical11;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class MainActivity extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {

    private TextView statusText;
    private Button showPopupBtn;
    private TextView contextMenuText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup Toolbar as ActionBar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize views
        statusText = findViewById(R.id.statusText);
        showPopupBtn = findViewById(R.id.showPopupBtn);
        contextMenuText = findViewById(R.id.contextMenuText);

        // IMPORTANT: Register context menu for the TextView
        registerForContextMenu(contextMenuText);

        // Set click listener for Popup Menu button
        showPopupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopupMenu(v);
            }
        });
    }

    // ==================== OPTIONS MENU ====================
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_new) {
            Toast.makeText(this, "New item created", Toast.LENGTH_SHORT).show();
            statusText.setText("Options Menu: New clicked");
            return true;
        } else if (id == R.id.action_open) {
            Toast.makeText(this, "Opening file...", Toast.LENGTH_SHORT).show();
            statusText.setText("Options Menu: Open clicked");
            return true;
        } else if (id == R.id.action_save) {
            Toast.makeText(this, "Saved successfully", Toast.LENGTH_SHORT).show();
            statusText.setText("Options Menu: Save clicked");
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Opening settings", Toast.LENGTH_SHORT).show();
            statusText.setText("Options Menu: Settings clicked");
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "About this app", Toast.LENGTH_SHORT).show();
            statusText.setText("Options Menu: About clicked");
            return true;
        } else if (id == R.id.action_share) {
            Toast.makeText(this, "Share option selected", Toast.LENGTH_SHORT).show();
            statusText.setText("Options Menu: Share clicked");
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // ==================== CONTEXT MENU ====================
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Select Action");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.context_copy) {
            Toast.makeText(this, "Text copied", Toast.LENGTH_SHORT).show();
            statusText.setText("Context Menu: Copy clicked");
            return true;
        } else if (id == R.id.context_cut) {
            Toast.makeText(this, "Text cut", Toast.LENGTH_SHORT).show();
            statusText.setText("Context Menu: Cut clicked");
            return true;
        } else if (id == R.id.context_paste) {
            Toast.makeText(this, "Text pasted", Toast.LENGTH_SHORT).show();
            statusText.setText("Context Menu: Paste clicked");
            return true;
        } else if (id == R.id.context_delete) {
            Toast.makeText(this, "Text deleted", Toast.LENGTH_SHORT).show();
            statusText.setText("Context Menu: Delete clicked");
            return true;
        } else if (id == R.id.context_select_all) {
            Toast.makeText(this, "All text selected", Toast.LENGTH_SHORT).show();
            statusText.setText("Context Menu: Select All clicked");
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // ==================== POPUP MENU ====================
    private void showPopupMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.setOnMenuItemClickListener(this);
        popupMenu.inflate(R.menu.popup_menu);
        popupMenu.show();
    }

    @Override
    public boolean onMenuItemClick(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.popup_edit) {
            Toast.makeText(this, "Edit option selected", Toast.LENGTH_SHORT).show();
            statusText.setText("Popup Menu: Edit clicked");
            return true;
        } else if (id == R.id.popup_delete) {
            Toast.makeText(this, "Delete option selected", Toast.LENGTH_SHORT).show();
            statusText.setText("Popup Menu: Delete clicked");
            return true;
        } else if (id == R.id.popup_refresh) {
            Toast.makeText(this, "Refreshing...", Toast.LENGTH_SHORT).show();
            statusText.setText("Popup Menu: Refresh clicked");
            return true;
        } else if (id == R.id.popup_settings) {
            Toast.makeText(this, "Settings opened", Toast.LENGTH_SHORT).show();
            statusText.setText("Popup Menu: Settings clicked");
            return true;
        }

        return false;
    }
}