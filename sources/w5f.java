// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w5f extends ks5 {
    public final String b;
    public final String c;

    public w5f(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w5f.class != obj.getClass()) {
            return false;
        }
        w5f w5fVar = (w5f) obj;
        return this.a.equals(w5fVar.a) && Objects.equals(this.b, w5fVar.b) && this.c.equals(w5fVar.c);
    }

    public final int hashCode() {
        int k = du2.k(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((k + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // ks5
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
