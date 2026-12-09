// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class z54 {
    public final String a;

    public z54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            c9d.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z54)) {
            return false;
        }
        return this.a.equals(((z54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return k10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
