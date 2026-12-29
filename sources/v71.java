// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v71 extends la {
    public final o71 c;

    public v71(int i, o71 o71Var) {
        super(i, false);
        this.c = o71Var;
    }

    public final boolean equals(Object obj) {
        o71 o71Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || v71.class != obj.getClass()) {
            return false;
        }
        v71 v71Var = (v71) obj;
        if (this.a != v71Var.a) {
            return false;
        }
        o71 o71Var2 = this.c;
        return o71Var2 == null || (o71Var = v71Var.c) == null || o71Var2.a == o71Var.a;
    }
}
