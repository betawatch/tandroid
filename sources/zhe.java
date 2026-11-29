// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zhe extends qie {
    public final int d;
    public final int e;

    public zhe(byte[] bArr, int i, int i2) {
        super(bArr);
        qie.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // qie
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mk9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(b10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // qie
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // qie
    public final int j() {
        return this.d;
    }

    @Override // qie
    public final int k() {
        return this.e;
    }

    @Override // qie
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
