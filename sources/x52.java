// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x52 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b62 b;

    public /* synthetic */ x52(b62 b62Var, byte b) {
        this.a = b;
        this.b = b62Var;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        mg9 mg9Var;
        byte b = this.a;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                ov ovVar = b62Var.j0;
                w22 w22Var = b62Var.d;
                boolean z = i != 0;
                b62Var.f0 = z;
                if (!z && b62Var.d0 != null) {
                    b62Var.d0 = null;
                }
                if (i == 0) {
                    int q0 = w22Var.q0();
                    int i2 = w22Var.s;
                    if (((w22Var.i3.b[0] - i2) - q0) + i2 < w22Var.N0() && (mg9Var = (mg9) ovVar.N(0)) != null) {
                        View view = mg9Var.a;
                        if (view.getTop() > 0) {
                            ovVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && b62Var.x0 && b62Var.y0) {
                    w22 w22Var2 = b62Var.d;
                    w22Var2.j(w22Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                b62 b62Var = this.b;
                b62Var.x0();
                if (b62Var.d0 != null) {
                    b62Var.e0 += i2;
                }
                b62Var.d.q1(b62Var, i2);
                break;
        }
    }
}
