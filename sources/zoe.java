// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zoe extends sqe {
    public final int e;
    public final int f;

    public zoe(byte[] bArr, int i, int i2) {
        super(bArr);
        sqe.l(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // sqe
    public final byte h(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.e + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // sqe
    public final int i() {
        return this.f;
    }

    @Override // sqe
    public final byte k(int i) {
        return this.b[this.e + i];
    }

    @Override // sqe
    public final int m() {
        return this.e;
    }
}
