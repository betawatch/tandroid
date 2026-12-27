// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wua implements z95, v68, m8, aa5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bwa b;

    public /* synthetic */ wua(bwa bwaVar, byte b) {
        this.a = b;
        this.b = bwaVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        WindowInsets g = h8fVar.g();
        bwa bwaVar = this.b;
        bwaVar.n0(g);
        r26 f = h8fVar.a.f(519);
        if (!bwaVar.A2.equals(f)) {
            bwaVar.A2 = f;
            bwaVar.c.requestLayout();
        }
        return h8f.b;
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.X5, this.b.K0);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        bwa bwaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = bwaVar.D2) != null && o8Var.isShowing()) {
                    bwaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var2 = bwaVar.D2) != null && o8Var2.isShowing()) {
                    bwaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // z95
    public final void r(int i) {
        bwa bwaVar = this.b;
        jx3 jx3Var = bwaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || jx3Var == null) {
            return;
        }
        if (wzf.a(i, 4)) {
            jx3Var.h(bwaVar.Y0.e());
        }
        jx3Var.e(bwaVar.N2, bwaVar.b.getWidth(), bwaVar.b.getHeight());
    }
}
