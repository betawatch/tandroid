// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zza extends jm9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ m0b f;

    /* JADX WARN: Multi-variable type inference failed */
    public zza(m0b m0bVar, Context context, int i) {
        this.f = m0bVar;
        this.c = context;
        this.d = i;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override // jm9
    public final String F(int i) {
        ArrayList arrayList = this.f.g1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((mza) arrayList.get(i2)).b) {
                return ((mza) arrayList.get(i2)).a;
            }
        }
        return ((mza) y40.g(1, arrayList)).a;
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        int measuredHeight = bn9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // jm9
    public final void J(bn9 bn9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < bn9Var.getChildCount() && (i = m0b.Q(bn9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.M(this.d, bn9Var, true);
            }
        }
    }

    @Override // jm9
    public final void K() {
        this.e = true;
        hza P = this.f.P(this.d);
        if (P != null) {
            m0b.r1(P, null, false);
        }
    }

    @Override // gn9
    public final int b() {
        b0b[] b0bVarArr = this.f.g1;
        byte b = this.d;
        b0b b0bVar = b0bVarArr[b];
        if (b0bVar.o) {
            return b0bVar.c();
        }
        if (b0bVar.a.size() == 0 && !b0bVarArr[b].g) {
            return 1;
        }
        if (b0bVarArr[b].a.size() == 0) {
            b0b b0bVar2 = b0bVarArr[b];
            boolean[] zArr = b0bVar2.i;
            if ((!zArr[0] || !zArr[1]) && b0bVar2.l) {
                return 0;
            }
        }
        if (b0bVarArr[b].c() != 0) {
            int c = b0bVarArr[b].c();
            b0b b0bVar3 = b0bVarArr[b];
            return Math.max(c, b0bVar3.a.size() + b0bVar3.m);
        }
        b0b b0bVar4 = b0bVarArr[b];
        int size = b0bVar4.a.size() + b0bVar4.m;
        if (size == 0) {
            return size;
        }
        b0b b0bVar5 = b0bVarArr[b];
        boolean[] zArr2 = b0bVar5.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        int i = b0bVar5.n;
        return i != 0 ? size + i : size + 1;
    }

    @Override // gn9
    public final int d(int i) {
        b0b[] b0bVarArr = this.f.g1;
        byte b = this.d;
        if (b0bVarArr[b].c.size() == 0 && !b0bVarArr[b].g) {
            return 9;
        }
        b0b b0bVar = b0bVarArr[b];
        int i2 = b0bVar.m;
        if (i < i2 || i >= b0bVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // gn9
    public final int e() {
        return this.f.g1[this.d].c();
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        m0b m0bVar = this.f;
        long j = m0bVar.a1;
        SparseArray[] sparseArrayArr = m0bVar.Q0;
        b0b b0bVar = m0bVar.g1[this.d];
        ArrayList arrayList = b0bVar.a;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 7) {
            if (view instanceof jwa) {
                jwa jwaVar = (jwa) view;
                ug7 ug7Var = (ug7) arrayList.get(i - b0bVar.m);
                jwaVar.c(ug7Var, i != arrayList.size() - 1);
                if (m0bVar.p1) {
                    jwaVar.b(sparseArrayArr[(ug7.B0(ug7Var.k) > j ? 1 : (ug7.B0(ug7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var.f1()) >= 0, !m0bVar.S0);
                    return;
                } else {
                    jwaVar.b(false, !m0bVar.S0);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof fwa)) {
            fwa fwaVar = (fwa) view;
            ug7 ug7Var2 = (ug7) arrayList.get(i - b0bVar.m);
            fwaVar.f(ug7Var2, i != arrayList.size() - 1);
            if (m0bVar.p1) {
                fwaVar.e(sparseArrayArr[(ug7.B0(ug7Var2.k) > j ? 1 : (ug7.B0(ug7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var2.f1()) >= 0, !m0bVar.S0);
            } else {
                fwaVar.e(false, !m0bVar.S0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View jo4Var;
        m0b m0bVar = this.f;
        js4 js4Var = m0bVar.b;
        ArrayList arrayList = m0bVar.x0;
        f6c f6cVar = m0bVar.s1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                js4 js4Var2 = new js4(context, f6cVar);
                if (b2 == 2) {
                    js4Var2.setViewType(4);
                } else {
                    js4Var2.setViewType(3);
                }
                js4Var2.x = false;
                js4Var2.setIsSingleCell(true);
                js4Var2.setGlobalGradientView(js4Var);
                view = js4Var2;
            } else {
                if (i == 9) {
                    xi G = m0b.G(b2, m0bVar.a1, f6cVar, context);
                    G.setLayoutParams(new on9(-1, -1));
                    return new lm9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    jo4Var = new jo4(this, context, f6cVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    jo4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        jo4Var = view2;
                    }
                }
                fwa fwaVar = (fwa) jo4Var;
                fwaVar.setGlobalGradientView(js4Var);
                view = jo4Var;
                if (b2 == 4) {
                    m0bVar.y0.add(fwaVar);
                    view = jo4Var;
                }
            }
        } else {
            jwa jwaVar = new jwa(0, f6cVar, context);
            jwaVar.setGlobalGradientView(js4Var);
            view = jwaVar;
        }
        return ny6.g(view, view, -1, -2);
    }
}
