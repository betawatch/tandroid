// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yi extends pw7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(Context context, hvb hvbVar, int[] iArr) {
        super(context, hvbVar);
        this.z0 = iArr;
    }

    @Override // pw7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? ag6.M0(2131753834, null) : i2 < 10080 ? ag6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ag6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? ag6.G(i2 / 10080, "Months", new Object[0]) : ag6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
