// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z81 extends kb9 {
    public boolean a;
    public final /* synthetic */ k91 b;

    public z81(k91 k91Var) {
        this.b = k91Var;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k91 k91Var = this.b;
        ArrayList arrayList = k91Var.x;
        int K0 = k91Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(k91Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = k91Var.c.g3.E.size();
            if (!k91Var.F && !k91Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                hl.d3(new a31(this, (h91) b00.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            k91Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
