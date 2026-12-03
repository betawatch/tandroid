// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z7b {
    public final String a;
    public final String b;
    public final a8b c;

    public z7b(String str, String str2, a8b a8bVar) {
        this.a = str;
        this.b = str2;
        this.c = a8bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7b)) {
            return false;
        }
        z7b z7bVar = (z7b) obj;
        return this.a.equals(z7bVar.a) && this.b.equals(z7bVar.b) && this.c.equals(z7bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
