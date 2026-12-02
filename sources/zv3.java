// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zv3 extends kx5 {
    public boolean e;
    public final /* synthetic */ bw3 f;

    public zv3(bw3 bw3Var) {
        this.f = bw3Var;
    }

    @Override // kx5
    public final void a(RecyclerView recyclerView, zc9 zc9Var) {
        super.a(recyclerView, zc9Var);
        zc9Var.a.setPressed(false);
    }

    @Override // kx5
    public final boolean o(RecyclerView recyclerView, zc9 zc9Var, zc9 zc9Var2) {
        if (zc9Var.f != zc9Var2.f) {
            return false;
        }
        int b = zc9Var.b();
        int b2 = zc9Var2.b();
        bw3 bw3Var = this.f;
        yv3 yv3Var = bw3Var.a;
        bw3 bw3Var2 = yv3Var.f;
        int i = bw3Var2.n;
        ArrayList arrayList = bw3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = bw3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            yv3Var.j(b, b2);
            ((ag5) zc9Var.a).setDrawDivider(b2 != bw3Var.r - 1);
            ((ag5) zc9Var2.a).setDrawDivider(b != bw3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // kx5
    public final void q(zc9 zc9Var, int i) {
        bw3 bw3Var = this.f;
        if (i != 0) {
            bw3Var.b.M0(false);
            zc9Var.a.setPressed(true);
        } else if (this.e) {
            aw3 aw3Var = bw3Var.f;
            if (aw3Var != null) {
                aw3Var.a();
            }
            this.e = false;
        }
    }
}
