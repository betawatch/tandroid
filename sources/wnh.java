// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wnh extends aoh {
    @Override // aoh
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(uwb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(jl4.p(i, "Index > length: ", ", 47"));
    }

    @Override // aoh
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // aoh
    public final int h() {
        return 47;
    }
}
