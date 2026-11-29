// default package

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o22 b;

    public /* synthetic */ vr0(o22 o22Var, byte b) {
        this.a = b;
        this.b = o22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g22 g22Var;
        f72 f72Var;
        byte b = this.a;
        boolean z = false;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                o22Var.hide();
                break;
            case 1:
                qv3 qv3Var = o22Var.W1 ? o22Var.M2 : o22Var.B2;
                o22Var.x1(qv3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(qv3Var.getText().toString().trim()));
                break;
            case 2:
                o22Var.A0 = null;
                o22Var.B0 = (byte) 0;
                o22Var.H();
                break;
            case 3:
                o22 o22Var2 = this.b;
                py1 py1Var = o22Var2.b2;
                long i = py1Var != null ? py1Var.i() : 0L;
                v12 v12Var = o22Var2.F2;
                o22Var2.K2 = i;
                v12Var.setEffect(i);
                g22 g22Var2 = o22Var2.v2;
                if (g22Var2 == o22Var2.d2 || g22Var2 == o22Var2.k2) {
                    z = o22Var2.q1(false, 0, 0, i, o22Var2.b1());
                } else if (!g22Var2.K(false, 0, 0, i, o22Var2.b1())) {
                    o22Var2.dismiss();
                }
                py1 py1Var2 = o22Var2.b2;
                if (py1Var2 != null) {
                    py1Var2.f(!z);
                    o22Var2.b2 = null;
                    break;
                }
                break;
            case 4:
                o22Var.p1();
                break;
            case 5:
                o22Var.a(true);
                e eVar = o22Var.Z1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            default:
                o22Var.q3 = null;
                g22 g22Var3 = o22Var.v2;
                if (g22Var3 != o22Var.d2 && (g22Var = o22Var.w2) != (f72Var = o22Var.k2) && g22Var3 != g22Var && g22Var3 != f72Var) {
                    o22Var.b.removeView(g22Var3);
                }
                o22Var.v2.setVisibility(8);
                o22Var.v2.t();
                o22Var.w2.I();
                o22Var.v2 = o22Var.w2;
                o22Var.w2 = null;
                int[] iArr = o22Var.Y3;
                iArr[0] = iArr[1];
                o22Var.r1(o22Var.W1, false);
                o22Var.H1();
                break;
        }
    }
}
