// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr1 implements gt4, av8, x78, we, ce2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx1 b;

    public /* synthetic */ xr1(yx1 yx1Var, byte b) {
        this.a = b;
        this.b = yx1Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        yx1 yx1Var = this.b;
        rqd X6 = yx1Var.X6(rqdVar);
        b36 J0 = cn.J0(X6, false);
        int i = J0.a;
        int i2 = J0.c;
        if (yx1Var.Ub != i || yx1Var.Vb != i2) {
            yx1Var.Ub = i;
            yx1Var.Vb = i2;
            yx1Var.q1.requestLayout();
        }
        yx1Var.w.j(X6);
        me meVar = yx1Var.d4;
        if (meVar != null) {
            meVar.setPadding(i, 0, i2, 0);
        }
        yx1Var.F5();
        yx1Var.J5();
        yx1Var.U7();
        boolean p = X6.a.p(8);
        if (yx1Var.Tb != p) {
            yx1Var.Tb = p;
            yx1Var.q1.K();
        }
        gu1 gu1Var = yx1Var.J1;
        if (gu1Var != null) {
            m4d.b(gu1Var, X6);
        }
        return rqd.b;
    }

    @Override // ce2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 4:
                yx1Var.y8(document);
                break;
            default:
                yx1Var.z8(document);
                break;
        }
    }

    @Override // av8
    public final void b(float[] fArr) {
        yx1 yx1Var = this.b;
        fArr[1] = yx1Var.E0.getBottom() - yx1Var.jb;
        fArr[0] = (yx1Var.E0.getTop() + yx1Var.X9) - cn.M(4.0f);
    }

    @Override // gt4
    public final boolean run() {
        yx1 yx1Var = this.b;
        if (yx1Var.h != null || yx1Var.e8()) {
            return true;
        }
        long a = yx1Var.a();
        return a == 777000 || a == 489000;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        yx1 yx1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    yx1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                yx1Var.presentFragment(new usc(6, null));
                break;
        }
    }
}
