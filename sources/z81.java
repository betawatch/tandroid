// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class z81 extends da9 {
    public boolean a;
    public final /* synthetic */ k91 b;

    public z81(k91 k91Var) {
        this.b = k91Var;
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k91 k91Var = this.b;
        ArrayList arrayList = k91Var.x;
        int K0 = k91Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(k91Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = k91Var.c.g3.E.size();
            if (!k91Var.F && !k91Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                gl.d3(new a31(this, (h91) b00.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            k91Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
