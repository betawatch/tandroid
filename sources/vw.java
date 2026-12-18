// default package

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vw extends VideoPlayerHolderBase {
    public final /* synthetic */ ww a;

    public vw(ww wwVar) {
        this.a = wwVar;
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
        ww wwVar = this.a;
        wwVar.n.setAlpha(1.0f);
        TL_iv.pageBlockVideo pageblockvideo = wwVar.P;
        if (pageblockvideo != null) {
            bu5 bu5Var = wwVar.a;
            cu6 cu6Var = bu5Var.H;
            long j = pageblockvideo.video_id;
            xw a = xw.a(bu5Var.x, wwVar);
            wwVar.c(a);
            cu6Var.k(j, a);
        }
    }
}
