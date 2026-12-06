// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class v54 {
    public final String a;

    public v54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            i8d.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v54)) {
            return false;
        }
        return this.a.equals(((v54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return f10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
