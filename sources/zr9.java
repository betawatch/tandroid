// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zr9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm8 b;

    public /* synthetic */ zr9(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                ((cu9) wm8Var.b).i.post(new st9(wm8Var, exc, (byte) 0));
                break;
            default:
                ((cu9) wm8Var.b).i.post(new st9(wm8Var, exc, (byte) 1));
                break;
        }
    }
}
