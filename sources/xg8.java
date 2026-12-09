// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg8 implements vd, bk, xe9, m8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh8 b;

    public /* synthetic */ xg8(eh8 eh8Var, byte b) {
        this.a = b;
        this.b = eh8Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        eh8 eh8Var = this.b;
        switch (b) {
            case 1:
                eh8Var.j0(i, z);
                break;
            default:
                eh8Var.j0(i, z);
                break;
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        eh8 eh8Var = this.b;
        if (eh8Var.Z) {
            eh8Var.f0(view, eh8Var.K.e.get(i));
            return true;
        }
        if (!(view instanceof xf8)) {
            return false;
        }
        mg9 mg9Var = eh8Var.W;
        boolean z = !((xf8) view).b();
        eh8Var.Y = z;
        mg9Var.d(i, view, z);
        return false;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        eh8 eh8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (eh8Var = this.b).n0) != null && o8Var.isShowing()) {
            eh8Var.n0.d(true);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        eh8 eh8Var = this.b;
        dh8 dh8Var = eh8Var.u0;
        if (dh8Var != null) {
            dh8Var.e();
        } else {
            eh8Var.c0();
        }
    }
}
