// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wt6 {
    public String a;
    public Uri b;
    public final xt6 c = new xt6();
    public final au6 d = new au6();
    public final List e = Collections.EMPTY_LIST;
    public final op5 f;
    public final long g;
    public final cu6 h;
    public fu6 i;

    public wt6() {
        mp5 mp5Var = op5.b;
        this.f = rb9.e;
        this.h = new cu6();
        this.i = fu6.d;
        this.g = -9223372036854775807L;
    }

    public final ju6 a() {
        eu6 eu6Var;
        au6 au6Var = this.d;
        yye.p(au6Var.b == null || au6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            eu6Var = new eu6(uri, null, au6Var.a != null ? new bu6(au6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            eu6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        xt6 xt6Var = this.c;
        xt6Var.getClass();
        zt6 zt6Var = new zt6(xt6Var);
        cu6 cu6Var = this.h;
        cu6Var.getClass();
        return new ju6(str2, zt6Var, eu6Var, new du6(cu6Var), ru6.M, this.i);
    }
}
