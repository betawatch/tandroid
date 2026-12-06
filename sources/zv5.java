// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zv5 extends gq5 {
    public final String b;
    public final String c;
    public final String d;

    public zv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zv5.class != obj.getClass()) {
            return false;
        }
        zv5 zv5Var = (zv5) obj;
        return this.c.equals(zv5Var.c) && this.b.equals(zv5Var.b) && this.d.equals(zv5Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + gu2.i(gu2.i(527, 31, this.b), 31, this.c);
    }

    @Override // gq5
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
