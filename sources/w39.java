// default package

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class w39 {
    public static final DecelerateInterpolator a = new DecelerateInterpolator();
    public static final LinearInterpolator b;
    public static final v39 c;
    public static final v39 d;
    public static final v39 e;
    public static final v39 f;
    public static final v39 g;
    public static final v39 h;
    public static final v39 i;
    public static final v39 j;
    public static final v39 k;
    public static final v39 l;
    public static final v39 m;
    public static final v39 n;
    public static final v39 o;
    public static final v39 p;
    public static final v39 q;
    public static final v39 r;
    public static final v39 s;
    public static final v39 t;

    static {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        b = linearInterpolator;
        c = x39.j(new DecelerateInterpolator(), 0, op7.O3, op7.O3, false);
        d = x39.j(linearInterpolator, 0, op7.O3, op7.O3, false);
        e = x39.j(new DecelerateInterpolator(), op7.w3, op7.O3, op7.O3, false);
        f = x39.j(new r53(0.7f, -0.6f, 0.4f, 1.0f), 0, op7.d3, 560, false);
        g = x39.j(new r53(0.7f, -0.6f, 0.4f, 1.0f), op7.d3, 400, 560, true);
        h = x39.j(new DecelerateInterpolator(), 0, op7.f2, 560, false);
        i = x39.j(new DecelerateInterpolator(), 210, 425, 560, false);
        r53 r53Var = r53.h;
        j = x39.j(r53Var, 0, op7.q5, 560, false);
        k = x39.j(r53Var, 40, op7.q5, 560, false);
        l = x39.j(new DecelerateInterpolator(), 0, op7.Y3, 560, false);
        m = x39.j(r53Var, 0, 460, 560, false);
        n = x39.j(r53Var, 0, op7.v5, 560, false);
        o = x39.j(new DecelerateInterpolator(), op7.f2, op7.Y3, 560, false);
        p = x39.j(new DecelerateInterpolator(), op7.d3, 480, 560, false);
        q = x39.j(r53Var, 60, op7.q5, 560, false);
        r = x39.j(r53Var, 90, 380, 560, false);
        s = x39.j(r53Var, op7.u1, 440, 560, false);
        t = x39.j(new DecelerateInterpolator(), op7.d3, 460, 560, false);
    }
}
