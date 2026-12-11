// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class x54 {
    public final String a;

    public x54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            t8d.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x54)) {
            return false;
        }
        return this.a.equals(((x54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return j10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
