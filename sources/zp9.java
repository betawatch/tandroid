// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et8 b;

    public /* synthetic */ zp9(et8 et8Var, byte b) {
        this.a = b;
        this.b = et8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        et8 et8Var = this.b;
        switch (b) {
            case 0:
                ((bs9) et8Var.b).i.post(new rr9(et8Var, exc, (byte) 0));
                break;
            default:
                ((bs9) et8Var.b).i.post(new rr9(et8Var, exc, (byte) 1));
                break;
        }
    }
}
