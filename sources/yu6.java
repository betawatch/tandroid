// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yu6 {
    public String a;
    public Uri b;
    public final zu6 c = new zu6();
    public final cv6 d = new cv6();
    public final List e = Collections.EMPTY_LIST;
    public final sq5 f;
    public final long g;
    public final ev6 h;
    public hv6 i;

    public yu6() {
        qq5 qq5Var = sq5.b;
        this.f = yc9.e;
        this.h = new ev6();
        this.i = hv6.d;
        this.g = -9223372036854775807L;
    }

    public final lv6 a() {
        gv6 gv6Var;
        cv6 cv6Var = this.d;
        u0f.p(cv6Var.b == null || cv6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            gv6Var = new gv6(uri, null, cv6Var.a != null ? new dv6(cv6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            gv6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        zu6 zu6Var = this.c;
        zu6Var.getClass();
        bv6 bv6Var = new bv6(zu6Var);
        ev6 ev6Var = this.h;
        ev6Var.getClass();
        return new lv6(str2, bv6Var, gv6Var, new fv6(ev6Var), tv6.M, this.i);
    }
}
