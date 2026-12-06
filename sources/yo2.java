// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yo2 extends gq5 {
    public final String b;
    public final String c;
    public final String d;

    public yo2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yo2.class != obj.getClass()) {
            return false;
        }
        yo2 yo2Var = (yo2) obj;
        return this.c.equals(yo2Var.c) && this.b.equals(yo2Var.b) && Objects.equals(this.d, yo2Var.d);
    }

    public final int hashCode() {
        int i = gu2.i(gu2.i(527, 31, this.b), 31, this.c);
        String str = this.d;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // gq5
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
