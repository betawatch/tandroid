// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z2a {
    public final c3a a;
    public final c3a b;

    public z2a(c3a c3aVar, c3a c3aVar2) {
        this.a = c3aVar;
        this.b = c3aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z2a.class != obj.getClass()) {
            return false;
        }
        z2a z2aVar = (z2a) obj;
        return this.a.equals(z2aVar.a) && this.b.equals(z2aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        c3a c3aVar = this.a;
        sb.append(c3aVar);
        c3a c3aVar2 = this.b;
        if (c3aVar.equals(c3aVar2)) {
            str = "";
        } else {
            str = ", " + c3aVar2;
        }
        return c50.k(sb, str, "]");
    }
}
