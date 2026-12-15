// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vk4 extends yf9 {
    public final Context r;
    public final uk4 s = new uk4(this);
    public final /* synthetic */ yk4 w;

    public vk4(yk4 yk4Var, Context context) {
        this.w = yk4Var;
        this.r = context;
    }

    @Override // lf9
    public final String F(int i) {
        return null;
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // yf9
    public final int M(int i) {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) yk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // yf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // yf9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // yf9
    public final int R() {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i = 0;
        if (yk4Var.f.isEmpty() || (arrayList.isEmpty() && yk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !yk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // yf9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new ub5(this.r, null);
            view.setBackgroundColor(cyb.v0(null, cyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((ub5) view).setText(hi6.e0(((ab7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // yf9
    public final boolean V(int i, int i2, eh9 eh9Var) {
        return true;
    }

    @Override // yf9
    public final void W(int i, int i2, eh9 eh9Var) {
        yk4 yk4Var = this.w;
        ArrayList arrayList = yk4Var.n;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) yk4Var.r.get((String) arrayList.get(i));
            int i4 = eh9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((ub5) view).setText(hi6.e0(((ab7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                loa loaVar = (loa) view;
                ab7 ab7Var = (ab7) arrayList2.get(i2);
                boolean z2 = loaVar.getMessage() != null && loaVar.getMessage().f1() == ab7Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && yk4Var.N)) {
                    z = true;
                }
                loaVar.E = z;
                loaVar.e();
                loaVar.c0 = ab7Var;
                loaVar.requestLayout();
                loaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, loaVar, ab7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ub5 ub5Var;
        Context context = this.r;
        if (i == 0) {
            ub5Var = new ub5(context, null);
        } else if (i != 1) {
            qo4 qo4Var = new qo4(context, null);
            qo4Var.setViewType(5);
            qo4Var.setIsSingleCell(true);
            ub5Var = qo4Var;
        } else {
            loa loaVar = new loa(1, null, context);
            loaVar.setDelegate(this.s);
            ub5Var = loaVar;
        }
        return d37.h(ub5Var, ub5Var, -1, -2);
    }
}
