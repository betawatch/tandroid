// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xj8 extends doc {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ zu7 q0;

    public /* synthetic */ xj8(zu7 zu7Var, byte b) {
        this.p0 = b;
        this.q0 = zu7Var;
    }

    @Override // doc
    public final void f0() {
        byte b = this.p0;
        zu7 zu7Var = this.q0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) zu7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.V8) {
                    fp.F(S());
                    fp.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) zu7Var).V.a(false, true);
                break;
        }
    }

    @Override // doc
    public final void g0() {
        byte b = this.p0;
        zu7 zu7Var = this.q0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) zu7Var;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.q1(true);
                if (!photoViewer.V8) {
                    fp.F(S());
                    fp.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) zu7Var).V.a(true, true);
                break;
        }
    }

    @Override // doc
    public final void o0(long j) {
        switch (this.p0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.V8) {
                    fp.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // doc, co8
    public final void onRenderedFirstFrame() {
        pn8 j;
        switch (this.p0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.N2();
                if (!fp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.V8) {
                    fp.F(S());
                    b94 b94Var = this.d;
                    float f = 1.0f;
                    if (b94Var != null && (j = b94Var.j()) != null) {
                        f = j.a;
                    }
                    fp.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // doc
    public final void t0(boolean z) {
        switch (this.p0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.q0).V.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // doc
    public final void u0(float f) {
        switch (this.p0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.q0).V8) {
                    fp.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
