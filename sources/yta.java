// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yta extends wh9 {
    public final Context r;
    public final /* synthetic */ kua s;

    public yta(kua kuaVar, Context context) {
        this.s = kuaVar;
        this.r = context;
    }

    @Override // jh9
    public final String F(int i) {
        return null;
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wh9
    public final int M(int i) {
        zta[] ztaVarArr = this.s.f1;
        if ((ztaVarArr[3].c.size() == 0 && !ztaVarArr[3].g) || i >= ztaVarArr[3].c.size()) {
            return 1;
        }
        zta ztaVar = ztaVarArr[3];
        return ((ArrayList) ztaVar.d.get(ztaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // wh9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // wh9
    public final int P(int i, int i2) {
        zta[] ztaVarArr = this.s.f1;
        if (ztaVarArr[3].c.size() == 0 && !ztaVarArr[3].g) {
            return 5;
        }
        if (i < ztaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // wh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        zta[] ztaVarArr = this.s.f1;
        int i = 1;
        if (ztaVarArr[3].c.size() == 0 && !ztaVarArr[3].g) {
            return 1;
        }
        int size = ztaVarArr[3].c.size();
        if (!ztaVarArr[3].c.isEmpty()) {
            boolean[] zArr = ztaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // wh9
    public final View T(int i, View view) {
        kua kuaVar = this.s;
        zta[] ztaVarArr = kuaVar.f1;
        if (view == null) {
            view = new ec5(28, kuaVar.r1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < ztaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((ec5) view).setText(wi6.e0(((fc7) ((ArrayList) ztaVarArr[3].d.get((String) ztaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // wh9
    public final boolean V(int i, int i2, cj9 cj9Var) {
        zta[] ztaVarArr = this.s.f1;
        if (ztaVarArr[3].c.size() != 0 || ztaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // wh9
    public final void W(int i, int i2, cj9 cj9Var) {
        kua kuaVar = this.s;
        zta[] ztaVarArr = kuaVar.f1;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) ztaVarArr[3].d.get((String) ztaVarArr[3].c.get(i));
        int i4 = cj9Var.f;
        if (i4 == 3) {
            fc7 fc7Var = (fc7) arrayList.get(0);
            if (view instanceof ec5) {
                ((ec5) view).setText(wi6.e0(fc7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof mqa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            mqa mqaVar = (mqa) view;
            fc7 fc7Var2 = (fc7) arrayList.get(i2);
            mqaVar.E = i2 != arrayList.size() - 1 || (i == ztaVarArr[3].c.size() - 1 && ztaVarArr[3].g);
            mqaVar.e();
            mqaVar.c0 = fc7Var2;
            mqaVar.requestLayout();
            if (kuaVar.o1) {
                mqaVar.f(kuaVar.P0[(fc7.E0(fc7Var2.k) > kuaVar.Z0 ? 1 : (fc7.E0(fc7Var2.k) == kuaVar.Z0 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var2.i1()) >= 0, !kuaVar.R0);
            } else {
                mqaVar.f(false, !kuaVar.R0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        ec5 ec5Var;
        kua kuaVar = this.s;
        k0c k0cVar = kuaVar.r1;
        Context context = this.r;
        if (i == 3) {
            ec5Var = new ec5(28, k0cVar, context);
        } else if (i == 4) {
            mqa mqaVar = new mqa(0, k0cVar, context);
            mqaVar.setDelegate(kuaVar.G1);
            ec5Var = mqaVar;
        } else {
            if (i == 5) {
                wi G = kua.G(3, kuaVar.Z0, k0cVar, context);
                G.setLayoutParams(new oi9(-1, -1));
                return new lh9(G);
            }
            po4 po4Var = new po4(context, k0cVar);
            po4Var.setIsSingleCell(true);
            po4Var.x = false;
            po4Var.setViewType(5);
            ec5Var = po4Var;
        }
        return j47.h(ec5Var, ec5Var, -1, -2);
    }
}
