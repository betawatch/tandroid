// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z91 extends na9 {
    public boolean a;
    public final /* synthetic */ ka1 b;

    public z91(ka1 ka1Var) {
        this.b = ka1Var;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ka1 ka1Var = this.b;
        ArrayList arrayList = ka1Var.x;
        int K0 = ka1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ka1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = ka1Var.c.g3.E.size();
            if (!ka1Var.F && !ka1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                hm.c3(new z31(this, (ha1) b10.g(1, arrayList), (byte) 7));
            }
        }
        if (i2 != 0 && this.a) {
            ka1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
