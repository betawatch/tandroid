// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zw3 extends vy5 {
    public boolean e;
    public final /* synthetic */ bx3 f;

    public zw3(bx3 bx3Var) {
        this.f = bx3Var;
    }

    @Override // vy5
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        super.a(recyclerView, ef9Var);
        ef9Var.a.setPressed(false);
    }

    @Override // vy5
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        if (ef9Var.f != ef9Var2.f) {
            return false;
        }
        int b = ef9Var.b();
        int b2 = ef9Var2.b();
        bx3 bx3Var = this.f;
        yw3 yw3Var = bx3Var.a;
        bx3 bx3Var2 = yw3Var.f;
        int i = bx3Var2.n;
        ArrayList arrayList = bx3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = bx3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            yw3Var.j(b, b2);
            ((jh5) ef9Var.a).setDrawDivider(b2 != bx3Var.r - 1);
            ((jh5) ef9Var2.a).setDrawDivider(b != bx3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // vy5
    public final void q(ef9 ef9Var, int i) {
        bx3 bx3Var = this.f;
        if (i != 0) {
            bx3Var.b.N0(false);
            ef9Var.a.setPressed(true);
        } else if (this.e) {
            ax3 ax3Var = bx3Var.f;
            if (ax3Var != null) {
                ax3Var.a();
            }
            this.e = false;
        }
    }
}
