// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yu3 extends jv5 {
    public boolean e;
    public final /* synthetic */ av3 f;

    public yu3(av3 av3Var) {
        this.f = av3Var;
    }

    @Override // jv5
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        super.a(recyclerView, na9Var);
        na9Var.a.setPressed(false);
    }

    @Override // jv5
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        if (na9Var.f != na9Var2.f) {
            return false;
        }
        int b = na9Var.b();
        int b2 = na9Var2.b();
        av3 av3Var = this.f;
        xu3 xu3Var = av3Var.a;
        av3 av3Var2 = xu3Var.f;
        int i = av3Var2.n;
        ArrayList arrayList = av3Var2.e;
        int i2 = b - i;
        int i3 = b2 - i;
        int i4 = av3Var2.r - i;
        if (i2 >= 0 && i3 >= 0 && i2 < i4 && i3 < i4) {
            Long l = (Long) arrayList.get(i2);
            arrayList.set(i2, (Long) arrayList.get(i3));
            arrayList.set(i3, l);
            xu3Var.j(b, b2);
            ((zd5) na9Var.a).setDrawDivider(b2 != av3Var.r - 1);
            ((zd5) na9Var2.a).setDrawDivider(b != av3Var.r - 1);
            this.e = true;
        }
        return true;
    }

    @Override // jv5
    public final void q(na9 na9Var, int i) {
        av3 av3Var = this.f;
        if (i != 0) {
            av3Var.b.L0(false);
            na9Var.a.setPressed(true);
        } else if (this.e) {
            zu3 zu3Var = av3Var.f;
            if (zu3Var != null) {
                zu3Var.a();
            }
            this.e = false;
        }
    }
}
