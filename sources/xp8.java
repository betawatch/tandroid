// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgf b;

    public /* synthetic */ xp8(wgf wgfVar, byte b) {
        this.a = b;
        this.b = wgfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wgf wgfVar = this.b;
        switch (b) {
            case 0:
                wgfVar.E0();
                break;
            case 1:
                wgfVar.p0();
                break;
            default:
                wgfVar.onFirstFrameRendered();
                break;
        }
    }
}
