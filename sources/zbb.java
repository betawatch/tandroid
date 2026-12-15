// default package

import j$.util.Objects;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zbb {
    public final String a;
    public final String b;
    public final acb c;

    public zbb(String str, String str2, acb acbVar) {
        this.a = str;
        this.b = str2;
        this.c = acbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zbb)) {
            return false;
        }
        zbb zbbVar = (zbb) obj;
        return this.a.equals(zbbVar.a) && this.b.equals(zbbVar.b) && this.c.equals(zbbVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
