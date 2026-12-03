// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gha b;

    public /* synthetic */ vga(gha ghaVar, byte b) {
        this.a = b;
        this.b = ghaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gha ghaVar = this.b;
        switch (b) {
            case 0:
                ghaVar.c0();
                break;
            case 1:
                l11.u(ghaVar.getParentActivity(), qf6.M0(2131752111, null));
                break;
            default:
                ghaVar.c.g3.O(true);
                break;
        }
    }
}
