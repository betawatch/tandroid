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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w5a implements ev8 {
    public final hv8 a = rh3.c().h(this);
    public iv8 b;
    public g6a c;

    @Override // ev8
    public final boolean A() {
        return false;
    }

    @Override // ev8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // ev8
    public final boolean E0() {
        return false;
    }

    @Override // ev8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // ev8
    public final boolean F0() {
        return false;
    }

    @Override // ev8
    public final boolean H() {
        vh7 vh7Var = MediaController.x().y0;
        g7a V1 = (vh7Var == null || !vh7Var.s4() || vh7Var.I0() == null) ? null : vh7Var.V1(f7a.a(vh7Var.I0().id));
        return V1 != null && MediaController.x().A(vh7Var) <= V1.e + 100;
    }

    @Override // ev8
    public final View J() {
        return null;
    }

    @Override // ev8
    public final boolean L() {
        return false;
    }

    @Override // ev8
    public final int N() {
        return 1;
    }

    @Override // ev8
    public final int R() {
        return 1;
    }

    @Override // ev8
    public final boolean U() {
        return false;
    }

    @Override // ev8
    public final boolean V() {
        return false;
    }

    @Override // ev8
    public final zw8 X() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override // ev8
    public final boolean a0() {
        return false;
    }

    @Override // ev8
    public final void b() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().P(vh7Var, true);
        }
    }

    @Override // ev8
    public final void c(long j) {
        vh7 vh7Var = MediaController.x().y0;
        long duration = getDuration();
        if (vh7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(vh7Var, j / duration);
    }

    @Override // ev8
    public final void e0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            rle rleVar = x.I0;
            if (rleVar != null) {
                rleVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // ev8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // ev8
    public final long getDuration() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            return (long) (vh7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // ev8
    public final void i() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().Q(vh7Var);
        }
    }

    @Override // ev8
    public final long j() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null) {
            return 0L;
        }
        return (long) (vh7Var.P0() * vh7Var.b0 * 1000.0d);
    }

    @Override // ev8
    public final int p() {
        return 0;
    }

    @Override // ev8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // ev8
    public final int q0() {
        return 1;
    }

    @Override // ev8
    public final g6a s0() {
        vh7 vh7Var = MediaController.x().y0;
        g7a V1 = (vh7Var == null || !vh7Var.s4() || vh7Var.I0() == null) ? null : vh7Var.V1(f7a.a(vh7Var.I0().id));
        if (V1 == null) {
            return null;
        }
        g6a g6aVar = this.c;
        if (g6aVar == null) {
            g6aVar = new g6a();
            this.c = g6aVar;
        }
        g6aVar.f(V1, Math.max(0L, MediaController.x().A(vh7Var)));
        return this.c;
    }

    @Override // ev8
    public final boolean t() {
        TLRPC.Message message;
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null) {
            return false;
        }
        if (!vh7Var.r4() && ((message = vh7Var.k) == null || !message.noforwards)) {
            long E0 = vh7.E0(message);
            if (!dm3.B(E0) && !kq7.w1(vh7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // ev8
    public final float t0() {
        return 0.0f;
    }

    @Override // ev8
    public final boolean y() {
        return false;
    }

    @Override // ev8
    public final boolean y0() {
        TLRPC.Document I0;
        vh7 vh7Var = MediaController.x().y0;
        return (vh7Var == null || (I0 = vh7Var.I0()) == null || vh7Var.V1(f7a.a(I0.id)) == null) ? false : true;
    }

    @Override // ev8
    public final boolean z(boolean z, float f, dha dhaVar) {
        return false;
    }

    @Override // ev8
    public final void P() {
    }

    @Override // ev8
    public final void p0() {
    }

    @Override // ev8
    public final void G(View view) {
    }

    @Override // ev8
    public final void H0(int i) {
    }

    @Override // ev8
    public final void I(View view) {
    }

    @Override // ev8
    public final void M(iv8 iv8Var) {
    }

    @Override // ev8
    public final void S(float f) {
    }

    @Override // ev8
    public final void i0(View view) {
    }

    @Override // ev8
    public final void m(View view) {
    }

    @Override // ev8
    public final void w0(int i, ArrayList arrayList) {
    }

    @Override // ev8
    public final void x0(Canvas canvas, int i, int i2) {
    }
}
