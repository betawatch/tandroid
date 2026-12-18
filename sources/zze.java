// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zze extends q0f {
    public final int d;
    public final int e;

    public zze(byte[] bArr, int i, int i2) {
        super(bArr);
        q0f.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // q0f
    public final byte f(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(le9.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(y40.h(i, i2, "Index > length: ", ", "));
    }

    @Override // q0f
    public final byte g(int i) {
        return this.b[this.d + i];
    }

    @Override // q0f
    public final int j() {
        return this.d;
    }

    @Override // q0f
    public final int k() {
        return this.e;
    }

    @Override // q0f
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
