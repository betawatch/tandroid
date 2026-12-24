// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ys8 extends m2d {
    public final /* synthetic */ byte v0;
    public final /* synthetic */ f38 w0;

    public /* synthetic */ ys8(f38 f38Var, byte b) {
        this.v0 = b;
        this.w0 = f38Var;
    }

    @Override // m2d
    public final void f0() {
        byte b = this.v0;
        f38 f38Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) f38Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.Y8) {
                    hq.F(S());
                    hq.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) f38Var).Y.a(false, true);
                break;
        }
    }

    @Override // m2d
    public final void g0() {
        byte b = this.v0;
        f38 f38Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) f38Var;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r1(true);
                if (!photoViewer.Y8) {
                    hq.F(S());
                    hq.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) f38Var).Y.a(true, true);
                break;
        }
    }

    @Override // m2d
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.Y8) {
                    hq.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // m2d, cx8
    public final void onRenderedFirstFrame() {
        ow8 j;
        switch (this.v0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.O2();
                if (!hq.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.Y8) {
                    hq.F(S());
                    ae4 ae4Var = this.d;
                    float f = 1.0f;
                    if (ae4Var != null && (j = ae4Var.j()) != null) {
                        f = j.a;
                    }
                    hq.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // m2d
    public final void t0(boolean z) {
        switch (this.v0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.w0).Y.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // m2d
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).Y8) {
                    hq.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
