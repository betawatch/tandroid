// default package

import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v4b {
    public final String a;
    public final String b;
    public final w4b c;

    public v4b(String str, String str2, w4b w4bVar) {
        this.a = str;
        this.b = str2;
        this.c = w4bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v4b)) {
            return false;
        }
        v4b v4bVar = (v4b) obj;
        return this.a.equals(v4bVar.a) && this.b.equals(v4bVar.b) && this.c.equals(v4bVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
