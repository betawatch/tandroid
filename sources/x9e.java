// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x9e extends sae {
    public final int d;

    public x9e(int i, byte[] bArr) {
        super(bArr);
        sae.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // sae
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(qs9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // sae
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // sae
    public final int j() {
        return this.d;
    }
}
