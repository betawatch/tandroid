// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
