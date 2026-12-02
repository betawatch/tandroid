// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg implements bv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ wg(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // bv7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? pf6.M0(2131753834, null) : i2 < 10080 ? pf6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? pf6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? pf6.G(i2 / 44640, "Months", new Object[0]) : pf6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? pf6.M0(2131748050, null) : i3 < 60 ? pf6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? pf6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? pf6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? pf6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? pf6.G(i3 / 44640, "Months", new Object[0]) : pf6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
