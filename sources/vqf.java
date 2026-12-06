// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vqf extends zqf {
    @Override // zqf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(to9.k(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(xg4.n(i, "Index > length: ", ", 47"));
    }

    @Override // zqf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // zqf
    public final int j() {
        return 47;
    }
}
