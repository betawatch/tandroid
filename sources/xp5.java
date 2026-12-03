// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xp5 extends xm6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ xp5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // xm6
    public final void a(axd axdVar) {
        switch (this.g) {
            case 0:
                axdVar.i(this);
                break;
            default:
                axdVar.s(this);
                break;
        }
    }

    @Override // xm6
    public final String f() {
        byte b = this.g;
        String str = this.i;
        String str2 = this.h;
        switch (b) {
            case 0:
                return "destination=" + str2 + ", title=" + str;
            default:
                return "destination=" + str2 + ", title=" + str;
        }
    }
}
