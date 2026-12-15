// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xt1 implements qu1 {
    public final /* synthetic */ gw1 a;
    public final /* synthetic */ gw1 b;

    public xt1(gw1 gw1Var, gw1 gw1Var2) {
        this.b = gw1Var;
        this.a = gw1Var2;
    }

    @Override // qu1
    public final void l(boolean z, boolean z2) {
        z21 z21Var;
        int i;
        gw1 gw1Var = this.b;
        if (!z) {
            db7 db7Var = (db7) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4));
            if (db7Var == null) {
                db7Var = (db7) gw1Var.G6[0].get(gw1Var.Z4);
            }
            gw1Var.Ic(db7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(gw1Var.V4);
        ArrayList arrayList2 = new ArrayList(gw1Var.X4.values());
        e41 e41Var = null;
        if (z2) {
            i = ((e) gw1Var).currentAccount;
            SharedPreferences sharedPreferences = oj7.s1(i).Z3;
            if (gw1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + gw1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + gw1Var.l6, ((Integer) gw1Var.V4.get(0)).intValue()).commit();
            }
            gw1Var.hd(0, true);
        } else {
            gw1Var.getNotificationCenter().k(uv7.v0, Long.valueOf(gw1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        e41 e41Var2 = gw1Var.P3;
        if (e41Var2 != null) {
            e41Var2.b();
        }
        gw1Var.Q3 = true;
        int i2 = gw1Var.R3 + 1;
        gw1Var.R3 = i2;
        boolean z3 = gw1Var.x4;
        gw1 gw1Var2 = this.a;
        int a7 = z3 ? gw1Var2.a7() : gw1Var.a7();
        if (!gw1Var.x4) {
            gw1Var2 = gw1Var;
        }
        ArrayList arrayList3 = new ArrayList(gw1Var2.V4);
        mea meaVar = new mea(this, z2, arrayList, arrayList2, a7, i2);
        wt1 wt1Var = new wt1(this, z2, arrayList3, i2);
        ew1 ew1Var = gw1Var.Ga;
        if (gw1Var.getParentActivity() == null) {
            wt1Var.run();
        } else {
            if (z2) {
                b41 b41Var = new b41(gw1Var.getParentActivity(), ew1Var);
                b41Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                b41Var.b.setText(ki6.M0(2131746866, null));
                b41Var.c.setText(ki6.M0(2131746865, null));
                z21Var = b41Var;
            } else {
                l31 l31Var = new l31(gw1Var.getParentActivity(), ew1Var);
                l31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                l31Var.b.setText(ki6.G(a7, "MessagesUnpinned", new Object[0]));
                z21Var = l31Var;
            }
            c41 c41Var = new c41(ew1Var, gw1Var.getParentActivity(), true);
            c41Var.b = meaVar;
            c41Var.c = wt1Var;
            z21Var.setButton(c41Var);
            e41Var = e41.g(gw1Var, z21Var, 5000);
        }
        gw1Var.P3 = e41Var;
    }

    @Override // qu1
    public final void o(String str) {
        this.b.pa(str, false);
    }

    @Override // qu1
    public final void r(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}
