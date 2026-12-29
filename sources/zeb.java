// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class zeb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ zeb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.s = true;
                xfbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                xfbVar.R = false;
                xfbVar.S = null;
                break;
        }
    }
}
