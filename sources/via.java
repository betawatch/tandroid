// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
