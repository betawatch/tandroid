// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgb b;
    public final /* synthetic */ long c;

    public /* synthetic */ vgb(wgb wgbVar, long j, byte b) {
        this.a = b;
        this.b = wgbVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wgb wgbVar = this.b;
        switch (b) {
            case 0:
                wgbVar.q.c0(wgbVar.b, wgbVar.c, this.c, true, true, wgbVar.n);
                break;
            default:
                wgbVar.q.c0(wgbVar.b, wgbVar.c, this.c, true, true, wgbVar.n);
                break;
        }
    }
}
