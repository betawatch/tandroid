// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xi1 extends fg9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ cyb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ zi1 f;

    public xi1(zi1 zi1Var, Activity activity, cyb cybVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = cybVar;
        this.e = i;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // lg9
    public final int b() {
        ej7 ej7Var = oj7.s1(this.e).H3;
        if (ej7Var == null) {
            return 0;
        }
        return ej7Var.c.size();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        yi1 yi1Var = (yi1) hh9Var.a;
        izb.h(gyb.X5, this.d, yi1Var);
        boolean z = i == this.f.e;
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        ej7 ej7Var = oj7.s1(this.e).H3;
        if (ej7Var != null) {
            ArrayList arrayList = ej7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            yi1Var.a((dj7) arrayList.get(i));
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new qf9(new yi1(this.f, this.c));
    }
}
