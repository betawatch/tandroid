// default package

import java.io.Serializable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vm4 {
    public long a;
    public Object b;
    public Serializable c;
    public Object d;

    public final void a(d26 d26Var, boolean z) {
        dd5 dd5Var = (dd5) this.d;
        if (((d26) this.c) != d26Var) {
            ul.r(dd5Var);
            this.c = d26Var;
            if (z) {
                ((ax9) this.b).a(d26Var);
            }
            if (d26Var == d26.b || d26Var == d26.c) {
                ul.f3(dd5Var, this.a);
            }
        }
    }
}
