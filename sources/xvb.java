// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xvb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xvb(int i, int i2) {
        super(r0);
        String p;
        if (i == 0) {
            p = nk4.p(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            p = nk4.p(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            p = nk4.p(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            p = nk4.p(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                wzb.a();
                throw null;
            }
            p = nk4.p(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xvb.class != obj.getClass()) {
            return false;
        }
        xvb xvbVar = (xvb) obj;
        return this.a == xvbVar.a && this.b == xvbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
