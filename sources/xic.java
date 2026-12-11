// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xic extends jr5 {
    public final String b;
    public final String c;

    public xic(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xic.class != obj.getClass()) {
            return false;
        }
        xic xicVar = (xic) obj;
        return this.a.equals(xicVar.a) && Objects.equals(this.b, xicVar.b) && this.c.equals(xicVar.c);
    }

    public final int hashCode() {
        int i = ku2.i(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // jr5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
