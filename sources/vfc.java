// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vfc extends xo5 {
    public final String b;
    public final String c;

    public vfc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vfc.class != obj.getClass()) {
            return false;
        }
        vfc vfcVar = (vfc) obj;
        return this.a.equals(vfcVar.a) && Objects.equals(this.b, vfcVar.b) && this.c.equals(vfcVar.c);
    }

    public final int hashCode() {
        int j = et2.j(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((j + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // xo5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
