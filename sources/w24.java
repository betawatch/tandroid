// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w24 extends qa6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // qa6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // qa6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // qa6
    public final int p() {
        return -1;
    }
}
