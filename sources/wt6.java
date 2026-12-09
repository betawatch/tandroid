// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wt6 implements boc {
    public final /* synthetic */ int a;
    public final /* synthetic */ pa7 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public wt6(MediaController mediaController, int i, pa7 pa7Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = pa7Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // boc
    public final void onError(doc docVar, Exception exc) {
        mf4.g(exc, true);
    }

    @Override // boc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.E();
        gy gyVar = mediaController.M0;
        if (gyVar != null && !gyVar.d) {
            mediaController.N0 = true;
            gyVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !fp.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // boc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.L0(this.b, this.c, this.d, z, i);
    }

    @Override // boc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // boc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        gy gyVar = mediaController.M0;
        if (gyVar != null) {
            gyVar.a(f2, 0);
        }
    }

    @Override // boc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // boc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // boc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // boc
    public final void onRenderedFirstFrame(ok okVar) {
    }
}
