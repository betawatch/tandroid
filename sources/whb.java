// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class whb extends IllegalStateException {
    public final byte a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public whb(int i, int i2) {
        super(r0);
        String o;
        if (i == 0) {
            o = se4.o(i2, "Player stuck buffering and not loading for ", " ms");
        } else if (i == 1) {
            o = se4.o(i2, "Player stuck buffering with no progress for ", " ms");
        } else if (i == 2) {
            o = se4.o(i2, "Player stuck playing with no progress for ", " ms");
        } else if (i == 3) {
            o = se4.o(i2, "Player stuck playing without ending for ", " ms");
        } else {
            if (i != 4) {
                llb.c();
                throw null;
            }
            o = se4.o(i2, "Player stuck suppressed for ", " ms");
        }
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || whb.class != obj.getClass()) {
            return false;
        }
        whb whbVar = (whb) obj;
        return this.a == whbVar.a && this.b == whbVar.b;
    }

    public final int hashCode() {
        return ((527 + this.a) * 31) + this.b;
    }
}
