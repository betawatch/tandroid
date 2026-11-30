// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yh4 extends ma9 {
    public final Context r;
    public final xh4 s = new xh4(this);
    public final /* synthetic */ ci4 w;

    public yh4(ci4 ci4Var, Context context) {
        this.w = ci4Var;
        this.r = context;
    }

    @Override // z99
    public final String F(int i) {
        return null;
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ma9
    public final int M(int i) {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) ci4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // ma9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // ma9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // ma9
    public final int R() {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i = 0;
        if (ci4Var.f.isEmpty() || (arrayList.isEmpty() && ci4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ci4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // ma9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new p75(this.r, null);
            view.setBackgroundColor(xrb.w0(null, xrb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((p75) view).setText(xd6.e0(((a77) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // ma9
    public final boolean V(int i, int i2, ub9 ub9Var) {
        return true;
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ci4Var.r.get((String) arrayList.get(i));
            int i4 = ub9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((p75) view).setText(xd6.e0(((a77) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                via viaVar = (via) view;
                a77 a77Var = (a77) arrayList2.get(i2);
                boolean z2 = viaVar.getMessage() != null && viaVar.getMessage().e1() == a77Var.e1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ci4Var.N)) {
                    z = true;
                }
                viaVar.E = z;
                viaVar.e();
                viaVar.c0 = a77Var;
                viaVar.requestLayout();
                viaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, viaVar, a77Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        p75 p75Var;
        Context context = this.r;
        if (i == 0) {
            p75Var = new p75(context, null);
        } else if (i != 1) {
            ul4 ul4Var = new ul4(context, null);
            ul4Var.setViewType(5);
            ul4Var.setIsSingleCell(true);
            p75Var = ul4Var;
        } else {
            via viaVar = new via(1, null, context);
            viaVar.setDelegate(this.s);
            p75Var = viaVar;
        }
        return uv6.h(p75Var, p75Var, -1, -2);
    }
}
