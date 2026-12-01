// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wi4 extends pb9 {
    public final Context r;
    public final vi4 s = new vi4(this);
    public final /* synthetic */ zi4 w;

    public wi4(zi4 zi4Var, Context context) {
        this.w = zi4Var;
        this.r = context;
    }

    @Override // cb9
    public final String F(int i) {
        return null;
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // pb9
    public final int M(int i) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) zi4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // pb9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // pb9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // pb9
    public final int R() {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i = 0;
        if (zi4Var.f.isEmpty() || (arrayList.isEmpty() && zi4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // pb9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new m85(this.r, null);
            view.setBackgroundColor(etb.w0(null, etb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((m85) view).setText(ue6.e0(((z77) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // pb9
    public final boolean V(int i, int i2, zc9 zc9Var) {
        return true;
    }

    @Override // pb9
    public final void W(int i, int i2, zc9 zc9Var) {
        zi4 zi4Var = this.w;
        ArrayList arrayList = zi4Var.n;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zi4Var.r.get((String) arrayList.get(i));
            int i4 = zc9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((m85) view).setText(ue6.e0(((z77) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                bka bkaVar = (bka) view;
                z77 z77Var = (z77) arrayList2.get(i2);
                boolean z2 = bkaVar.getMessage() != null && bkaVar.getMessage().e1() == z77Var.e1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zi4Var.N)) {
                    z = true;
                }
                bkaVar.E = z;
                bkaVar.e();
                bkaVar.c0 = z77Var;
                bkaVar.requestLayout();
                bkaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, bkaVar, z77Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        Context context = this.r;
        if (i == 0) {
            m85Var = new m85(context, null);
        } else if (i != 1) {
            rm4 rm4Var = new rm4(context, null);
            rm4Var.setViewType(5);
            rm4Var.setIsSingleCell(true);
            m85Var = rm4Var;
        } else {
            bka bkaVar = new bka(1, null, context);
            bkaVar.setDelegate(this.s);
            m85Var = bkaVar;
        }
        return rw6.h(m85Var, m85Var, -1, -2);
    }
}
