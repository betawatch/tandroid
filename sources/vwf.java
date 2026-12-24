// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class vwf extends zwf {
    @Override // zwf
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nu9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ho4.n(i, "Index > length: ", ", 47"));
    }

    @Override // zwf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // zwf
    public final int j() {
        return 47;
    }
}
