// default package

import j$.util.Objects;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xfc extends wo5 {
    public final String b;
    public final String c;

    public xfc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xfc.class != obj.getClass()) {
            return false;
        }
        xfc xfcVar = (xfc) obj;
        return this.a.equals(xfcVar.a) && Objects.equals(this.b, xfcVar.b) && this.c.equals(xfcVar.c);
    }

    public final int hashCode() {
        int j = et2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // wo5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
