// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x61 extends z61 {
    public final int e;
    public final int f;

    public x61(byte[] bArr, int i, int i2) {
        super(bArr);
        z61.i(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // z61
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ms9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
    }

    @Override // z61
    public final void k(int i, byte[] bArr) {
        System.arraycopy(this.b, this.e, bArr, 0, i);
    }

    @Override // z61
    public final int l() {
        return this.e;
    }

    @Override // z61
    public final byte m(int i) {
        return this.b[this.e + i];
    }

    @Override // z61
    public final int size() {
        return this.f;
    }
}
