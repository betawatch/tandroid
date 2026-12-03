// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
