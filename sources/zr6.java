// default package

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zr6 implements jlc {
    public final /* synthetic */ int a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ int[] c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ MediaController e;

    public zr6(MediaController mediaController, int i, s87 s87Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = s87Var;
        this.c = iArr;
        this.d = z;
    }

    @Override // jlc
    public final void onError(llc llcVar, Exception exc) {
        ue4.g(exc, true);
    }

    @Override // jlc
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.W1;
        MediaController mediaController = this.e;
        mediaController.D();
        ux uxVar = mediaController.M0;
        if (uxVar != null && !uxVar.d) {
            mediaController.N0 = true;
            uxVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 == null || !so.w()) {
            return;
        }
        mediaController.F0.s0(true);
    }

    @Override // jlc
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.K0(this.b, this.c, this.d, z, i);
    }

    @Override // jlc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override // jlc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2 = i2 == 0 ? 1.0f : (i * f) / i2;
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        ux uxVar = mediaController.M0;
        if (uxVar != null) {
            uxVar.a(f2, 0);
        }
    }

    @Override // jlc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // jlc
    public final void onSeekStarted(bk bkVar) {
    }

    @Override // jlc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // jlc
    public final void onRenderedFirstFrame(bk bkVar) {
    }
}
