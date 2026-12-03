// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd0 implements oic, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be0 b;

    public /* synthetic */ zd0(be0 be0Var, byte b) {
        this.a = b;
        this.b = be0Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        final View view = (View) obj2;
        final be0 be0Var = this.b;
        if (be0Var.c.h(cecVar)) {
            return;
        }
        int i = cecVar.d;
        if (i == 2 || cecVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", be0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            be0Var.presentFragment(new cw1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            be0Var.r = !be0Var.r;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 6) {
            t51 t51Var = be0Var.c;
            be0Var.s = true;
            t51Var.h = true;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            t51 t51Var2 = be0Var.c;
            be0Var.s = false;
            t51Var2.h = false;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 3) {
            be0Var.x = (byte) 0;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 4) {
            be0Var.x = (byte) 1;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 5) {
            be0Var.x = (byte) 2;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
        } else {
            if (i == 8) {
                rj.x(be0Var.getParentActivity(), qf6.M0(2131752796, null), qf6.M0(2131752798, null), be0Var.F, new pj() { // from class: ae0
                    @Override // pj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        be0 be0Var2 = be0Var;
                        switch (b3) {
                            case 0:
                                be0Var2.F = i2;
                                ((qqb) view2).w(qf6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                            default:
                                be0Var2.G = i2;
                                ((qqb) view2).w(qf6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                rj.x(be0Var.getParentActivity(), qf6.M0(2131752799, null), qf6.M0(2131752798, null), be0Var.G, new pj() { // from class: ae0
                    @Override // pj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        be0 be0Var2 = be0Var;
                        switch (b3) {
                            case 0:
                                be0Var2.F = i2;
                                ((qqb) view2).w(qf6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                            default:
                                be0Var2.G = i2;
                                ((qqb) view2).w(qf6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !be0Var.w;
                be0Var.w = z;
                ((uqb) view).setChecked(z);
                be0Var.Z(true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        be0 be0Var = this.b;
        switch (b) {
            case 1:
                be0Var.c0();
                break;
            default:
                be0Var.finishFragment();
                break;
        }
    }
}
