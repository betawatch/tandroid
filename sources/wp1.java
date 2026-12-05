// default package

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements ok8, ux7, nd, mb2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;

    public /* synthetic */ wp1(bw1 bw1Var, byte b) {
        this.a = b;
        this.b = bw1Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        bw1 bw1Var = this.b;
        tad Q6 = bw1Var.Q6(tadVar);
        nu5 I0 = pl.I0(Q6, false);
        int i = I0.a;
        int i2 = I0.c;
        if (bw1Var.Lb != i || bw1Var.Mb != i2) {
            bw1Var.Lb = i;
            bw1Var.Mb = i2;
            bw1Var.m1.requestLayout();
        }
        bw1Var.w.j(Q6);
        hd hdVar = bw1Var.Z3;
        if (hdVar != null) {
            hdVar.setPadding(i, 0, i2, 0);
        }
        bw1Var.z5();
        bw1Var.D5();
        bw1Var.O7();
        boolean p = Q6.a.p(8);
        if (bw1Var.Kb != p) {
            bw1Var.Kb = p;
            bw1Var.m1.S();
        }
        is1 is1Var = bw1Var.F1;
        if (is1Var != null) {
            zoc.b(is1Var, Q6);
        }
        return tad.b;
    }

    @Override // mb2
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        bw1 bw1Var = this.b;
        switch (b) {
            case 3:
                bw1Var.r8(document);
                break;
            default:
                bw1Var.s8(document);
                break;
        }
    }

    @Override // ok8
    public final void b(float[] fArr) {
        bw1 bw1Var = this.b;
        fArr[1] = bw1Var.A0.getBottom() - bw1Var.ab;
        fArr[0] = (bw1Var.A0.getTop() + bw1Var.R9) - pl.M(4.0f);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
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
                    ef4.g(e, true);
                    return;
                }
            default:
                bw1Var.presentFragment(new efc(6, null));
                break;
        }
    }
}
