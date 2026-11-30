// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y04 extends f76 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(Context context, int i) {
        super(context);
        this.r = i;
    }

    @Override // f76
    public final int i(int i, int i2, int i3, int i4, int i5) {
        return super.i(i, i2, i3, i4, i5) + this.r;
    }

    @Override // f76
    public final int m(int i) {
        return super.m(i) << 4;
    }

    @Override // f76
    public final int p() {
        return -1;
    }
}
