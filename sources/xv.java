// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xv {
    public long a;
    public Bitmap b;

    public static xv a(VideoPlayerHolderBase videoPlayerHolderBase, wv wvVar) {
        xv xvVar = new xv();
        xvVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = wvVar.n;
            TextureView textureView2 = wvVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    gl.y0(surface, createBitmap);
                    surface.release();
                    xvVar.b = createBitmap;
                    return xvVar;
                }
                xvVar.b = textureView2.getBitmap();
            }
        }
        return xvVar;
    }
}
