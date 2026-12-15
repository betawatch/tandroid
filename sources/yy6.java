// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yy6 {
    public String a;
    public Uri b;
    public final zy6 c = new zy6();
    public final cz6 d = new cz6();
    public final List e = Collections.EMPTY_LIST;
    public final zu5 f;
    public final long g;
    public final ez6 h;
    public hz6 i;

    public yy6() {
        xu5 xu5Var = zu5.b;
        this.f = ji9.e;
        this.h = new ez6();
        this.i = hz6.d;
        this.g = -9223372036854775807L;
    }

    public final lz6 a() {
        gz6 gz6Var;
        cz6 cz6Var = this.d;
        m7f.p(cz6Var.b == null || cz6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            gz6Var = new gz6(uri, null, cz6Var.a != null ? new dz6(cz6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            gz6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        zy6 zy6Var = this.c;
        zy6Var.getClass();
        bz6 bz6Var = new bz6(zy6Var);
        ez6 ez6Var = this.h;
        ez6Var.getClass();
        return new lz6(str2, bz6Var, gz6Var, new fz6(ez6Var), tz6.M, this.i);
    }
}
