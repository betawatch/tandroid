// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh8 implements vd, bk, wf9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ci8 b;

    public /* synthetic */ vh8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 1:
                ci8Var.k0(i, z);
                break;
            default:
                ci8Var.k0(i, z);
                break;
        }
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        ci8 ci8Var = this.b;
        if (ci8Var.Z) {
            ci8Var.g0(view, ci8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof wg8)) {
            return false;
        }
        lh9 lh9Var = ci8Var.W;
        boolean z = !((wg8) view).c();
        ci8Var.Y = z;
        lh9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ci8 ci8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ci8Var = this.b).n0) != null && o8Var.isShowing()) {
            ci8Var.n0.d(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ci8 ci8Var = this.b;
        bi8 bi8Var = ci8Var.u0;
        if (bi8Var != null) {
            bi8Var.d();
        } else {
            ci8Var.d0();
        }
    }
}
