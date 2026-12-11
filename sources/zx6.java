// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zx6 {
    public String a;
    public Uri b;
    public final ay6 c = new ay6();
    public final dy6 d = new dy6();
    public final List e = Collections.EMPTY_LIST;
    public final bu5 f;
    public final long g;
    public final fy6 h;
    public iy6 i;

    public zx6() {
        zt5 zt5Var = bu5.b;
        this.f = dh9.e;
        this.h = new fy6();
        this.i = iy6.d;
        this.g = -9223372036854775807L;
    }

    public final my6 a() {
        hy6 hy6Var;
        dy6 dy6Var = this.d;
        g5f.p(dy6Var.b == null || dy6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            hy6Var = new hy6(uri, null, dy6Var.a != null ? new ey6(dy6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            hy6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ay6 ay6Var = this.c;
        ay6Var.getClass();
        cy6 cy6Var = new cy6(ay6Var);
        fy6 fy6Var = this.h;
        fy6Var.getClass();
        return new my6(str2, cy6Var, hy6Var, new gy6(fy6Var), uy6.M, this.i);
    }
}
