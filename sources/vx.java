// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vx extends VideoPlayerHolderBase {
    public final /* synthetic */ wx a;

    public vx(wx wxVar) {
        this.a = wxVar;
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
        wx wxVar = this.a;
        wxVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = wxVar.P;
        if (pageblockvideo != null) {
            iv5 iv5Var = wxVar.a;
            mv6 mv6Var = iv5Var.H;
            long j = pageblockvideo.video_id;
            xx a = xx.a(iv5Var.x, wxVar);
            wxVar.c(a);
            mv6Var.k(j, a);
        }
    }
}
