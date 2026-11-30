// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
            al5 al5Var = xvVar.a;
            ik6 ik6Var = al5Var.E;
            long j = pageblockvideo.video_id;
            yv a = yv.a(al5Var.x, xvVar);
            xvVar.c(a);
            ik6Var.k(j, a);
        }
    }
}
