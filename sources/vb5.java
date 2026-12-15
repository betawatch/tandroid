// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb5 implements vd, vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb5 b;

    public /* synthetic */ vb5(xb5 xb5Var, byte b) {
        this.a = b;
        this.b = xb5Var;
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gic gicVar = (gic) obj;
        xb5 xb5Var = this.b;
        if (xb5Var.c.h(gicVar)) {
            return;
        }
        int i = gicVar.d;
        if (i == 2 || gicVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xb5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            xb5Var.presentFragment(new gw1(bundle));
            return;
        }
        if (i == 1) {
            xb5Var.r = !xb5Var.r;
            xb5Var.b.h3.O(true);
            xb5Var.a0(true);
        } else {
            if (i == 3) {
                d61 d61Var = xb5Var.c;
                xb5Var.s = true;
                d61Var.h = true;
                xb5Var.b.h3.O(true);
                xb5Var.a0(true);
                return;
            }
            if (i == 4) {
                d61 d61Var2 = xb5Var.c;
                xb5Var.s = false;
                d61Var2.h = false;
                xb5Var.b.h3.O(true);
                xb5Var.a0(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        xb5 xb5Var = this.b;
        switch (b) {
            case 0:
                xb5Var.d0();
                break;
            default:
                xb5Var.finishFragment();
                break;
        }
    }
}
