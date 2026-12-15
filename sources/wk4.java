// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wk4 extends bg9 {
    public final Context r;
    public final vk4 s = new vk4(this);
    public final /* synthetic */ zk4 w;

    public wk4(zk4 zk4Var, Context context) {
        this.w = zk4Var;
        this.r = context;
    }

    @Override // of9
    public final String F(int i) {
        return null;
    }

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // bg9
    public final int M(int i) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) zk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // bg9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // bg9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // bg9
    public final int R() {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i = 0;
        if (zk4Var.f.isEmpty() || (arrayList.isEmpty() && zk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !zk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // bg9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new yb5(this.r, null);
            view.setBackgroundColor(gyb.v0(null, gyb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((yb5) view).setText(ki6.e0(((db7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // bg9
    public final boolean V(int i, int i2, hh9 hh9Var) {
        return true;
    }

    @Override // bg9
    public final void W(int i, int i2, hh9 hh9Var) {
        zk4 zk4Var = this.w;
        ArrayList arrayList = zk4Var.n;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) zk4Var.r.get((String) arrayList.get(i));
            int i4 = hh9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((yb5) view).setText(ki6.e0(((db7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                ooa ooaVar = (ooa) view;
                db7 db7Var = (db7) arrayList2.get(i2);
                boolean z2 = ooaVar.getMessage() != null && ooaVar.getMessage().f1() == db7Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && zk4Var.N)) {
                    z = true;
                }
                ooaVar.E = z;
                ooaVar.e();
                ooaVar.c0 = db7Var;
                ooaVar.requestLayout();
                ooaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, ooaVar, db7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        yb5 yb5Var;
        Context context = this.r;
        if (i == 0) {
            yb5Var = new yb5(context, null);
        } else if (i != 1) {
            ro4 ro4Var = new ro4(context, null);
            ro4Var.setViewType(5);
            ro4Var.setIsSingleCell(true);
            yb5Var = ro4Var;
        } else {
            ooa ooaVar = new ooa(1, null, context);
            ooaVar.setDelegate(this.s);
            yb5Var = ooaVar;
        }
        return g37.h(yb5Var, yb5Var, -1, -2);
    }
}
