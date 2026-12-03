// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                k11.u(ghaVar.getParentActivity(), pf6.M0(2131752111, null));
                break;
            default:
                ghaVar.c.g3.O(true);
                break;
        }
    }
}
