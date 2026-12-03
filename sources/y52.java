// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class y52 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;

    public /* synthetic */ y52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                ru ruVar = c62Var.g0;
                w22 w22Var = c62Var.d;
                boolean z = i != 0;
                c62Var.c0 = z;
                if (!z && c62Var.a0 != null) {
                    c62Var.a0 = null;
                }
                if (i == 0) {
                    int q0 = w22Var.q0();
                    int i2 = w22Var.s;
                    if (((w22Var.f3.b[0] - i2) - q0) + i2 < w22Var.N0() && (wb9Var = (wb9) ruVar.L(0)) != null) {
                        View view = wb9Var.a;
                        if (view.getTop() > 0) {
                            ruVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            default:
                if (i == 1 && c62Var.u0 && c62Var.v0) {
                    w22 w22Var2 = c62Var.d;
                    w22Var2.j(w22Var2.getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        switch (this.a) {
            case 0:
                c62 c62Var = this.b;
                c62Var.w0();
                if (c62Var.a0 != null) {
                    c62Var.b0 += i2;
                }
                c62Var.d.q1(c62Var, i2);
                break;
        }
    }
}
