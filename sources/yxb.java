// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yxb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yxb(int i, int i2) {
        super(r0);
        String p;
        if (i == 0) {
            p = rl4.p(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            p = rl4.p(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            p = rl4.p(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            p = rl4.p(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                w5c.e();
                throw null;
            }
            p = rl4.p(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yxb.class != obj.getClass()) {
            return false;
        }
        yxb yxbVar = (yxb) obj;
        return this.a == yxbVar.a && this.b == yxbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
