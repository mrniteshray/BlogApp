package xcom.niteshray.blogapp.core.webview

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlinx.cinterop.ExperimentalForeignApi
import platform.CoreGraphics.CGRectMake
import platform.Foundation.NSURL
import platform.Foundation.NSURLRequest
import platform.UIKit.UIColor
import platform.UIKit.systemBackgroundColor
import platform.WebKit.WKAudiovisualMediaTypeNone
import platform.WebKit.WKUserContentController
import platform.WebKit.WKWebView
import platform.WebKit.WKWebViewConfiguration
import platform.WebKit.javaScriptEnabled

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun PlatformWebView(
    url: String,
    modifier: Modifier,
) {

    UIKitView(
        modifier = modifier,
        factory = {
            val config = WKWebViewConfiguration().apply {
                mediaTypesRequiringUserActionForPlayback = WKAudiovisualMediaTypeNone
                allowsInlineMediaPlayback = true
                preferences.javaScriptEnabled = true
                preferences.javaScriptCanOpenWindowsAutomatically = true
                setUserContentController(WKUserContentController())
                upgradeKnownHostsToHTTPS = false
                allowsAirPlayForMediaPlayback = true
                suppressesIncrementalRendering = false
            }

            val webView = WKWebView(
                frame = CGRectMake(0.0, 0.0, 0.0, 0.0),
                configuration = config
            ).apply {
                setOpaque(false)
                backgroundColor = UIColor.systemBackgroundColor
                scrollView.scrollEnabled = true
                scrollView.bounces = true
                scrollView.showsVerticalScrollIndicator = true
                scrollView.showsHorizontalScrollIndicator = true
                allowsBackForwardNavigationGestures = true
                allowsLinkPreview = true
            }


            NSURL.URLWithString(url)?.let { nsUrl ->
                val request = NSURLRequest.requestWithURL(nsUrl)
                webView.loadRequest(request)
            }

            webView
        },
        update = { webView ->
            val currentUrl = webView.URL?.absoluteString
            if (currentUrl != url) {
                NSURL.URLWithString(url)?.let { nsUrl ->
                    val request = NSURLRequest.requestWithURL(nsUrl)
                    webView.loadRequest(request)
                }
            }
        }
    )
}
