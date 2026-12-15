// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z7a {
    public final c8a a;
    public final c8a b;

    public z7a(c8a c8aVar, c8a c8aVar2) {
        this.a = c8aVar;
        this.b = c8aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z7a.class != obj.getClass()) {
            return false;
        }
        z7a z7aVar = (z7a) obj;
        return this.a.equals(z7aVar.a) && this.b.equals(z7aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        c8a c8aVar = this.a;
        sb.append(c8aVar);
        c8a c8aVar2 = this.b;
        if (c8aVar.equals(c8aVar2)) {
            str = "";
        } else {
            str = ", " + c8aVar2;
        }
        return o40.l(sb, str, "]");
    }
}
