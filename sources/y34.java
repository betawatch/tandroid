// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y34 extends yb6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y34(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // yb6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // yb6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // yb6
    public final int p() {
        return -1;
    }
}
