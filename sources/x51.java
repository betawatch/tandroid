// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class x51 extends z51 {
    public final int e;
    public final int f;

    public x51(byte[] bArr, int i, int i2) {
        super(bArr);
        z51.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // z51
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(nm9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(m00.h(i, i2, "Index > length: ", ", "));
    }

    @Override // z51
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // z51
    public final int l() {
        return this.e;
    }

    @Override // z51
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // z51
    public final int size() {
        return this.f;
    }
}
