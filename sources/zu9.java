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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zu9 implements wk8 {
    public final zk8 a = ee3.b().h(this);
    public al8 b;

    @Override // wk8
    public final boolean A(boolean z, float f, v5a v5aVar) {
        return false;
    }

    @Override // wk8
    public final boolean B() {
        return false;
    }

    @Override // wk8
    public final boolean B0() {
        return false;
    }

    @Override // wk8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // wk8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // wk8
    public final View K() {
        return null;
    }

    @Override // wk8
    public final boolean L() {
        return false;
    }

    @Override // wk8
    public final int N() {
        return 1;
    }

    @Override // wk8
    public final int Q() {
        return 1;
    }

    @Override // wk8
    public final boolean T() {
        return false;
    }

    @Override // wk8
    public final boolean U() {
        return false;
    }

    @Override // wk8
    public final qm8 Y() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override // wk8
    public final boolean a0() {
        return false;
    }

    @Override // wk8
    public final void b() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().U(e97Var, true);
        }
    }

    @Override // wk8
    public final void c0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            bnc bncVar = z.F0;
            if (bncVar != null) {
                bncVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // wk8
    public final void d(long j) {
        e97 e97Var = MediaController.z().v0;
        long duration = getDuration();
        if (e97Var == null || duration <= 0) {
            return;
        }
        MediaController.z().k0(e97Var, j / duration);
    }

    @Override // wk8
    public final boolean g() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // wk8
    public final long getDuration() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            return (long) (e97Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // wk8
    public final void j() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().V(e97Var);
        }
    }

    @Override // wk8
    public final long k() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null) {
            return 0L;
        }
        return (long) (e97Var.M0() * e97Var.b0 * 1000.0d);
    }

    @Override // wk8
    public final int n0() {
        return 1;
    }

    @Override // wk8
    public final float o0() {
        return 0.0f;
    }

    @Override // wk8
    public final int p() {
        return 0;
    }

    @Override // wk8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // wk8
    public final boolean s() {
        TLRPC.Message message;
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null) {
            return false;
        }
        if (!e97Var.g4() && ((message = e97Var.k) == null || !message.noforwards)) {
            long B0 = e97.B0(message);
            if (!uh3.B(B0) && !kh7.s1(e97Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // wk8
    public final boolean w0() {
        return false;
    }

    @Override // wk8
    public final boolean z() {
        return false;
    }

    @Override // wk8
    public final void D0(int i) {
    }

    @Override // wk8
    public final void G(View view) {
    }

    @Override // wk8
    public final void J(View view) {
    }

    @Override // wk8
    public final void M(al8 al8Var) {
    }

    @Override // wk8
    public final void P() {
    }

    @Override // wk8
    public final void R(float f) {
    }

    @Override // wk8
    public final void j0(View view) {
    }

    @Override // wk8
    public final void l(View view) {
    }

    @Override // wk8
    public final void l0() {
    }

    @Override // wk8
    public final void s0(int i, ArrayList arrayList) {
    }

    @Override // wk8
    public final void u0(Canvas canvas, int i, int i2) {
    }
}
