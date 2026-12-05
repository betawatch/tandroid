// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements lw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ xg(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // lw7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? ag6.M0(2131753834, null) : i2 < 10080 ? ag6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ag6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ag6.G(i2 / 44640, "Months", new Object[0]) : ag6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? ag6.M0(2131748050, null) : i3 < 60 ? ag6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? ag6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? ag6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? ag6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? ag6.G(i3 / 44640, "Months", new Object[0]) : ag6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
