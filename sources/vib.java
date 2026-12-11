// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;

    public /* synthetic */ vib(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.j0(false);
                bkbVar.f2 = null;
                break;
            default:
                bkbVar.T();
                break;
        }
    }
}
