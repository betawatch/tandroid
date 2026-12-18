// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve0 implements wvc, wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe0 b;

    public /* synthetic */ ve0(xe0 xe0Var, byte b) {
        this.a = b;
        this.b = xe0Var;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        final View view = (View) obj2;
        final xe0 xe0Var = this.b;
        if (xe0Var.c.h(zqcVar)) {
            return;
        }
        int i = zqcVar.d;
        if (i == 2 || zqcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xe0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            xe0Var.presentFragment(new zw1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            xe0Var.r = !xe0Var.r;
            xe0Var.b.k3.O(true);
            xe0Var.g0(true);
            return;
        }
        if (i == 6) {
            u61 u61Var = xe0Var.c;
            xe0Var.s = true;
            u61Var.h = true;
            xe0Var.b.k3.O(true);
            xe0Var.g0(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            u61 u61Var2 = xe0Var.c;
            xe0Var.s = false;
            u61Var2.h = false;
            xe0Var.b.k3.O(true);
            xe0Var.g0(true);
            return;
        }
        if (i == 3) {
            xe0Var.x = (byte) 0;
            xe0Var.b.k3.O(true);
            xe0Var.g0(true);
            return;
        }
        if (i == 4) {
            xe0Var.x = (byte) 1;
            xe0Var.b.k3.O(true);
            xe0Var.g0(true);
            return;
        }
        if (i == 5) {
            xe0Var.x = (byte) 2;
            xe0Var.b.k3.O(true);
            xe0Var.g0(true);
        } else {
            if (i == 8) {
                ek.x(xe0Var.getParentActivity(), on6.M0(2131752798, null), on6.M0(2131752800, null), xe0Var.I, new ck() { // from class: we0
                    @Override // ck
                    public final void B(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        xe0 xe0Var2 = xe0Var;
                        switch (b3) {
                            case 0:
                                xe0Var2.I = i2;
                                ((b3c) view2).w(on6.Q(i2), true);
                                xe0Var2.g0(true);
                                break;
                            default:
                                xe0Var2.J = i2;
                                ((b3c) view2).w(on6.Q(i2), true);
                                xe0Var2.g0(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                ek.x(xe0Var.getParentActivity(), on6.M0(2131752801, null), on6.M0(2131752800, null), xe0Var.J, new ck() { // from class: we0
                    @Override // ck
                    public final void B(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        xe0 xe0Var2 = xe0Var;
                        switch (b3) {
                            case 0:
                                xe0Var2.I = i2;
                                ((b3c) view2).w(on6.Q(i2), true);
                                xe0Var2.g0(true);
                                break;
                            default:
                                xe0Var2.J = i2;
                                ((b3c) view2).w(on6.Q(i2), true);
                                xe0Var2.g0(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !xe0Var.w;
                xe0Var.w = z;
                ((f3c) view).setChecked(z);
                xe0Var.g0(true);
            }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        xe0 xe0Var = this.b;
        switch (b) {
            case 1:
                xe0Var.j0();
                break;
            default:
                xe0Var.finishFragment();
                break;
        }
    }
}
