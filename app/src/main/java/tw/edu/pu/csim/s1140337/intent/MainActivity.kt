package tw.edu.pu.csim.s1140337.intent

import android.app.SearchManager
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import tw.edu.pu.csim.s1140337.intent.ui.theme.IntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IntentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    // 取得 Compose 目前的 Context
    val context = LocalContext.current

    Column(modifier = modifier) {
        Text(text = "這是第一個 Activity 畫面！")

        Button(
            onClick = {
                // 建立顯式 Intent，明確指定目標為 DetailActivity
                val intent = Intent(context, DetailActivity::class.java)

                // 啟動 Activity
                context.startActivity(intent)
            }
        ) {
            Text("開啟 DetailActivity")
        }

        // (1) 開啟瀏覽器 (P.11)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            // 使用 apply 區塊，明確示範 action 與 data 屬性的設定
            val intent = Intent().apply {
                // 設定 Action (動作：檢視 / 開啟)
                action = Intent.ACTION_VIEW

                // 設定 Data (資料：網址 URI)
                data = Uri.parse("https://www.pu.edu.tw")
            }

            context.startActivity(intent)
        }) {
            Text("開啟 靜宜大學 首頁")
        }

        // (2) 寄發電子郵件 (P.12 - P.13)
        Spacer(modifier = Modifier.height(16.dp))
        // 郵件主旨
        val subject = Uri.encode("測試信")
        // 郵件本文
        val body = Uri.encode("子青老師您好：\n\n我是修習 Android App 課程的學生")

        Button(onClick = {
            val intent = Intent().apply {
                action = Intent.ACTION_SENDTO
                data = Uri.parse("mailto:tcyang@gm.pu.edu.tw?subject=$subject&body=$body")
            }
            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                // 找不到支援的 App 時執行的備用方案
                Toast.makeText(
                    context,
                    "未找到支援的郵件應用程式",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text("寄信給 子青老師")
        }

        // (3) 搜尋 Web 資料 (P.14)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val intent = Intent().apply {
                // 設定 Action 為系統網頁搜尋
                action = Intent.ACTION_WEB_SEARCH

                // 使用 SearchManager.QUERY 帶入搜尋關鍵字
                putExtra(SearchManager.QUERY, "楊子青")
            }
            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "找不到支援搜尋的應用程式",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text("查詢：楊子青")
        }

        // (4) 查詢地圖 (P.15)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val intent = Intent().apply {
                action = Intent.ACTION_VIEW
                // 設定 geo 協定 與 緯度,經度座標
                data = Uri.parse("geo:24.2267756,120.5771591")
            }

            try {
                context.startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(
                    context,
                    "未找到支援地圖的應用程式",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text("開啟地圖位置")
        }

        // (5) 切換到應用程式的設定 (P.17)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            val intent = Intent().apply {
                action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
                data = Uri.fromParts(
                    "package",
                    context.packageName,
                    null
                )
            }
            context.startActivity(intent)
        }) {
            Text("開啟本 App 設定頁")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    IntentTheme {
        MainScreen()
    }
}