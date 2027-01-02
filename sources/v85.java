// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v85 implements te, vjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w85 b;

    public /* synthetic */ v85(w85 w85Var, byte b) {
        this.a = b;
        this.b = w85Var;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zef zefVar = (zef) obj;
        w85 w85Var = this.b;
        if (w85Var.c.h(zefVar)) {
            return;
        }
        int i = zefVar.d;
        if (i == 2 || zefVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", w85Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            w85Var.presentFragment(new ku1(bundle));
            return;
        }
        if (i == 1) {
            w85Var.r = !w85Var.r;
            w85Var.b.j3.O(true);
            w85Var.e0(true);
        } else {
            if (i == 3) {
                t51 t51Var = w85Var.c;
                w85Var.s = true;
                t51Var.h = true;
                w85Var.b.j3.O(true);
                w85Var.e0(true);
                return;
            }
            if (i == 4) {
                t51 t51Var2 = w85Var.c;
                w85Var.s = false;
                t51Var2.h = false;
                w85Var.b.j3.O(true);
                w85Var.e0(true);
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        w85 w85Var = this.b;
        switch (b) {
            case 0:
                w85Var.i0();
                break;
            default:
                w85Var.finishFragment();
                break;
        }
    }
}
