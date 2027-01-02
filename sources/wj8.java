// default package

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wj8 extends pj8 {
    public final n57 b;
    public final RadialProgress2 c;

    public wj8(n57 n57Var) {
        this.b = n57Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        dsb I0 = n57Var.I0();
        if (n57.k3(I0)) {
            qnc y = sc4.y(I0.thumbs, pm.M(22.0f), true, null, false);
            radialProgress2.h(sc4.y(I0.thumbs, pm.M(44.0f), true, y, true), y, I0, n57Var);
        } else {
            String u0 = n57.u0(I0, true);
            if (TextUtils.isEmpty(u0)) {
                radialProgress2.g(null, null, null);
            } else {
                radialProgress2.i(u0);
            }
        }
        radialProgress2.f(eve.Te, eve.Ue, eve.fd, eve.gd);
    }

    @Override // pj8
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.l(view);
        radialProgress2.d();
        radialProgress2.setIcon(0, false, false);
    }

    @Override // pj8
    public final void b() {
        super.b();
        this.c.e();
    }

    @Override // pj8
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.o(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}
