// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yqa extends cf9 {
    public final Context r;
    public final /* synthetic */ kra s;

    public yqa(kra kraVar, Context context) {
        this.s = kraVar;
        this.r = context;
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
        zqa[] zqaVarArr = this.s.w1;
        if ((zqaVarArr[3].c.size() == 0 && !zqaVarArr[3].g) || i >= zqaVarArr[3].c.size()) {
            return 1;
        }
        zqa zqaVar = zqaVarArr[3];
        return ((ArrayList) zqaVar.d.get(zqaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // cf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // cf9
    public final int P(int i, int i2) {
        zqa[] zqaVarArr = this.s.w1;
        if (zqaVarArr[3].c.size() == 0 && !zqaVarArr[3].g) {
            return 5;
        }
        if (i < zqaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // cf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        zqa[] zqaVarArr = this.s.w1;
        int i = 1;
        if (zqaVarArr[3].c.size() == 0 && !zqaVarArr[3].g) {
            return 1;
        }
        int size = zqaVarArr[3].c.size();
        if (!zqaVarArr[3].c.isEmpty()) {
            boolean[] zArr = zqaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // cf9
    public final View T(int i, View view) {
        kra kraVar = this.s;
        zqa[] zqaVarArr = kraVar.w1;
        if (view == null) {
            view = new bb5(28, kraVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < zqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((bb5) view).setText(kh6.e0(((pa7) ((ArrayList) zqaVarArr[3].d.get((String) zqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // cf9
    public final boolean V(int i, int i2, ig9 ig9Var) {
        zqa[] zqaVarArr = this.s.w1;
        if (zqaVarArr[3].c.size() != 0 || zqaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // cf9
    public final void W(int i, int i2, ig9 ig9Var) {
        kra kraVar = this.s;
        zqa[] zqaVarArr = kraVar.w1;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) zqaVarArr[3].d.get((String) zqaVarArr[3].c.get(i));
        int i4 = ig9Var.f;
        if (i4 == 3) {
            pa7 pa7Var = (pa7) arrayList.get(0);
            if (view instanceof bb5) {
                ((bb5) view).setText(kh6.e0(pa7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof gna) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            gna gnaVar = (gna) view;
            pa7 pa7Var2 = (pa7) arrayList.get(i2);
            gnaVar.E = i2 != arrayList.size() - 1 || (i == zqaVarArr[3].c.size() - 1 && zqaVarArr[3].g);
            gnaVar.e();
            gnaVar.c0 = pa7Var2;
            gnaVar.requestLayout();
            if (kraVar.F1) {
                gnaVar.f(kraVar.c1[(pa7.B0(pa7Var2.k) > kraVar.m1 ? 1 : (pa7.B0(pa7Var2.k) == kraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(pa7Var2.f1()) >= 0, !kraVar.e1);
            } else {
                gnaVar.f(false, !kraVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        bb5 bb5Var;
        kra kraVar = this.s;
        iwb iwbVar = kraVar.I1;
        Context context = this.r;
        if (i == 3) {
            bb5Var = new bb5(28, iwbVar, context);
        } else if (i == 4) {
            gna gnaVar = new gna(0, iwbVar, context);
            gnaVar.setDelegate(kraVar.Y1);
            bb5Var = gnaVar;
        } else {
            if (i == 5) {
                wi H = kra.H(3, kraVar.m1, iwbVar, context);
                H.setLayoutParams(new uf9(-1, -1));
                return new re9(H);
            }
            bo4 bo4Var = new bo4(context, iwbVar);
            bo4Var.setIsSingleCell(true);
            bo4Var.x = false;
            bo4Var.setViewType(5);
            bb5Var = bo4Var;
        }
        return j07.h(bb5Var, bb5Var, -1, -2);
    }
}
