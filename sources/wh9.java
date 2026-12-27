// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class wh9 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final vh9 c;
    public static final vh9 d;
    public static final vh9 e;
    public static final vh9 f;
    public static final vh9 g;
    public static final vh9 h;
    public static final vh9 i;
    public static final vh9 j;
    public static final vh9 k;
    public static final vh9 l;
    public static final vh9 m;
    public static final vh9 n;
    public static final vh9 o;
    public static final vh9 p;
    public static final vh9 q;
    public static final vh9 r;
    public static final vh9 s;
    public static final vh9 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = xh9.j(new DecelerateInterpolator(), 0, q28.P3, q28.P3, false);
        d = xh9.j(linearInterpolator, 0, q28.P3, q28.P3, false);
        e = xh9.j(new DecelerateInterpolator(), q28.w3, q28.P3, q28.P3, false);
        f = xh9.j(new c93(0.7f, -0.6f, 0.4f, 1.0f), 0, q28.d3, 560, false);
        g = xh9.j(new c93(0.7f, -0.6f, 0.4f, 1.0f), q28.d3, 400, 560, true);
        h = xh9.j(new DecelerateInterpolator(), 0, q28.f2, 560, false);
        i = xh9.j(new DecelerateInterpolator(), q28.n3, 425, 560, false);
        c93 c93Var = c93.h;
        j = xh9.j(c93Var, 0, q28.q5, 560, false);
        k = xh9.j(c93Var, 40, q28.q5, 560, false);
        l = xh9.j(new DecelerateInterpolator(), 0, q28.Y3, 560, false);
        m = xh9.j(c93Var, 0, 460, 560, false);
        n = xh9.j(c93Var, 0, q28.v5, 560, false);
        o = xh9.j(new DecelerateInterpolator(), q28.f2, q28.Y3, 560, false);
        p = xh9.j(new DecelerateInterpolator(), q28.d3, 480, 560, false);
        q = xh9.j(c93Var, 60, q28.q5, 560, false);
        r = xh9.j(c93Var, 90, 380, 560, false);
        s = xh9.j(c93Var, q28.u1, 440, 560, false);
        t = xh9.j(new DecelerateInterpolator(), q28.d3, 460, 560, false);
    }
}
