// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vx {
    public long a;
    public Bitmap b;

    public static vx a(VideoPlayerHolderBase videoPlayerHolderBase, ux uxVar) {
        vx vxVar = new vx();
        vxVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = uxVar.n;
            TextureView textureView2 = uxVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    an.z0(surface, createBitmap);
                    surface.release();
                    vxVar.b = createBitmap;
                    return vxVar;
                }
                vxVar.b = textureView2.getBitmap();
            }
        }
        return vxVar;
    }
}
