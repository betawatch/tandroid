// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x82 extends te9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ a92 x;

    public x82(a92 a92Var, Context context) {
        this.x = a92Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = djc.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(z89.f(i).e());
    }

    @Override // ge9
    public final String F(int i) {
        return null;
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // te9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // te9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // te9
    public final View T(int i, View view) {
        return null;
    }

    @Override // te9
    public final boolean V(int i, int i2, zf9 zf9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // te9
    public final void W(int i, int i2, zf9 zf9Var) {
        if (zf9Var.f == 0) {
            u89 u89Var = (u89) zf9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof y89) {
                y89 y89Var = (y89) O;
                u89Var.a(y89Var, null, z);
                u89Var.d.a(this.x.N.contains(Integer.valueOf(y89Var.a)), false);
            }
        }
    }

    @Override // te9, df9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(z89.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View u89Var;
        Context context = this.w;
        if (i == 0) {
            u89Var = new u89(this.x.c, context, false);
        } else if (i != 1) {
            u89Var = new View(context);
            u89Var.setTag(-33024);
        } else {
            u89Var = new View(context);
            u89Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
            u89Var.setTag(-33024);
        }
        return new ie9(u89Var);
    }
}
