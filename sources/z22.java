// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z22 extends mb9 {
    public final int r = zhf.w0;
    public final Context s;
    public final /* synthetic */ f32 w;

    public z22(f32 f32Var, Context context) {
        this.w = f32Var;
        this.s = context;
    }

    @Override // mb9
    public final int M(int i) {
        if (i == 0 || i == R() - 1) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = this.r;
        HashMap hashMap = uv2.r(i3).f0;
        ArrayList arrayList = uv2.r(i3).g0;
        if (i2 < arrayList.size()) {
            return ((ArrayList) hashMap.get(arrayList.get(i2))).size();
        }
        return 0;
    }

    @Override // mb9
    public final Object O(int i, int i2) {
        if (i == 0) {
            return null;
        }
        int i3 = i - 1;
        int i4 = this.r;
        HashMap hashMap = uv2.r(i4).f0;
        ArrayList arrayList = uv2.r(i4).g0;
        if (i3 < arrayList.size()) {
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i3));
            if (i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    @Override // mb9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        return i == R() - 1 ? 2 : 0;
    }

    @Override // mb9
    public final int R() {
        return uv2.r(this.r).g0.size() + 2;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        if (i == 0 || i == R() - 1) {
            return false;
        }
        int i3 = this.r;
        return i2 < ((ArrayList) uv2.r(i3).f0.get(uv2.r(i3).g0.get(i + (-1)))).size();
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        s8d s8dVar;
        if (rc9Var.f == 0) {
            e32 e32Var = (e32) rc9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == R() - 2 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof rv2) {
                rv2 rv2Var = (rv2) O;
                s8dVar = rv2Var.m;
                if (s8dVar == null) {
                    e32Var.setCurrentId(rv2Var.a);
                    e32Var.a(null, uv2.m(0, rv2Var.i, rv2Var.j), new x22(rv2Var, (byte) 0), z);
                    s8dVar = null;
                }
            } else {
                s8dVar = (s8d) O;
            }
            if (s8dVar != null) {
                e32Var.a(s8dVar, null, new y22(s8dVar, (byte) 0), z);
            }
            boolean containsKey = this.w.Q.containsKey(v22.a(O));
            xg2 xg2Var = e32Var.d;
            if (xg2Var.getVisibility() != 0) {
                xg2Var.setVisibility(0);
            }
            xg2Var.a(containsKey, false);
        }
    }

    @Override // mb9, vb9
    public final void f() {
        X(false);
        this.w.f0();
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View e32Var;
        Context context = this.s;
        if (i == 0) {
            e32Var = new e32(context, this.w.c);
        } else if (i != 1) {
            e32Var = new View(context);
            e32Var.setTag(-33024);
        } else {
            e32Var = new View(context);
            e32Var.setLayoutParams(new dc9(-1, pm.M(56.0f)));
            e32Var.setTag(-33024);
        }
        return new bb9(e32Var);
    }
}
