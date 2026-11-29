// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class we9 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;

    public /* synthetic */ we9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (r14.a0().size() <= 1) goto L27;
     */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        ncc nccVar;
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                hg9Var.i0((Integer) obj);
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yf9 yf9Var = hg9Var.e;
                int i = yf9Var.f;
                ArrayList arrayList = yf9Var.b;
                HashSet hashSet = yf9Var.m;
                ArrayList arrayList2 = yf9Var.i;
                HashSet hashSet2 = yf9Var.l;
                ArrayList arrayList3 = yf9Var.h;
                HashSet hashSet3 = yf9Var.k;
                ArrayList arrayList4 = yf9Var.g;
                boolean z = false;
                if (i <= 12 && !yf9Var.f()) {
                    boolean z2 = yf9Var.s;
                    boolean z3 = yf9Var.t;
                    boolean z4 = yf9Var.u;
                    yf9Var.j();
                    boolean z5 = (yf9Var.g() && !yf9Var.s) || (yf9Var.h() && !yf9Var.t);
                    yf9Var.s = z2;
                    yf9Var.t = z3;
                    yf9Var.u = z4;
                    if (!z5) {
                        if (arrayList.size() <= 1) {
                            break;
                        }
                    }
                }
                hg9Var.n0(true, true);
                i44 i44Var = hg9Var.h;
                if (i44Var != null && (nccVar = i44Var.g3) != null) {
                    nccVar.O(true);
                    if (booleanValue) {
                        hg9Var.h.x0(0);
                    }
                }
                hg9Var.v0();
                qf9 qf9Var = hg9Var.H;
                if (qf9Var != null) {
                    qf9Var.setSorting(yf9Var.q);
                }
                hg9Var.s0();
                qf9 qf9Var2 = hg9Var.I;
                if (qf9Var2 != null && (qf9Var2.getParent() instanceof View)) {
                    ((View) hg9Var.I.getParent()).setVisibility(arrayList.size() > 1 ? 8 : 0);
                }
                if (hg9Var.I != null) {
                    int size = arrayList4.size() - hashSet3.size();
                    hg9Var.I.setValue((size <= 0 || size == arrayList4.size()) ? nd6.M0(2131749939, null) : nd6.H(',', "Gift2ResaleFilterModels", size));
                }
                if (hg9Var.M != null) {
                    int size2 = arrayList3.size() - hashSet2.size();
                    hg9Var.M.setValue((size2 <= 0 || size2 == arrayList3.size()) ? nd6.M0(2131749947, null) : nd6.H(',', "Gift2ResaleFilterBackdrops", size2));
                }
                if (hg9Var.N != null) {
                    int size3 = arrayList2.size() - hashSet.size();
                    hg9Var.N.setValue((size3 <= 0 || size3 == arrayList2.size()) ? nd6.M0(2131749935, null) : nd6.H(',', "Gift2ResaleFilterSymbols", size3));
                }
                if (hg9Var.h != null && hg9Var.b0()) {
                    yf9Var.o(false);
                }
                if ((yf9Var.z || yf9Var.f > 0) && (!hashSet3.isEmpty() || !hashSet2.isEmpty() || !hashSet.isEmpty())) {
                    z = true;
                }
                hg9Var.a.a(z, true);
                break;
            default:
                hg9Var.presentFragment((e) obj);
                break;
        }
    }
}
