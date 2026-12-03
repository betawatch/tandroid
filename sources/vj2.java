// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vj2 implements eoc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ vj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // eoc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                ix8 ix8Var = (ix8) this.c;
                ProfileActivity profileActivity = ix8Var.n;
                int k = profileActivity.o0.E0.k(i);
                ix8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        ix8Var.c();
                        break;
                    } else {
                        pl.f3(new rj8(ix8Var, (byte) 15), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        f25 f25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((py8) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                f25Var = ((e) ((ix8) view).n).glassEngine;
                f25Var.g();
                break;
        }
    }

    @Override // eoc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    d();
                }
                this.b = i;
                break;
        }
    }

    public final void d() {
        py8 py8Var = (py8) this.c;
        if (py8Var.x0 != null) {
            int currentItem = py8Var.getCurrentItem();
            int k = py8Var.x0.k(currentItem) + py8Var.x0.j();
            if (currentItem != k) {
                py8Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
