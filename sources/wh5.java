// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh5 implements we, iyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh5 b;

    public /* synthetic */ wh5(xh5 xh5Var, byte b) {
        this.a = b;
        this.b = xh5Var;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        htc htcVar = (htc) obj;
        xh5 xh5Var = this.b;
        if (xh5Var.c.h(htcVar)) {
            return;
        }
        int i = htcVar.d;
        if (i == 2 || htcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xh5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            xh5Var.presentFragment(new yx1(bundle));
            return;
        }
        if (i == 1) {
            xh5Var.r = !xh5Var.r;
            xh5Var.b.j3.O(true);
            xh5Var.g0(true);
        } else {
            if (i == 3) {
                u71 u71Var = xh5Var.c;
                xh5Var.s = true;
                u71Var.h = true;
                xh5Var.b.j3.O(true);
                xh5Var.g0(true);
                return;
            }
            if (i == 4) {
                u71 u71Var2 = xh5Var.c;
                xh5Var.s = false;
                u71Var2.h = false;
                xh5Var.b.j3.O(true);
                xh5Var.g0(true);
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        xh5 xh5Var = this.b;
        switch (b) {
            case 0:
                xh5Var.j0();
                break;
            default:
                xh5Var.finishFragment();
                break;
        }
    }
}
