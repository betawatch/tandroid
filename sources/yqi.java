// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yqi extends cri {
    @Override // cri
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(of4.q(i, "Index > length: ", ", 47"));
    }

    @Override // cri
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // cri
    public final int h() {
        return 47;
    }
}
