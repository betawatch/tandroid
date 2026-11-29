// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vv3 extends ew5 {
    public boolean e;
    public final /* synthetic */ xv3 f;

    public vv3(xv3 xv3Var) {
        this.f = xv3Var;
    }

    @Override // ew5
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        super.a(recyclerView, xa9Var);
        xa9Var.a.setPressed(false);
    }

    @Override // ew5
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        if (xa9Var.f != xa9Var2.f) {
            return false;
        }
        int b = xa9Var.b();
        int b2 = xa9Var2.b();
        xv3 xv3Var = this.f;
        uv3 uv3Var = xv3Var.a;
        xv3 xv3Var2 = uv3Var.f;
        int i = xv3Var2.n;
        ArrayList arrayList = xv3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = xv3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            uv3Var.j(b, b2);
            ((ue5) xa9Var.a).setDrawDivider(b2 != xv3Var.r - 1);
            ((ue5) xa9Var2.a).setDrawDivider(b != xv3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // ew5
    public final void q(xa9 xa9Var, int i) {
        xv3 xv3Var = this.f;
        if (i != 0) {
            xv3Var.b.K0(false);
            xa9Var.a.setPressed(true);
        } else if (this.e) {
            wv3 wv3Var = xv3Var.f;
            if (wv3Var != null) {
                wv3Var.a();
            }
            this.e = false;
        }
    }
}
