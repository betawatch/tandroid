// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            n = en4.n(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            n = en4.n(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            n = en4.n(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            n = en4.n(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                knb.c();
                throw null;
            }
            n = en4.n(i2, "Player stuck suppressed for ", " ms");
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
