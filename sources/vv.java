// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
            yl5 yl5Var = wvVar.a;
            gl6 gl6Var = yl5Var.E;
            long j = pageblockvideo.video_id;
            xv a = xv.a(yl5Var.x, wvVar);
            wvVar.c(a);
            gl6Var.k(j, a);
        }
    }
}
