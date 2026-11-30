// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ymf extends cnf {
    @Override // cnf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(jl9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(se4.o(i, "Index > length: ", ", 47"));
    }

    @Override // cnf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // cnf
    public final int j() {
        return 47;
    }
}
