// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s8b b;

    public /* synthetic */ v7b(s8b s8bVar, byte b) {
        this.a = b;
        this.b = s8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s8b s8bVar = this.b;
        switch (b) {
            case 0:
                s8bVar.s = true;
                s8bVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                s8bVar.R = false;
                s8bVar.S = null;
                break;
        }
    }
}
