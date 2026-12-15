// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb5 implements vd, xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb5 b;

    public /* synthetic */ wb5(yb5 yb5Var, byte b) {
        this.a = b;
        this.b = yb5Var;
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iic iicVar = (iic) obj;
        yb5 yb5Var = this.b;
        if (yb5Var.c.h(iicVar)) {
            return;
        }
        int i = iicVar.d;
        if (i == 2 || iicVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", yb5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            yb5Var.presentFragment(new gw1(bundle));
            return;
        }
        if (i == 1) {
            yb5Var.r = !yb5Var.r;
            yb5Var.b.h3.O(true);
            yb5Var.a0(true);
        } else {
            if (i == 3) {
                d61 d61Var = yb5Var.c;
                yb5Var.s = true;
                d61Var.h = true;
                yb5Var.b.h3.O(true);
                yb5Var.a0(true);
                return;
            }
            if (i == 4) {
                d61 d61Var2 = yb5Var.c;
                yb5Var.s = false;
                d61Var2.h = false;
                yb5Var.b.h3.O(true);
                yb5Var.a0(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        yb5 yb5Var = this.b;
        switch (b) {
            case 0:
                yb5Var.d0();
                break;
            default:
                yb5Var.finishFragment();
                break;
        }
    }
}
