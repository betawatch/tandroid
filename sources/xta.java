// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xta extends jh9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ kua f;

    /* JADX WARN: Multi-variable type inference failed */
    public xta(kua kuaVar, Context context, int i) {
        this.f = kuaVar;
        this.c = context;
        this.d = i;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override // jh9
    public final String F(int i) {
        ArrayList arrayList = this.f.f1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((kta) arrayList.get(i2)).b) {
                return ((kta) arrayList.get(i2)).a;
            }
        }
        return ((kta) o40.h(1, arrayList)).a;
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int measuredHeight = bi9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // jh9
    public final void J(bi9 bi9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < bi9Var.getChildCount() && (i = kua.R(bi9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, bi9Var, true);
            }
        }
    }

    @Override // jh9
    public final void K() {
        this.e = true;
        gta Q = this.f.Q(this.d);
        if (Q != null) {
            kua.s1(Q, null, false);
        }
    }

    @Override // gi9
    public final int b() {
        zta[] ztaVarArr = this.f.f1;
        byte b = this.d;
        zta ztaVar = ztaVarArr[b];
        if (ztaVar.o) {
            return ztaVar.c();
        }
        if (ztaVar.a.size() == 0 && !ztaVarArr[b].g) {
            return 1;
        }
        if (ztaVarArr[b].a.size() == 0) {
            zta ztaVar2 = ztaVarArr[b];
            boolean[] zArr = ztaVar2.i;
            if ((!zArr[0] || !zArr[1]) && ztaVar2.l) {
                return 0;
            }
        }
        if (ztaVarArr[b].c() != 0) {
            int c = ztaVarArr[b].c();
            zta ztaVar3 = ztaVarArr[b];
            return Math.max(c, ztaVar3.a.size() + ztaVar3.m);
        }
        zta ztaVar4 = ztaVarArr[b];
        int size = ztaVar4.a.size() + ztaVar4.m;
        if (size == 0) {
            return size;
        }
        zta ztaVar5 = ztaVarArr[b];
        boolean[] zArr2 = ztaVar5.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        int i = ztaVar5.n;
        return i != 0 ? size + i : size + 1;
    }

    @Override // gi9
    public final int d(int i) {
        zta[] ztaVarArr = this.f.f1;
        byte b = this.d;
        if (ztaVarArr[b].c.size() == 0 && !ztaVarArr[b].g) {
            return 9;
        }
        zta ztaVar = ztaVarArr[b];
        int i2 = ztaVar.m;
        if (i < i2 || i >= ztaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // gi9
    public final int e() {
        return this.f.f1[this.d].c();
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        kua kuaVar = this.f;
        long j = kuaVar.Z0;
        SparseArray[] sparseArrayArr = kuaVar.P0;
        zta ztaVar = kuaVar.f1[this.d];
        ArrayList arrayList = ztaVar.a;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 7) {
            if (view instanceof jqa) {
                jqa jqaVar = (jqa) view;
                fc7 fc7Var = (fc7) arrayList.get(i - ztaVar.m);
                jqaVar.c(fc7Var, i != arrayList.size() - 1);
                if (kuaVar.o1) {
                    jqaVar.b(sparseArrayArr[(fc7.E0(fc7Var.k) > j ? 1 : (fc7.E0(fc7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var.i1()) >= 0, !kuaVar.R0);
                    return;
                } else {
                    jqaVar.b(false, !kuaVar.R0);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof fqa)) {
            fqa fqaVar = (fqa) view;
            fc7 fc7Var2 = (fc7) arrayList.get(i - ztaVar.m);
            fqaVar.f(fc7Var2, i != arrayList.size() - 1);
            if (kuaVar.o1) {
                fqaVar.e(sparseArrayArr[(fc7.E0(fc7Var2.k) > j ? 1 : (fc7.E0(fc7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fc7Var2.i1()) >= 0, !kuaVar.R0);
            } else {
                fqaVar.e(false, !kuaVar.R0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View pk4Var;
        kua kuaVar = this.f;
        po4 po4Var = kuaVar.b;
        ArrayList arrayList = kuaVar.u0;
        k0c k0cVar = kuaVar.r1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                po4 po4Var2 = new po4(context, k0cVar);
                if (b2 == 2) {
                    po4Var2.setViewType(4);
                } else {
                    po4Var2.setViewType(3);
                }
                po4Var2.x = false;
                po4Var2.setIsSingleCell(true);
                po4Var2.setGlobalGradientView(po4Var);
                view = po4Var2;
            } else {
                if (i == 9) {
                    wi G = kua.G(b2, kuaVar.Z0, k0cVar, context);
                    G.setLayoutParams(new oi9(-1, -1));
                    return new lh9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    pk4Var = new pk4(this, context, k0cVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    pk4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        pk4Var = view2;
                    }
                }
                fqa fqaVar = (fqa) pk4Var;
                fqaVar.setGlobalGradientView(po4Var);
                view = pk4Var;
                if (b2 == 4) {
                    kuaVar.v0.add(fqaVar);
                    view = pk4Var;
                }
            }
        } else {
            jqa jqaVar = new jqa(0, k0cVar, context);
            jqaVar.setGlobalGradientView(po4Var);
            view = jqaVar;
        }
        return j47.h(view, view, -1, -2);
    }
}
