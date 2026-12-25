// default package

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xp2 extends VideoPlayerHolderBase {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((yp2) this.b).p.r0;
            default:
                return super.needRepeat();
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onRenderedFirstFrame() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yp2 yp2Var = (yp2) obj;
                yp2Var.f = true;
                yp2Var.p.invalidate();
                break;
            default:
                r1d r1dVar = (r1d) obj;
                TextureView textureView = r1dVar.R;
                if (textureView != null && !r1dVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new rhb(this, (byte) 26)).setDuration(200L);
                    break;
                }
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                r1d r1dVar = (r1d) this.b;
                xp2 xp2Var = r1dVar.P;
                if (xp2Var != null) {
                    if (i != 4) {
                        if (i == 1) {
                            xp2Var.play();
                            break;
                        }
                    } else {
                        xp2Var.seekTo(0L);
                        r1dVar.P.play();
                        break;
                    }
                }
                break;
            default:
                super.onStateChanged(z, i);
                break;
        }
    }

    @Override // org.telegram.messenger.video.VideoPlayerHolderBase
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                cn.g3(new wp2(this, i, i2, i3, (byte) 0));
                break;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                break;
        }
    }
}
