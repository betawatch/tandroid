// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zga extends xg9 {
    public final /* synthetic */ qy1 a;

    public zga(qy1 qy1Var) {
        this.a = qy1Var;
    }

    @Override // xg9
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
