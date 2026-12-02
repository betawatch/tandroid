// default package

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class vv6 {
    public String a;
    public Uri b;
    public final wv6 c = new wv6();
    public final zv6 d = new zv6();
    public final List e = Collections.EMPTY_LIST;
    public final or5 f;
    public final long g;
    public final bw6 h;
    public ew6 i;

    public vv6() {
        mr5 mr5Var = or5.b;
        this.f = de9.e;
        this.h = new bw6();
        this.i = ew6.d;
        this.g = -9223372036854775807L;
    }

    public final iw6 a() {
        dw6 dw6Var;
        zv6 zv6Var = this.d;
        y1f.p(zv6Var.b == null || zv6Var.a != null);
        Uri uri = this.b;
        if (uri != null) {
            dw6Var = new dw6(uri, null, zv6Var.a != null ? new aw6(zv6Var) : null, null, this.e, null, this.f, this.g);
        } else {
            dw6Var = null;
        }
        String str = this.a;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        wv6 wv6Var = this.c;
        wv6Var.getClass();
        yv6 yv6Var = new yv6(wv6Var);
        bw6 bw6Var = this.h;
        bw6Var.getClass();
        return new iw6(str2, yv6Var, dw6Var, new cw6(bw6Var), qw6.M, this.i);
    }
}
