// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wfa extends yf9 {
    public final /* synthetic */ uy1 a;

    public wfa(uy1 uy1Var) {
        this.a = uy1Var;
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uy1 uy1Var = this.a;
        View view = uy1Var.v;
        boolean z = uy1Var.x.H0() != 0;
        Boolean bool = uy1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            uy1Var.y = Boolean.valueOf(z);
        }
    }
}
