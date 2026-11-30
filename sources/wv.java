// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wv extends VideoPlayerHolderBase {
    public final /* synthetic */ xv a;

    public wv(xv xvVar) {
        this.a = xvVar;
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
        xv xvVar = this.a;
        xvVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = xvVar.M;
        if (pageblockvideo != null) {
            wj5 wj5Var = xvVar.a;
            ej6 ej6Var = wj5Var.E;
            long j = pageblockvideo.video_id;
            yv a = yv.a(wj5Var.x, xvVar);
            xvVar.c(a);
            ej6Var.k(j, a);
        }
    }
}
