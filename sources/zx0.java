// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;

    public /* synthetic */ zx0(kra kraVar, byte b) {
        this.a = b;
        this.b = kraVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.a(true);
                break;
            case 1:
                kraVar.a(true);
                break;
            case 2:
                if (!kraVar.I && kraVar.W) {
                    kraVar.c();
                    break;
                }
                break;
            default:
                kraVar.a(true);
                break;
        }
    }
}
