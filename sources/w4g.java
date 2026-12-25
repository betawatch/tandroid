// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w4g extends a5g {
    @Override // a5g
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(bxb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(pl4.p(i, "Index > length: ", ", 47"));
    }

    @Override // a5g
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // a5g
    public final int h() {
        return 47;
    }
}
