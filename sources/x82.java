// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x82 extends yf9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ a92 x;

    public x82(a92 a92Var, Context context) {
        this.x = a92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = dlc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(da9.f(i).e());
    }

    @Override // lf9
    public final String F(int i) {
        return null;
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // yf9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // yf9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // yf9
    public final View T(int i, View view) {
        return null;
    }

    @Override // yf9
    public final boolean V(int i, int i2, eh9 eh9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // yf9
    public final void W(int i, int i2, eh9 eh9Var) {
        if (eh9Var.f == 0) {
            y99 y99Var = (y99) eh9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ca9) {
                ca9 ca9Var = (ca9) O;
                y99Var.a(ca9Var, null, z);
                y99Var.d.a(this.x.N.contains(Integer.valueOf(ca9Var.a)), false);
            }
        }
    }

    @Override // yf9, ig9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(da9.f(this.s).e());
        X(false);
        this.x.e0();
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View y99Var;
        Context context = this.w;
        if (i == 0) {
            y99Var = new y99(this.x.c, context, false);
        } else if (i != 1) {
            y99Var = new View(context);
            y99Var.setTag(-33024);
        } else {
            y99Var = new View(context);
            y99Var.setLayoutParams(new qg9(-1, bm.M(56.0f)));
            y99Var.setTag(-33024);
        }
        return new nf9(y99Var);
    }
}
