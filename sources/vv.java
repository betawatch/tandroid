// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vv extends VideoPlayerHolderBase {
    public final /* synthetic */ wv a;

    public vv(wv wvVar) {
        this.a = wvVar;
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
        wv wvVar = this.a;
        wvVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = wvVar.M;
        if (pageblockvideo != null) {
            xl5 xl5Var = wvVar.a;
            fl6 fl6Var = xl5Var.E;
            long j = pageblockvideo.video_id;
            xv a = xv.a(xl5Var.x, wvVar);
            wvVar.c(a);
            fl6Var.k(j, a);
        }
    }
}
