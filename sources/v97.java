// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v97 extends gf9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ bn0 d;
    public final /* synthetic */ w10 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ o48 h;

    public v97(o48 o48Var, Context context, bn0 bn0Var, w10 w10Var, boolean z) {
        this.h = o48Var;
        this.c = context;
        this.d = bn0Var;
        this.e = w10Var;
        this.f = z;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.h.u0.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((pa7) this.h.u0.get((r1.size() - 1) - i)).U;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        ha7 d;
        o48 o48Var = this.h;
        ArrayList arrayList = o48Var.u0;
        pa7 pa7Var = (pa7) arrayList.get((arrayList.size() - 1) - i);
        View view = ig9Var.a;
        if (!(view instanceof vd2)) {
            if (view instanceof pm1) {
                ((pm1) view).setMessageObject(pa7Var);
                return;
            }
            return;
        }
        vd2 vd2Var = (vd2) view;
        ka7 ka7Var = o48Var.v0;
        if (ka7Var == null || (d = ka7Var.d(pa7Var)) == null) {
            z = false;
        } else {
            z = d.c != 0;
        }
        ka7 ka7Var2 = o48Var.v0;
        vd2Var.w3(pa7Var, ka7Var2, ka7Var2 != null, z, false, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        x97 x97Var = this.h.F0;
        Context context = this.c;
        if (i == 1) {
            return new re9(new t97(this, context, x97Var));
        }
        u97 u97Var = new u97(this, context, njc.t0, x97Var);
        u97Var.h6 = true;
        return new re9(u97Var);
    }
}
