// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class z59 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final y59 c;
    public static final y59 d;
    public static final y59 e;
    public static final y59 f;
    public static final y59 g;
    public static final y59 h;
    public static final y59 i;
    public static final y59 j;
    public static final y59 k;
    public static final y59 l;
    public static final y59 m;
    public static final y59 n;
    public static final y59 o;
    public static final y59 p;
    public static final y59 q;
    public static final y59 r;
    public static final y59 s;
    public static final y59 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = a69.j(new DecelerateInterpolator(), 0, or7.O3, or7.O3, false);
        d = a69.j(linearInterpolator, 0, or7.O3, or7.O3, false);
        e = a69.j(new DecelerateInterpolator(), or7.w3, or7.O3, or7.O3, false);
        f = a69.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 0, or7.d3, 560, false);
        g = a69.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), or7.d3, 400, 560, true);
        h = a69.j(new DecelerateInterpolator(), 0, or7.f2, 560, false);
        i = a69.j(new DecelerateInterpolator(), 210, 425, 560, false);
        q53 q53Var = q53.h;
        j = a69.j(q53Var, 0, or7.q5, 560, false);
        k = a69.j(q53Var, 40, or7.q5, 560, false);
        l = a69.j(new DecelerateInterpolator(), 0, or7.Y3, 560, false);
        m = a69.j(q53Var, 0, 460, 560, false);
        n = a69.j(q53Var, 0, or7.v5, 560, false);
        o = a69.j(new DecelerateInterpolator(), or7.f2, or7.Y3, 560, false);
        p = a69.j(new DecelerateInterpolator(), or7.d3, 480, 560, false);
        q = a69.j(q53Var, 60, or7.q5, 560, false);
        r = a69.j(q53Var, 90, 380, 560, false);
        s = a69.j(q53Var, or7.u1, 440, 560, false);
        t = a69.j(new DecelerateInterpolator(), or7.d3, 460, 560, false);
    }
}
