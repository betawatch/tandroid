// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zj4 extends od9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ ek4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public zj4(ek4 ek4Var, Context context, int i) {
        this.w = ek4Var;
        this.r = context;
        this.s = i;
    }

    @Override // bd9
    public final String F(int i) {
        return null;
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // od9
    public final int M(int i) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) ek4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // od9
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

    @Override // od9
    public final int R() {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ek4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // od9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new q95(this.r, null);
            view.setBackgroundColor(lvb.w0(null, lvb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((q95) view).setText(ag6.e0(((e97) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // od9
    public final boolean V(int i, int i2, ue9 ue9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // od9
    public final void W(int i, int i2, ue9 ue9Var) {
        boolean z;
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ek4Var.r.get((String) arrayList.get(i));
            int i4 = ue9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((q95) view).setText(ag6.e0(((e97) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    qla qlaVar = (qla) view;
                    e97 e97Var = (e97) arrayList2.get(i2);
                    boolean z3 = qlaVar.getMessage() != null && qlaVar.getMessage().f1() == e97Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ek4Var.N)) {
                        z2 = true;
                    }
                    qlaVar.f(e97Var, z2);
                    qlaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, qlaVar, e97Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            vla vlaVar = (vla) view;
            e97 e97Var2 = (e97) arrayList2.get(i2);
            if (vlaVar.getMessage() == null || vlaVar.getMessage().f1() != e97Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ek4Var.N)) {
                z = true;
            }
            vlaVar.c(e97Var2, z);
            vlaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, vlaVar, e97Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout q95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            q95Var = new q95(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new yj4(this, context);
                } else {
                    vn4 vn4Var = new vn4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        vn4Var.setViewType(4);
                    } else {
                        vn4Var.setViewType(3);
                    }
                    vn4Var.setIsSingleCell(true);
                    frameLayout = vn4Var;
                }
                return wx6.h(frameLayout, frameLayout, -1, -2);
            }
            q95Var = new vla(2, null, context);
        }
        frameLayout = q95Var;
        return wx6.h(frameLayout, frameLayout, -1, -2);
    }
}
