// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wh4 extends ma9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ ci4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public wh4(ci4 ci4Var, Context context, int i) {
        this.w = ci4Var;
        this.r = context;
        this.s = i;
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
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        return (b == 2 || b == 4) ? 3 : 1;
    }

    @Override // ma9
    public final int R() {
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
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
        return i == 0 || i2 != 0;
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        boolean z;
        ci4 ci4Var = this.w;
        ArrayList arrayList = ci4Var.n;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ci4Var.r.get((String) arrayList.get(i));
            int i4 = ub9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((p75) view).setText(xd6.e0(((a77) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    oia oiaVar = (oia) view;
                    a77 a77Var = (a77) arrayList2.get(i2);
                    boolean z3 = oiaVar.getMessage() != null && oiaVar.getMessage().e1() == a77Var.e1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ci4Var.N)) {
                        z2 = true;
                    }
                    oiaVar.f(a77Var, z2);
                    oiaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, oiaVar, a77Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            sia siaVar = (sia) view;
            a77 a77Var2 = (a77) arrayList2.get(i2);
            if (siaVar.getMessage() == null || siaVar.getMessage().e1() != a77Var2.e1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ci4Var.N)) {
                z = true;
            }
            siaVar.c(a77Var2, z);
            siaVar.getViewTreeObserver().addOnPreDrawListener(new x32(this, siaVar, a77Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout p75Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            p75Var = new p75(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new vh4(this, context);
                } else {
                    ul4 ul4Var = new ul4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        ul4Var.setViewType(4);
                    } else {
                        ul4Var.setViewType(3);
                    }
                    ul4Var.setIsSingleCell(true);
                    frameLayout = ul4Var;
                }
                return uv6.h(frameLayout, frameLayout, -1, -2);
            }
            p75Var = new sia(2, null, context);
        }
        frameLayout = p75Var;
        return uv6.h(frameLayout, frameLayout, -1, -2);
    }
}
