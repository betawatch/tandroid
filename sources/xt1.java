// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xt1 implements ru1 {
    public final /* synthetic */ hw1 a;
    public final /* synthetic */ hw1 b;

    public xt1(hw1 hw1Var, hw1 hw1Var2) {
        this.b = hw1Var;
        this.a = hw1Var2;
    }

    @Override // ru1
    public final void b(boolean z, boolean z2) {
        z21 z21Var;
        int i;
        hw1 hw1Var = this.b;
        if (!z) {
            ca7 ca7Var = (ca7) hw1Var.X4.get(Integer.valueOf(hw1Var.Z4));
            if (ca7Var == null) {
                ca7Var = (ca7) hw1Var.G6[0].get(hw1Var.Z4);
            }
            hw1Var.Lc(ca7Var);
            return;
        }
        ArrayList arrayList = new ArrayList(hw1Var.V4);
        ArrayList arrayList2 = new ArrayList(hw1Var.X4.values());
        e41 e41Var = null;
        if (z2) {
            i = ((e) hw1Var).currentAccount;
            SharedPreferences sharedPreferences = li7.s1(i).Z3;
            if (hw1Var.V4.isEmpty()) {
                sharedPreferences.edit().remove("pin_" + hw1Var.l6).commit();
            } else {
                sharedPreferences.edit().putInt("pin_" + hw1Var.l6, ((Integer) hw1Var.V4.get(0)).intValue()).commit();
            }
            hw1Var.jd(0, true);
        } else {
            hw1Var.getNotificationCenter().k(ru7.v0, Long.valueOf(hw1Var.l6), arrayList, Boolean.FALSE, null, null, 0, 0, Boolean.TRUE);
        }
        e41 e41Var2 = hw1Var.P3;
        if (e41Var2 != null) {
            e41Var2.b();
        }
        hw1Var.Q3 = true;
        int i2 = hw1Var.R3 + 1;
        hw1Var.R3 = i2;
        boolean z3 = hw1Var.x4;
        hw1 hw1Var2 = this.a;
        int c7 = z3 ? hw1Var2.c7() : hw1Var.c7();
        if (!hw1Var.x4) {
            hw1Var2 = hw1Var;
        }
        ArrayList arrayList3 = new ArrayList(hw1Var2.V4);
        cda cdaVar = new cda(this, z2, arrayList, arrayList2, c7, i2);
        wt1 wt1Var = new wt1(this, z2, arrayList3, i2);
        fw1 fw1Var = hw1Var.Ha;
        if (hw1Var.getParentActivity() == null) {
            wt1Var.run();
        } else {
            if (z2) {
                b41 b41Var = new b41(hw1Var.getParentActivity(), fw1Var);
                b41Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                b41Var.b.setText(jh6.M0(2131746882, null));
                b41Var.c.setText(jh6.M0(2131746881, null));
                z21Var = b41Var;
            } else {
                l31 l31Var = new l31(hw1Var.getParentActivity(), fw1Var);
                l31Var.g(R.raw.ic_unpin, 28, 28, "Pin", "Line");
                l31Var.b.setText(jh6.G(c7, "MessagesUnpinned", new Object[0]));
                z21Var = l31Var;
            }
            c41 c41Var = new c41(fw1Var, hw1Var.getParentActivity(), true);
            c41Var.b = cdaVar;
            c41Var.c = wt1Var;
            z21Var.setButton(c41Var);
            e41Var = e41.g(hw1Var, z21Var, 5000);
        }
        hw1Var.P3 = e41Var;
    }

    @Override // ru1
    public final void j(String str) {
        this.b.ta(str, false);
    }

    @Override // ru1
    public final void k(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}
