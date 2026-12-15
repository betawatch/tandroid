// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z9e extends uae {
    public final int d;

    public z9e(int i, byte[] bArr) {
        super(bArr);
        uae.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // uae
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ss9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // uae
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // uae
    public final int j() {
        return this.d;
    }
}
