// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wua extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tva b;

    public /* synthetic */ wua(tva tvaVar, byte b) {
        this.a = b;
        this.b = tvaVar;
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a41 a41Var;
        byte b = this.a;
        tva tvaVar = this.b;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    tvaVar.P0();
                    tvaVar.k2 = tvaVar.j2;
                }
                w41 w41Var = w41.x;
                if (w41Var != null && (a41Var = w41Var.e) != null && (a41Var.getParent() instanceof View) && ((View) w41.x.e.getParent()).getParent() == tvaVar.v1) {
                    w41.e();
                    break;
                }
                break;
            case 1:
                if (i2 != 0) {
                    tvaVar.P0();
                    tvaVar.k2 = tvaVar.j2;
                    break;
                }
                break;
            default:
                if (i2 != 0) {
                    tvaVar.P0();
                    tvaVar.k2 = tvaVar.j2;
                    break;
                }
                break;
        }
    }
}
