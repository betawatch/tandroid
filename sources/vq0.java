// default package

import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ vq0(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k12 k12Var;
        i62 i62Var;
        byte b = this.a;
        boolean z = false;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                s12Var.hide();
                break;
            case 1:
                su3 su3Var = s12Var.W1 ? s12Var.M2 : s12Var.B2;
                s12Var.x1(su3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(su3Var.getText().toString().trim()));
                break;
            case 2:
                s12Var.A0 = null;
                s12Var.B0 = (byte) 0;
                s12Var.H();
                break;
            case 3:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.b2;
                long i = rx1Var != null ? rx1Var.i() : 0L;
                z02 z02Var = s12Var2.F2;
                s12Var2.K2 = i;
                z02Var.setEffect(i);
                k12 k12Var2 = s12Var2.v2;
                if (k12Var2 == s12Var2.d2 || k12Var2 == s12Var2.k2) {
                    z = s12Var2.q1(false, 0, 0, i, s12Var2.b1());
                } else if (!k12Var2.L(false, 0, 0, i, s12Var2.b1())) {
                    s12Var2.dismiss();
                }
                rx1 rx1Var2 = s12Var2.b2;
                if (rx1Var2 != null) {
                    rx1Var2.f(!z);
                    s12Var2.b2 = null;
                    break;
                }
                break;
            case 4:
                s12Var.p1();
                break;
            case 5:
                s12Var.a(true);
                e eVar = s12Var.Z1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            default:
                s12Var.q3 = null;
                k12 k12Var3 = s12Var.v2;
                if (k12Var3 != s12Var.d2 && (k12Var = s12Var.w2) != (i62Var = s12Var.k2) && k12Var3 != k12Var && k12Var3 != i62Var) {
                    s12Var.b.removeView(k12Var3);
                }
                s12Var.v2.setVisibility(8);
                s12Var.v2.u();
                s12Var.w2.I();
                s12Var.v2 = s12Var.w2;
                s12Var.w2 = null;
                int[] iArr = s12Var.Y3;
                iArr[0] = iArr[1];
                s12Var.r1(s12Var.W1, false);
                s12Var.H1();
                break;
        }
    }
}
