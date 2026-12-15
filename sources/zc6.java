// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zc6 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        if (this.i) {
            String a = t74.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? t74.a(sb.toString()) : null;
            String str = this.e;
            yc6 yc6Var = new yc6();
            yc6Var.g = str;
            yc6Var.h = a;
            yc6Var.i = a2;
            this.c.add(yc6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
