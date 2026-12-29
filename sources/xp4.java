// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xle b;

    public /* synthetic */ xp4(xle xleVar, byte b) {
        this.a = b;
        this.b = xleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xle xleVar = this.b;
        switch (b) {
            case 0:
                ex7.e().k(ex7.C4, xleVar, Boolean.TRUE, null, -1);
                break;
            default:
                xleVar.r();
                break;
        }
    }
}
