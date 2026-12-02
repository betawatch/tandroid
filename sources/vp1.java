// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp1 implements gj8, lw7, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ vp1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // gj8
    public final void a(float[] fArr) {
        bw1 bw1Var = this.b;
        fArr[1] = bw1Var.A0.getBottom() - bw1Var.ab;
        fArr[0] = (bw1Var.A0.getTop() + bw1Var.R9) - ol.M(4.0f);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 2:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    bw1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 3:
                ss1 ss1Var = bw1Var.E0;
                if (ss1Var != null) {
                    ss1Var.callOnClick();
                    break;
                }
                break;
            case 4:
                bw1Var.finishFragment();
                break;
            default:
                bw1Var.presentFragment(new pdc(6, null));
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        bw1 bw1Var = this.b;
        e9d Q6 = bw1Var.Q6(e9dVar);
        fu5 I0 = ol.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (bw1Var.Gb != i || bw1Var.Hb != i2) {
            bw1Var.Gb = i;
            bw1Var.Hb = i2;
            bw1Var.m1.requestLayout();
        }
        bw1Var.w.j(Q6);
        gd gdVar = bw1Var.Z3;
        if (gdVar != null) {
            gdVar.setPadding(i, 0, i2, 0);
        }
        bw1Var.z5();
        bw1Var.D5();
        bw1Var.O7();
        boolean p = Q6.a.p(8);
        if (bw1Var.Fb != p) {
            bw1Var.Fb = p;
            bw1Var.m1.S();
        }
        is1 is1Var = bw1Var.F1;
        if (is1Var != null) {
            knc.b(is1Var, Q6);
        }
        return e9d.b;
    }
}
