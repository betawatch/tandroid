// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vjb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vjb(int i, int i2) {
        super(r0);
        String n;
        if (i == 0) {
            n = jg4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = jg4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = jg4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = jg4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                knb.c();
                throw null;
            }
            n = jg4.n(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vjb.class != obj.getClass()) {
            return false;
        }
        vjb vjbVar = (vjb) obj;
        return this.a == vjbVar.a && this.b == vjbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
