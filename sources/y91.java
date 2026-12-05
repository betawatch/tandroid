// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y91 extends ke9 {
    public boolean a;
    public final /* synthetic */ ja1 b;

    public y91(ja1 ja1Var) {
        this.b = ja1Var;
    }

    @Override // ke9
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
