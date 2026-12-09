// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z82 extends cf9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ c92 x;

    public z82(c92 c92Var, Context context) {
        this.x = c92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = njc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(i99.f(i).e());
    }

    @Override // pe9
    public final String F(int i) {
        return null;
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // cf9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // cf9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // cf9
    public final View T(int i, View view) {
        return null;
    }

    @Override // cf9
    public final boolean V(int i, int i2, ig9 ig9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // cf9
    public final void W(int i, int i2, ig9 ig9Var) {
        if (ig9Var.f == 0) {
            d99 d99Var = (d99) ig9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof h99) {
                h99 h99Var = (h99) O;
                d99Var.a(h99Var, null, z);
                d99Var.d.a(this.x.N.contains(Integer.valueOf(h99Var.a)), false);
            }
        }
    }

    @Override // cf9, mf9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(i99.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View d99Var;
        Context context = this.w;
        if (i == 0) {
            d99Var = new d99(this.x.c, context, false);
        } else if (i != 1) {
            d99Var = new View(context);
            d99Var.setTag(-33024);
        } else {
            d99Var = new View(context);
            d99Var.setLayoutParams(new uf9(-1, bm.M(56.0f)));
            d99Var.setTag(-33024);
        }
        return new re9(d99Var);
    }
}
