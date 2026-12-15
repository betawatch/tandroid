// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb5 implements vd, anc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac5 b;

    public /* synthetic */ zb5(ac5 ac5Var, byte b) {
        this.a = b;
        this.b = ac5Var;
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        ac5 ac5Var = this.b;
        if (ac5Var.c.h(kicVar)) {
            return;
        }
        int i = kicVar.d;
        if (i == 2 || kicVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ac5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            ac5Var.presentFragment(new gw1(bundle));
            return;
        }
        if (i == 1) {
            ac5Var.r = !ac5Var.r;
            ac5Var.b.h3.O(true);
            ac5Var.a0(true);
        } else {
            if (i == 3) {
                d61 d61Var = ac5Var.c;
                ac5Var.s = true;
                d61Var.h = true;
                ac5Var.b.h3.O(true);
                ac5Var.a0(true);
                return;
            }
            if (i == 4) {
                d61 d61Var2 = ac5Var.c;
                ac5Var.s = false;
                d61Var2.h = false;
                ac5Var.b.h3.O(true);
                ac5Var.a0(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ac5 ac5Var = this.b;
        switch (b) {
            case 0:
                ac5Var.d0();
                break;
            default:
                ac5Var.finishFragment();
                break;
        }
    }
}
