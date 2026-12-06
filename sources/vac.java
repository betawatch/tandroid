// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vac extends ue9 {
    public final /* synthetic */ jbc a;

    public vac(jbc jbcVar) {
        this.a = jbcVar;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        jbc jbcVar = this.a;
        uac uacVar = jbcVar.C1;
        if (i == 0) {
            jbcVar.B1 = false;
        } else if (i != 2) {
            return;
        }
        if (jbcVar.B0(false) <= 0.0f || jbcVar.B0(false) >= ul.M(96.0f) || !uacVar.canScrollVertically(1) || !jbcVar.E0()) {
            return;
        }
        jbcVar.B1 = true;
        uacVar.A0(0, (int) jbcVar.B0(false), null);
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jbc jbcVar = this.a;
        jbcVar.b.invalidate();
        boolean canScrollVertically = jbcVar.C1.canScrollVertically(1);
        View view = jbcVar.G1;
        Boolean bool = jbcVar.M1;
        if (bool == null || bool.booleanValue() != canScrollVertically) {
            jbcVar.M1 = Boolean.valueOf(canScrollVertically);
            view.animate().cancel();
            er8.t(view.animate().alpha(canScrollVertically ? 1.0f : 0.0f), n63.h, 320L);
        }
    }
}
