// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zj2 implements bff {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ zj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // bff
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                k09 k09Var = (k09) this.c;
                ProfileActivity profileActivity = k09Var.n;
                int k = profileActivity.r0.H0.k(i);
                k09Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        k09Var.c();
                        break;
                    } else {
                        nm.i3(new qy8(k09Var, (byte) 3), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // bff
    public final void b(float f, int i, int i2) {
        c65 c65Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((s19) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                c65Var = ((e) ((k09) view).n).glassEngine;
                c65Var.g();
                break;
        }
    }

    @Override // bff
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
        s19 s19Var = (s19) this.c;
        if (s19Var.A0 != null) {
            int currentItem = s19Var.getCurrentItem();
            int k = s19Var.A0.k(currentItem) + s19Var.A0.j();
            if (currentItem != k) {
                s19Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
