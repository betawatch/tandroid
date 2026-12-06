// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w9b {
    public final String a;
    public final String b;
    public final x9b c;

    public w9b(String str, String str2, x9b x9bVar) {
        this.a = str;
        this.b = str2;
        this.c = x9bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w9b)) {
            return false;
        }
        w9b w9bVar = (w9b) obj;
        return this.a.equals(w9bVar.a) && this.b.equals(w9bVar.b) && this.c.equals(w9bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
