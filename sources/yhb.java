// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yhb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oib b;

    public /* synthetic */ yhb(oib oibVar, byte b) {
        this.a = b;
        this.b = oibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oib oibVar = this.b;
        switch (b) {
            case 0:
                oibVar.M1 = true;
                oibVar.A0(null);
                an.i3(new yhb(oibVar, (byte) 1), 240L);
                break;
            case 1:
                oibVar.dismiss();
                break;
            default:
                dib dibVar = oibVar.r1;
                dibVar.J = false;
                dibVar.invalidate();
                break;
        }
    }
}
