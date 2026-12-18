// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq1 implements as4, ot8, i68, wd, bd2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;

    public /* synthetic */ zq1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        zw1 zw1Var = this.b;
        cod W6 = zw1Var.W6(codVar);
        u16 I0 = cm.I0(W6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (zw1Var.Sb != i || zw1Var.Tb != i2) {
            zw1Var.Sb = i;
            zw1Var.Tb = i2;
            zw1Var.p1.requestLayout();
        }
        zw1Var.w.j(W6);
        ld ldVar = zw1Var.c4;
        if (ldVar != null) {
            ldVar.setPadding(i, 0, i2, 0);
        }
        zw1Var.F5();
        zw1Var.J5();
        zw1Var.S7();
        boolean p = W6.a.p(8);
        if (zw1Var.Rb != p) {
            zw1Var.Rb = p;
            zw1Var.p1.K();
        }
        jt1 jt1Var = zw1Var.I1;
        if (jt1Var != null) {
            c2d.b(jt1Var, W6);
        }
        return cod.b;
    }

    @Override // bd2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 4:
                zw1Var.v8(document);
                break;
            default:
                zw1Var.w8(document);
                break;
        }
    }

    @Override // ot8
    public final void b(float[] fArr) {
        zw1 zw1Var = this.b;
        fArr[1] = zw1Var.D0.getBottom() - zw1Var.hb;
        fArr[0] = (zw1Var.D0.getTop() + zw1Var.V9) - cm.M(4.0f);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        zw1 zw1Var = this.b;
        switch (b) {
            case 3:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    zw1Var.getParentActivity().startActivity(intent);
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                zw1Var.presentFragment(new mqc(6, null));
                break;
        }
    }

    @Override // as4
    public final boolean run() {
        zw1 zw1Var = this.b;
        if (zw1Var.h != null || zw1Var.d8()) {
            return true;
        }
        long a = zw1Var.a();
        return a == 777000 || a == 489000;
    }
}
