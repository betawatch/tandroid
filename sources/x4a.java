// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x4a implements eu8 {
    public final hu8 a = qh3.c().h(this);
    public iu8 b;
    public h5a c;

    @Override // eu8
    public final boolean A() {
        return false;
    }

    @Override // eu8
    public final boolean D0() {
        return false;
    }

    @Override // eu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // eu8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // eu8
    public final boolean G0() {
        return false;
    }

    @Override // eu8
    public final boolean H() {
        hh7 hh7Var = MediaController.x().y0;
        h6a V1 = (hh7Var == null || !hh7Var.s4() || hh7Var.I0() == null) ? null : hh7Var.V1(g6a.a(hh7Var.I0().id));
        return V1 != null && MediaController.x().A(hh7Var) <= V1.e + 100;
    }

    @Override // eu8
    public final View J() {
        return null;
    }

    @Override // eu8
    public final boolean L() {
        return false;
    }

    @Override // eu8
    public final int N() {
        return 1;
    }

    @Override // eu8
    public final int R() {
        return 1;
    }

    @Override // eu8
    public final boolean U() {
        return false;
    }

    @Override // eu8
    public final boolean V() {
        return false;
    }

    @Override // eu8
    public final zv8 X() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override // eu8
    public final boolean a0() {
        return false;
    }

    @Override // eu8
    public final void b() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            MediaController.x().P(hh7Var, true);
        }
    }

    @Override // eu8
    public final void c(long j) {
        hh7 hh7Var = MediaController.x().y0;
        long duration = getDuration();
        if (hh7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(hh7Var, j / duration);
    }

    @Override // eu8
    public final void e0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            cke ckeVar = x.I0;
            if (ckeVar != null) {
                ckeVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // eu8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // eu8
    public final long getDuration() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            return (long) (hh7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // eu8
    public final void i() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var != null) {
            MediaController.x().Q(hh7Var);
        }
    }

    @Override // eu8
    public final long j() {
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null) {
            return 0L;
        }
        return (long) (hh7Var.P0() * hh7Var.b0 * 1000.0d);
    }

    @Override // eu8
    public final int p() {
        return 0;
    }

    @Override // eu8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // eu8
    public final int q0() {
        return 1;
    }

    @Override // eu8
    public final h5a r0() {
        hh7 hh7Var = MediaController.x().y0;
        h6a V1 = (hh7Var == null || !hh7Var.s4() || hh7Var.I0() == null) ? null : hh7Var.V1(g6a.a(hh7Var.I0().id));
        if (V1 == null) {
            return null;
        }
        h5a h5aVar = this.c;
        if (h5aVar == null) {
            h5aVar = new h5a();
            this.c = h5aVar;
        }
        h5aVar.f(V1, Math.max(0L, MediaController.x().A(hh7Var)));
        return this.c;
    }

    @Override // eu8
    public final boolean t() {
        TLRPC.Message message;
        hh7 hh7Var = MediaController.x().y0;
        if (hh7Var == null) {
            return false;
        }
        if (!hh7Var.r4() && ((message = hh7Var.k) == null || !message.noforwards)) {
            long E0 = hh7.E0(message);
            if (!cm3.B(E0) && !wp7.w1(hh7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // eu8
    public final float t0() {
        return 0.0f;
    }

    @Override // eu8
    public final boolean y() {
        return false;
    }

    @Override // eu8
    public final boolean z(boolean z, float f, ega egaVar) {
        return false;
    }

    @Override // eu8
    public final boolean z0() {
        TLRPC.Document I0;
        hh7 hh7Var = MediaController.x().y0;
        return (hh7Var == null || (I0 = hh7Var.I0()) == null || hh7Var.V1(g6a.a(I0.id)) == null) ? false : true;
    }

    @Override // eu8
    public final void P() {
    }

    @Override // eu8
    public final void p0() {
    }

    @Override // eu8
    public final void G(View view) {
    }

    @Override // eu8
    public final void H0(int i) {
    }

    @Override // eu8
    public final void I(View view) {
    }

    @Override // eu8
    public final void M(iu8 iu8Var) {
    }

    @Override // eu8
    public final void S(float f) {
    }

    @Override // eu8
    public final void i0(View view) {
    }

    @Override // eu8
    public final void m(View view) {
    }

    @Override // eu8
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override // eu8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
