// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
            ev5 ev5Var = wxVar.a;
            jv6 jv6Var = ev5Var.H;
            long j = pageblockvideo.video_id;
            xx a = xx.a(ev5Var.x, wxVar);
            wxVar.c(a);
            jv6Var.k(j, a);
        }
    }
}
