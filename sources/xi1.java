// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xi1 extends dg9 {
    public final /* synthetic */ Activity c;
    public final /* synthetic */ ayb d;
    public final /* synthetic */ int e;
    public final /* synthetic */ zi1 f;

    public xi1(zi1 zi1Var, Activity activity, ayb aybVar, int i) {
        this.f = zi1Var;
        this.c = activity;
        this.d = aybVar;
        this.e = i;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        cj7 cj7Var = mj7.s1(this.e).H3;
        if (cj7Var == null) {
            return 0;
        }
        return cj7Var.c.size();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        yi1 yi1Var = (yi1) fh9Var.a;
        gzb.h(eyb.X5, this.d, yi1Var);
        boolean z = i == this.f.e;
        yi1Var.s = z;
        yi1Var.w.f(z, true);
        yi1Var.invalidate();
        cj7 cj7Var = mj7.s1(this.e).H3;
        if (cj7Var != null) {
            ArrayList arrayList = cj7Var.c;
            if (i < 0 || i >= arrayList.size()) {
                return;
            }
            yi1Var.a((bj7) arrayList.get(i));
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        return new of9(new yi1(this.f, this.c));
    }
}
