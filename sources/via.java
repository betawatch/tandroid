// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class via extends si9 {
    public final /* synthetic */ jy1 a;

    public via(jy1 jy1Var) {
        this.a = jy1Var;
    }

    @Override // si9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jy1 jy1Var = this.a;
        View view = jy1Var.v;
        boolean z = jy1Var.x.H0() != 0;
        Boolean bool = jy1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            jy1Var.y = Boolean.valueOf(z);
        }
    }
}
