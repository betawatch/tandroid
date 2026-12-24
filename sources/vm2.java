// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vm2 implements h5d {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ vm2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // h5d
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                i99 i99Var = (i99) this.c;
                ProfileActivity profileActivity = i99Var.n;
                int k = profileActivity.r0.H0.k(i);
                byte b = 0;
                i99Var.a(this.b != k);
                this.b = k;
                if (profileActivity.u0 != null) {
                    if (!profileActivity.W0.y()) {
                        i99Var.c();
                        break;
                    } else {
                        cn.h3(new h99(i99Var, b), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // h5d
    public final void b(float f, int i, int i2) {
        ka5 ka5Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((pa9) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                ka5Var = ((e) ((i99) view).n).glassEngine;
                ka5Var.g();
                break;
        }
    }

    @Override // h5d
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
        pa9 pa9Var = (pa9) this.c;
        if (pa9Var.A0 != null) {
            int currentItem = pa9Var.getCurrentItem();
            int k = pa9Var.A0.k(currentItem) + pa9Var.A0.j();
            if (currentItem != k) {
                pa9Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
