// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wva implements aa5, s78, m8, ba5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bxa b;

    public /* synthetic */ wva(bxa bxaVar, byte b) {
        this.a = b;
        this.b = bxaVar;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        WindowInsets g = w9fVar.g();
        bxa bxaVar = this.b;
        bxaVar.n0(g);
        t26 f = w9fVar.a.f(519);
        if (!bxaVar.A2.equals(f)) {
            bxaVar.A2 = f;
            bxaVar.c.requestLayout();
        }
        return w9f.b;
    }

    @Override // ba5
    public final int c() {
        return ord.u0(ord.X5, this.b.K0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        bxa bxaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = bxaVar.D2) != null && o8Var.isShowing()) {
                    bxaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = bxaVar.D2) != null && o8Var2.isShowing()) {
                    bxaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // aa5
    public final void r(int i) {
        bxa bxaVar = this.b;
        kx3 kx3Var = bxaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || kx3Var == null) {
            return;
        }
        if (e1g.a(i, 4)) {
            kx3Var.h(bxaVar.Y0.e());
        }
        kx3Var.e(bxaVar.N2, bxaVar.b.getWidth(), bxaVar.b.getHeight());
    }
}
