// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vme extends mne {
    public final int d;
    public final int e;

    public vme(byte[] bArr, int i, int i2) {
        super(bArr);
        mne.n(i, i + i2, bArr.length);
        this.d = i;
        this.e = i2;
    }

    @Override // mne
    public final byte h(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.b[this.d + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(io9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(a10.h(i, i2, "Index > length: ", ", "));
    }

    @Override // mne
    public final byte i(int i) {
        return this.b[this.d + i];
    }

    @Override // mne
    public final int j() {
        return this.d;
    }

    @Override // mne
    public final int k() {
        return this.e;
    }

    @Override // mne
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.b, this.d, bArr, 0, i);
    }
}
