// default package

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vw1 extends bxa {
    public final /* synthetic */ vh7 T2;
    public final /* synthetic */ bx1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw1(bx1 bx1Var, Activity activity, rx1 rx1Var, ArrayList arrayList, boolean z, boolean z2, krd krdVar, boolean z3, vh7 vh7Var) {
        super(activity, rx1Var, arrayList, null, null, z, null, null, false, false, z2, null, krdVar);
        this.U2 = bx1Var;
        this.T2 = vh7Var;
        this.U1 = z3;
    }

    @Override // bxa, d01
    public final void C() {
        int i;
        rx1 rx1Var = this.U2.a;
        Activity parentActivity = rx1Var.getParentActivity();
        i = ((e) rx1Var).classGuid;
        an.a3(parentActivity, i);
        super.C();
        if (rx1Var.e0.getVisibility() == 0) {
            rx1Var.fragmentView.requestLayout();
        }
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        rx1 rx1Var = this.U2.a;
        int i3 = rx1.Yd;
        rx1Var.o6();
        if (rx1Var.R3 == null || !z) {
            return;
        }
        if (fv6Var.m() != 1) {
            rx1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(fv6Var.m()), null, null);
            return;
        }
        if (((TLRPC.Dialog) fv6Var.n(0)).id == rx1Var.getUserConfig().e()) {
            i2 = i;
            if (x51.b0(rx1Var).h0(i2, ((TLRPC.Dialog) fv6Var.n(0)).id)) {
                return;
            }
        } else {
            i2 = i;
        }
        rx1Var.R3.k(((TLRPC.Dialog) fv6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
    }

    @Override // bxa
    public final void I0(View view) {
        rx1 rx1Var = this.U2.a;
        fvb b = view instanceof exa ? hvb.b((exa) view) : null;
        ArrayList arrayList = new ArrayList();
        vh7 vh7Var = this.T2;
        qh7 qh7Var = vh7Var.g1() != 0 ? (qh7) rx1Var.U6.f(vh7Var.g1()) : null;
        if (qh7Var != null) {
            arrayList.addAll(qh7Var.d);
        } else {
            arrayList.add(vh7Var);
        }
        lvb D = lvb.D(rx1Var.getParentActivity(), this.a);
        D.V = new qw1(this, D, view, (byte) 0);
        D.U(b, urb.x(arrayList));
    }
}
