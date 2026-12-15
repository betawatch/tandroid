// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zkc extends hs5 {
    public final String b;
    public final String c;

    public zkc(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zkc.class != obj.getClass()) {
            return false;
        }
        zkc zkcVar = (zkc) obj;
        return this.a.equals(zkcVar.a) && Objects.equals(this.b, zkcVar.b) && this.c.equals(zkcVar.c);
    }

    public final int hashCode() {
        int h = zu2.h(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((h + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // hs5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
