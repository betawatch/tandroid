// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wlb {
    public final String a;
    public final String b;
    public final xlb c;

    public wlb(String str, String str2, xlb xlbVar) {
        this.a = str;
        this.b = str2;
        this.c = xlbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wlb)) {
            return false;
        }
        wlb wlbVar = (wlb) obj;
        return this.a.equals(wlbVar.a) && this.b.equals(wlbVar.b) && this.c.equals(wlbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
