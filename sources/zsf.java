// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zsf extends dtf {
    @Override // dtf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ms9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(go4.n(i, "Index > length: ", ", 47"));
    }

    @Override // dtf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // dtf
    public final int j() {
        return 47;
    }
}
