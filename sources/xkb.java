// default package

import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xkb {
    public final String a;
    public final String b;
    public final ykb c;

    public xkb(String str, String str2, ykb ykbVar) {
        this.a = str;
        this.b = str2;
        this.c = ykbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xkb)) {
            return false;
        }
        xkb xkbVar = (xkb) obj;
        return this.a.equals(xkbVar.a) && this.b.equals(xkbVar.b) && this.c.equals(xkbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
