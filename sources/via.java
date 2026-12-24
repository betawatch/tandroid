// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class via extends aja {
    public final /* synthetic */ int o3;
    public final /* synthetic */ xja p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public via(xja xjaVar, Context context, int i) {
        super(xjaVar, context);
        this.p3 = xjaVar;
        this.o3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        xja xjaVar = this.p3;
        pia piaVar = xjaVar.j0;
        if (i == 0) {
            xjaVar.B1 = false;
            if (xjaVar.a == -1 || piaVar.getVisibility() != 0 || piaVar.getTranslationY() <= (-cn.M(51.0f))) {
                return;
            }
            xjaVar.t(piaVar.getTranslationY() > ((float) (-cn.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        int i2;
        xja xjaVar = this.p3;
        xjaVar.f();
        if (!xjaVar.B1) {
            int H0 = xjaVar.v0.H0();
            ArrayList arrayList = xjaVar.H0;
            SparseIntArray sparseIntArray = xjaVar.A0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || xjaVar.G0) ? arrayList.size() + (xjaVar.R0 ? 1 : 0) : 40) && H0 > xjaVar.M0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        d84 d84Var = valueAt >= 0 ? (d84) xjaVar.Q0.get(valueAt) : null;
                        if (d84Var != null) {
                            boolean z = d84Var.h;
                            ArrayList arrayList2 = d84Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                a64 a64Var = xjaVar.h0;
                                a64Var.j(((a64Var.H == null || !a64Var.e0) ? 0 : 1) + (a64Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    xjaVar.h0.j(0, true);
                }
            }
        }
        xjaVar.B();
        cn.X3(xjaVar.i0, xjaVar.l0.computeVerticalScrollOffset() != 0 || (i2 = this.o3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        xjaVar.k();
    }
}
