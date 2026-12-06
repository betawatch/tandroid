// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class x95 implements td, kkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y95 b;

    public /* synthetic */ x95(y95 y95Var, byte b) {
        this.a = b;
        this.b = y95Var;
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yfc yfcVar = (yfc) obj;
        y95 y95Var = this.b;
        if (y95Var.c.h(yfcVar)) {
            return;
        }
        int i = yfcVar.d;
        if (i == 2 || yfcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", y95Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            y95Var.presentFragment(new gw1(bundle));
            return;
        }
        if (i == 1) {
            y95Var.r = !y95Var.r;
            y95Var.b.h3.O(true);
            y95Var.Z(true);
        } else {
            if (i == 3) {
                y51 y51Var = y95Var.c;
                y95Var.s = true;
                y51Var.h = true;
                y95Var.b.h3.O(true);
                y95Var.Z(true);
                return;
            }
            if (i == 4) {
                y51 y51Var2 = y95Var.c;
                y95Var.s = false;
                y51Var2.h = false;
                y95Var.b.h3.O(true);
                y95Var.Z(true);
            }
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        y95 y95Var = this.b;
        switch (b) {
            case 0:
                y95Var.c0();
                break;
            default:
                y95Var.finishFragment();
                break;
        }
    }
}
