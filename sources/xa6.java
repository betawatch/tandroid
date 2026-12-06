// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xa6 {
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
            String a = a74.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? a74.a(sb.toString()) : null;
            String str = this.e;
            wa6 wa6Var = new wa6();
            wa6Var.g = str;
            wa6Var.h = a;
            wa6Var.i = a2;
            this.c.add(wa6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
