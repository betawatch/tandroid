// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg9 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii9 b;

    public /* synthetic */ xg9(ii9 ii9Var, byte b) {
        this.a = b;
        this.b = ii9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.Z().size() <= 1) goto L27;
     */
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        oec oecVar;
        byte b = this.a;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                ii9Var.h0((Integer) obj);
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
                ii9Var.m0(true, true);
                m44 m44Var = ii9Var.h;
                if (m44Var != null && (oecVar = m44Var.g3) != null) {
                    oecVar.O(true);
                    if (booleanValue) {
                        ii9Var.h.z0(0);
                    }
                }
                ii9Var.u0();
                rh9 rh9Var = ii9Var.H;
                if (rh9Var != null) {
                    rh9Var.setSorting(zh9Var.q);
                }
                ii9Var.r0();
                rh9 rh9Var2 = ii9Var.I;
                if (rh9Var2 != null && (rh9Var2.getParent() instanceof View)) {
                    ((View) ii9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (ii9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    ii9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? ve6.M0(2131749963, null) : ve6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (ii9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    ii9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? ve6.M0(2131749971, null) : ve6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (ii9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    ii9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? ve6.M0(2131749959, null) : ve6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (ii9Var.h != null && ii9Var.a0()) {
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
