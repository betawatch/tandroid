// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zp5 extends zm6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ zp5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // zm6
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

    @Override // zm6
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
