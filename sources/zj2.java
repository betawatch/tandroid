// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zj2 implements aqc {
    public final /* synthetic */ byte a;
    public int b;
    public final /* synthetic */ View c;

    public /* synthetic */ zj2(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    @Override // aqc
    public final void a(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                xy8 xy8Var = (xy8) this.c;
                ProfileActivity profileActivity = xy8Var.n;
                int k = profileActivity.o0.E0.k(i);
                xy8Var.a(this.b != k);
                this.b = k;
                if (profileActivity.r0 != null) {
                    if (!profileActivity.T0.y()) {
                        xy8Var.c();
                        break;
                    } else {
                        ul.f3(new dk8(xy8Var, (byte) 19), 500L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // aqc
    public final void b(float f, int i, int i2) {
        t25 t25Var;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                if (i == ((g09) view).getCurrentItem() && f == 0.0f && this.b == 1) {
                    d();
                    break;
                }
                break;
            default:
                t25Var = ((e) ((xy8) view).n).glassEngine;
                t25Var.g();
                break;
        }
    }

    @Override // aqc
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
        g09 g09Var = (g09) this.c;
        if (g09Var.x0 != null) {
            int currentItem = g09Var.getCurrentItem();
            int k = g09Var.x0.k(currentItem) + g09Var.x0.j();
            if (currentItem != k) {
                g09Var.x(k, false);
            }
        }
    }

    private final void e(int i) {
    }

    private final void f(int i) {
    }
}
