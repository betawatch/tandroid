// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wi extends kt7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi(Context context, trb trbVar, int[] iArr) {
        super(context, trbVar);
        this.z0 = iArr;
    }

    @Override // kt7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? xd6.M0(2131748053, null) : i2 < 60 ? xd6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? xd6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? xd6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? xd6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? xd6.G(i2 / 44640, "Months", new Object[0]) : xd6.G(i2 / 525600, "Years", new Object[0]);
    }
}
