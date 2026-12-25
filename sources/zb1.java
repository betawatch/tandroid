// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zb1 extends lo9 {
    public boolean a;
    public final /* synthetic */ kc1 b;

    public zb1(kc1 kc1Var) {
        this.b = kc1Var;
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kc1 kc1Var = this.b;
        ArrayList arrayList = kc1Var.x;
        int K0 = kc1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(kc1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = kc1Var.c.j3.H.size();
            if (!kc1Var.I && !kc1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                cn.g3(new f31(this, (hc1) y50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            kc1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
