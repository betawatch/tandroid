// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y24 extends sa6 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y24(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // sa6
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // sa6
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // sa6
    public final int p() {
        return -1;
    }
}
