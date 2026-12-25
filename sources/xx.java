// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xx {
    public long a;
    public Bitmap b;

    public static xx a(VideoPlayerHolderBase videoPlayerHolderBase, wx wxVar) {
        xx xxVar = new xx();
        xxVar.a = videoPlayerHolderBase.getCurrentPosition();
        if (videoPlayerHolderBase.firstFrameRendered) {
            TextureView textureView = wxVar.n;
            TextureView textureView2 = wxVar.n;
            if (textureView != null && textureView.getSurfaceTexture() != null) {
                if (Build.VERSION.SDK_INT >= 24) {
                    Surface surface = new Surface(textureView2.getSurfaceTexture());
                    Bitmap createBitmap = Bitmap.createBitmap(textureView2.getMeasuredWidth(), textureView2.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                    cn.z0(surface, createBitmap);
                    surface.release();
                    xxVar.b = createBitmap;
                    return xxVar;
                }
                xxVar.b = textureView2.getBitmap();
            }
        }
        return xxVar;
    }
}
