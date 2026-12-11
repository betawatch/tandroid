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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wv9 implements am8 {
    public final dm8 a = ne3.b().h(this);
    public em8 b;

    @Override // am8
    public final boolean G() {
        return false;
    }

    @Override // am8
    public final boolean H(boolean z, float f, t6a t6aVar) {
        return false;
    }

    @Override // am8
    public final boolean H0() {
        return false;
    }

    @Override // am8
    public final boolean I() {
        return false;
    }

    @Override // am8
    public final boolean K0() {
        return false;
    }

    @Override // am8
    public final void L(Rect rect) {
        rect.setEmpty();
    }

    @Override // am8
    public final View M(LaunchActivity launchActivity) {
        return null;
    }

    @Override // am8
    public final View R() {
        return null;
    }

    @Override // am8
    public final boolean S() {
        return false;
    }

    @Override // am8
    public final int U() {
        return 1;
    }

    @Override // am8
    public final int X() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override // am8
    public final boolean a0() {
        return false;
    }

    @Override // am8
    public final void b() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            MediaController.y().Q(ca7Var, true);
        }
    }

    @Override // am8
    public final boolean b0() {
        return false;
    }

    @Override // am8
    public final void e(long j) {
        ca7 ca7Var = MediaController.y().v0;
        long duration = getDuration();
        if (ca7Var == null || duration <= 0) {
            return;
        }
        MediaController.y().g0(ca7Var, j / duration);
    }

    @Override // am8
    public final un8 e0() {
        return null;
    }

    @Override // am8
    public final boolean f() {
        return (MediaController.y().v0 == null || MediaController.y().H()) ? false : true;
    }

    @Override // am8
    public final long getDuration() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            return (long) (ca7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // am8
    public final void i() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            MediaController.y().R(ca7Var);
        }
    }

    @Override // am8
    public final boolean j0() {
        return false;
    }

    @Override // am8
    public final long k() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var == null) {
            return 0L;
        }
        return (long) (ca7Var.M0() * ca7Var.b0 * 1000.0d);
    }

    @Override // am8
    public final void l0() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            tnc tncVar = y.F0;
            if (tncVar != null) {
                tncVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override // am8
    public final int p() {
        return 0;
    }

    @Override // am8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // am8
    public final int v0() {
        return 1;
    }

    @Override // am8
    public final float x0() {
        return 0.0f;
    }

    @Override // am8
    public final boolean z() {
        TLRPC.Message message;
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var == null) {
            return false;
        }
        if (!ca7Var.g4() && ((message = ca7Var.k) == null || !message.noforwards)) {
            long B0 = ca7.B0(message);
            if (!fi3.B(B0) && !li7.s1(ca7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // am8
    public final void L0(int i) {
    }

    @Override // am8
    public final void N(View view) {
    }

    @Override // am8
    public final void Q(View view) {
    }

    @Override // am8
    public final void T(em8 em8Var) {
    }

    @Override // am8
    public final void W() {
    }

    @Override // am8
    public final void Y(float f) {
    }

    @Override // am8
    public final void l(View view) {
    }

    @Override // am8
    public final void s0(View view) {
    }

    @Override // am8
    public final void t0() {
    }

    @Override // am8
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override // am8
    public final void E0(Canvas canvas, int i, int i2) {
    }
}
