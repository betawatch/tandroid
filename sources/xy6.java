// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xy6 {
    public String a;
    public Uri b;
    public final yy6 c = new yy6();
    public final bz6 d = new bz6();
    public final List e = Collections.EMPTY_LIST;
    public final yu5 f;
    public final long g;
    public final dz6 h;
    public gz6 i;

    public xy6() {
        wu5 wu5Var = yu5.b;
        this.f = ii9.e;
        this.h = new dz6();
        this.i = gz6.d;
        this.g = -9223372036854775807L;
    }

    public final kz6 a() {
        fz6 fz6Var;
        bz6 bz6Var = this.d;
        k7f.p(bz6Var.b == null || bz6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            fz6Var = new fz6(uri, null, bz6Var.a != null ? new cz6(bz6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            fz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        yy6 yy6Var = this.c;
        yy6Var.getClass();
        az6 az6Var = new az6(yy6Var);
        dz6 dz6Var = this.h;
        dz6Var.getClass();
        return new kz6(str2, az6Var, fz6Var, new ez6(dz6Var), sz6.M, this.i);
    }
}
