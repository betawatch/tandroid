// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v82 extends xd9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ y82 x;

    public v82(y82 y82Var, Context context) {
        this.x = y82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = uic.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(d89.f(i).e());
    }

    @Override // kd9
    public final String F(int i) {
        return null;
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xd9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // xd9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // xd9
    public final View T(int i, View view) {
        return null;
    }

    @Override // xd9
    public final boolean V(int i, int i2, ef9 ef9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // xd9
    public final void W(int i, int i2, ef9 ef9Var) {
        if (ef9Var.f == 0) {
            y79 y79Var = (y79) ef9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof c89) {
                c89 c89Var = (c89) O;
                y79Var.a(c89Var, null, z);
                y79Var.d.a(this.x.N.contains(Integer.valueOf(c89Var.a)), false);
            }
        }
    }

    @Override // xd9, ie9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(d89.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View y79Var;
        Context context = this.w;
        if (i == 0) {
            y79Var = new y79(this.x.c, context, false);
        } else if (i != 1) {
            y79Var = new View(context);
            y79Var.setTag(-33024);
        } else {
            y79Var = new View(context);
            y79Var.setLayoutParams(new qe9(-1, ul.M(56.0f)));
            y79Var.setTag(-33024);
        }
        return new md9(y79Var);
    }
}
