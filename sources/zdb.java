// default package

import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zdb {
    public final String a;
    public final String b;
    public final aeb c;

    public zdb(String str, String str2, aeb aebVar) {
        this.a = str;
        this.b = str2;
        this.c = aebVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zdb)) {
            return false;
        }
        zdb zdbVar = (zdb) obj;
        return this.a.equals(zdbVar.a) && this.b.equals(zdbVar.b) && this.c.equals(zdbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
