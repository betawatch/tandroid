// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yv {
    public long a;
    public Bitmap b;

    public static yv a(VideoPlayerHolderBase videoPlayerHolderBase, xv xvVar) {
        yv yvVar = new yv();
        yvVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = xvVar.n;
            TextureView textureView2 = xvVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    hl.y0(surface, createBitmap);
                    surface.release();
                    yvVar.b = createBitmap;
                    return yvVar;
                }
                yvVar.b = textureView2.getBitmap();
            }
        }
        return yvVar;
    }
}
