// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vb1 extends fp9 {
    public boolean a;
    public final /* synthetic */ gc1 b;

    public vb1(gc1 gc1Var) {
        this.b = gc1Var;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        gc1 gc1Var = this.b;
        ArrayList arrayList = gc1Var.x;
        int K0 = gc1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(gc1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = gc1Var.c.j3.H.size();
            if (!gc1Var.I && !gc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                an.h3(new b31(this, (dc1) w50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            gc1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
