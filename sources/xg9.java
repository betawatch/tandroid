// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg9 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii9 b;

    public /* synthetic */ xg9(ii9 ii9Var, byte b) {
        this.a = b;
        this.b = ii9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.a0().size() <= 1) goto L27;
     */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        qec qecVar;
        byte b = this.a;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                ii9Var.i0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                zh9 zh9Var = ii9Var.e;
                int i = zh9Var.f;
                ArrayList arrayList = zh9Var.b;
                HashSet hashSet = zh9Var.m;
                ArrayList arrayList2 = zh9Var.i;
                HashSet hashSet2 = zh9Var.l;
                ArrayList arrayList3 = zh9Var.h;
                HashSet hashSet3 = zh9Var.k;
                ArrayList arrayList4 = zh9Var.g;
                boolean z = false;
                if (i <= 12 && !zh9Var.f()) {
                    boolean z2 = zh9Var.s;
                    boolean z3 = zh9Var.t;
                    boolean z4 = zh9Var.u;
                    zh9Var.j();
                    boolean z5 = (zh9Var.g() && !zh9Var.s) || (zh9Var.h() && !zh9Var.t);
                    zh9Var.s = z2;
                    zh9Var.t = z3;
                    zh9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                ii9Var.n0(true, true);
                l44 l44Var = ii9Var.h;
                if (l44Var != null && (qecVar = l44Var.g3) != null) {
                    qecVar.O(true);
                    if (booleanValue) {
                        ii9Var.h.z0(0);
                    }
                }
                ii9Var.v0();
                rh9 rh9Var = ii9Var.H;
                if (rh9Var != null) {
                    rh9Var.setSorting(zh9Var.q);
                }
                ii9Var.s0();
                rh9 rh9Var2 = ii9Var.I;
                if (rh9Var2 != null && (rh9Var2.getParent() instanceof View)) {
                    ((View) ii9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (ii9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    ii9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? ue6.M0(2131749963, null) : ue6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (ii9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    ii9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? ue6.M0(2131749971, null) : ue6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (ii9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    ii9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? ue6.M0(2131749959, null) : ue6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (ii9Var.h != null && ii9Var.b0()) {
                    zh9Var.o(false);
                }
                if ((zh9Var.z || zh9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                ii9Var.a.a(z, true);
                break;
            default:
                ii9Var.presentFragment((e) obj);
                break;
        }
    }
}
