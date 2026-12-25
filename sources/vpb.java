// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpb b;

    public /* synthetic */ vpb(wpb wpbVar, byte b) {
        this.a = b;
        this.b = wpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wpb wpbVar = this.b;
        switch (b) {
            case 0:
                xpb xpbVar = wpbVar.v;
                xpbVar.s = 0;
                xpbVar.requestLayout();
                ypb ypbVar = xpbVar.O;
                ypbVar.L(ypbVar.getWidth(), ypbVar.getHeight());
                ypbVar.requestLayout();
                break;
            case 1:
                xpb xpbVar2 = wpbVar.v;
                xpbVar2.s = 0;
                xpbVar2.requestLayout();
                ypb ypbVar2 = xpbVar2.O;
                ypbVar2.L(ypbVar2.getWidth(), ypbVar2.getHeight());
                ypbVar2.requestLayout();
                break;
            case 2:
                wpbVar.v.post(new vpb(wpbVar, (byte) 3));
                break;
            default:
                wpbVar.v.y = true;
                break;
        }
    }
}
