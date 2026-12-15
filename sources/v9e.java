// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v9e extends qae {
    public final int d;

    public v9e(int i, byte[] bArr) {
        super(bArr);
        qae.k(0, i, bArr.length);
        this.d = i;
    }

    @Override // qae
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ps9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // qae
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // qae
    public final int j() {
        return this.d;
    }
}
