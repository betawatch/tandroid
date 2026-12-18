// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xw {
    public long a;
    public Bitmap b;

    public static xw a(VideoPlayerHolderBase videoPlayerHolderBase, ww wwVar) {
        xw xwVar = new xw();
        xwVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = wwVar.n;
            TextureView textureView2 = wwVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    cm.y0(surface, createBitmap);
                    surface.release();
                    xwVar.b = createBitmap;
                    return xwVar;
                }
                xwVar.b = textureView2.getBitmap();
            }
        }
        return xwVar;
    }
}
