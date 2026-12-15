// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wga extends ug9 {
    public final /* synthetic */ qy1 a;

    public wga(qy1 qy1Var) {
        this.a = qy1Var;
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qy1 qy1Var = this.a;
        View view = qy1Var.v;
        boolean z = qy1Var.x.H0() != 0;
        Boolean bool = qy1Var.y;
        if (bool == null || z != bool.booleanValue()) {
            view.animate().cancel();
            view.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
            qy1Var.y = Boolean.valueOf(z);
        }
    }
}
