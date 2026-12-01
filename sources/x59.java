// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class x59 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final w59 c;
    public static final w59 d;
    public static final w59 e;
    public static final w59 f;
    public static final w59 g;
    public static final w59 h;
    public static final w59 i;
    public static final w59 j;
    public static final w59 k;
    public static final w59 l;
    public static final w59 m;
    public static final w59 n;
    public static final w59 o;
    public static final w59 p;
    public static final w59 q;
    public static final w59 r;
    public static final w59 s;
    public static final w59 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = y59.j(new DecelerateInterpolator(), 0, nr7.O3, nr7.O3, false);
        d = y59.j(linearInterpolator, 0, nr7.O3, nr7.O3, false);
        e = y59.j(new DecelerateInterpolator(), nr7.w3, nr7.O3, nr7.O3, false);
        f = y59.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), 0, nr7.d3, 560, false);
        g = y59.j(new q53(0.7f, -0.6f, 0.4f, 1.0f), nr7.d3, 400, 560, true);
        h = y59.j(new DecelerateInterpolator(), 0, nr7.f2, 560, false);
        i = y59.j(new DecelerateInterpolator(), 210, 425, 560, false);
        q53 q53Var = q53.h;
        j = y59.j(q53Var, 0, nr7.q5, 560, false);
        k = y59.j(q53Var, 40, nr7.q5, 560, false);
        l = y59.j(new DecelerateInterpolator(), 0, nr7.Y3, 560, false);
        m = y59.j(q53Var, 0, 460, 560, false);
        n = y59.j(q53Var, 0, nr7.v5, 560, false);
        o = y59.j(new DecelerateInterpolator(), nr7.f2, nr7.Y3, 560, false);
        p = y59.j(new DecelerateInterpolator(), nr7.d3, 480, 560, false);
        q = y59.j(q53Var, 60, nr7.q5, 560, false);
        r = y59.j(q53Var, 90, 380, 560, false);
        s = y59.j(q53Var, nr7.u1, 440, 560, false);
        t = y59.j(new DecelerateInterpolator(), nr7.d3, 460, 560, false);
    }
}
