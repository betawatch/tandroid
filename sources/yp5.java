// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yp5 extends ym6 {
    public final /* synthetic */ byte g;
    public final String h;
    public final String i;

    public /* synthetic */ yp5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override // ym6
    public final void a(bxd bxdVar) {
        switch (this.g) {
            case 0:
                bxdVar.i(this);
                break;
            default:
                bxdVar.s(this);
                break;
        }
    }

    @Override // ym6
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
