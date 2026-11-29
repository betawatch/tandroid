// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yw {
    public long a;
    public Bitmap b;

    public static yw a(VideoPlayerHolderBase videoPlayerHolderBase, xw xwVar) {
        yw ywVar = new yw();
        ywVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = xwVar.n;
            TextureView textureView2 = xwVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    hm.x0(surface, createBitmap);
                    surface.release();
                    ywVar.b = createBitmap;
                    return ywVar;
                }
                ywVar.b = textureView2.getBitmap();
            }
        }
        return ywVar;
    }
}
