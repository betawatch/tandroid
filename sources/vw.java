// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vw {
    public long a;
    public Bitmap b;

    public static vw a(VideoPlayerHolderBase videoPlayerHolderBase, uw uwVar) {
        vw vwVar = new vw();
        vwVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = uwVar.n;
            TextureView textureView2 = uwVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    bm.y0(surface, createBitmap);
                    surface.release();
                    vwVar.b = createBitmap;
                    return vwVar;
                }
                vwVar.b = textureView2.getBitmap();
            }
        }
        return vwVar;
    }
}
