// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ww extends VideoPlayerHolderBase {
    public final /* synthetic */ xw a;

    public ww(xw xwVar) {
        this.a = xwVar;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        return true;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
        if (this.firstFrameRendered) {
            return;
        }
        this.firstFrameRendered = true;
        xw xwVar = this.a;
        xwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = xwVar.M;
        if (pageblockvideo != null) {
            rk5 rk5Var = xwVar.a;
            zj6 zj6Var = rk5Var.E;
            long j = pageblockvideo.video_id;
            yw a = yw.a(rk5Var.x, xwVar);
            xwVar.c(a);
            zj6Var.k(j, a);
        }
    }
}
