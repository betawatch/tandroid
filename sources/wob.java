// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ upb b;

    public /* synthetic */ wob(upb upbVar, byte b) {
        this.a = b;
        this.b = upbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        upb upbVar = this.b;
        switch (b) {
            case 0:
                upbVar.s = true;
                upbVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                upbVar.R = false;
                upbVar.S = null;
                break;
        }
    }
}
