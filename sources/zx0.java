// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
