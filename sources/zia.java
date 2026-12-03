// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zia extends kp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ yja d;

    public /* synthetic */ zia(yja yjaVar, byte b) {
        this.c = b;
        this.d = yjaVar;
    }

    @Override // kp
    public final int i(int i) {
        byte b = this.c;
        yja yjaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return yjaVar.y1.J;
                }
                return 1;
            case 1:
                vja vjaVar = yjaVar.D1;
                return (i == vjaVar.x || i == vjaVar.y || i == vjaVar.E || i == vjaVar.G || vjaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return yjaVar.z1.J;
                }
                return 1;
        }
    }
}
