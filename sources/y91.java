// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class y91 extends fd9 {
    public boolean a;
    public final /* synthetic */ ja1 b;

    public y91(ja1 ja1Var) {
        this.b = ja1Var;
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ja1 ja1Var = this.b;
        ArrayList arrayList = ja1Var.x;
        int K0 = ja1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ja1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = ja1Var.c.g3.E.size();
            if (!ja1Var.F && !ja1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                pl.e3(new y31(this, (ga1) a10.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            ja1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
