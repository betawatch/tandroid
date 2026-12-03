// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class v5a extends a6a {
    public final /* synthetic */ int n3;
    public final /* synthetic */ y6a o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5a(y6a y6aVar, Context context, int i) {
        super(y6aVar, context);
        this.o3 = y6aVar;
        this.n3 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void n0(int i) {
        y6a y6aVar = this.o3;
        p5a p5aVar = y6aVar.g0;
        if (i == 0) {
            y6aVar.y1 = false;
            if (y6aVar.a == -1 || p5aVar.getVisibility() != 0 || p5aVar.getTranslationY() <= (-ol.M(51.0f))) {
                return;
            }
            y6aVar.u(p5aVar.getTranslationY() > ((float) (-ol.M(16.0f))) ? 0 : 1, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        int i2;
        y6a y6aVar = this.o3;
        y6aVar.f();
        if (!y6aVar.y1) {
            int H0 = y6aVar.s0.H0();
            ArrayList arrayList = y6aVar.E0;
            SparseIntArray sparseIntArray = y6aVar.x0;
            if (H0 != -1) {
                if (H0 > ((arrayList.size() <= 40 || y6aVar.D0) ? arrayList.size() + (y6aVar.O0 ? 1 : 0) : 40) && H0 > y6aVar.J0.size()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= sparseIntArray.size()) {
                            break;
                        }
                        int keyAt = sparseIntArray.keyAt(i3);
                        int valueAt = sparseIntArray.valueAt(i3);
                        f34 f34Var = valueAt >= 0 ? (f34) y6aVar.N0.get(valueAt) : null;
                        if (f34Var != null) {
                            boolean z = f34Var.h;
                            ArrayList arrayList2 = f34Var.c;
                            int size = z ? arrayList2.size() : Math.min(24, arrayList2.size());
                            if (H0 > keyAt && H0 <= keyAt + 1 + size) {
                                a14 a14Var = y6aVar.e0;
                                a14Var.j(((a14Var.E == null || !a14Var.b0) ? 0 : 1) + (a14Var.y != null ? 1 : 0) + valueAt, true);
                            }
                        }
                        i3++;
                    }
                } else {
                    y6aVar.e0.j(0, true);
                }
            }
        }
        y6aVar.C();
        ol.U3(y6aVar.f0, y6aVar.i0.computeVerticalScrollOffset() != 0 || (i2 = this.n3) == 0 || i2 == 12 || i2 == 10 || i2 == 1 || i2 == 11 || i2 == 6, 1.0f, true, true);
        y6aVar.l();
    }
}
