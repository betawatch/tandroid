// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zma b;

    public /* synthetic */ xma(zma zmaVar, byte b) {
        this.a = b;
        this.b = zmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        zma zmaVar = this.b;
        switch (b) {
            case 0:
                zmaVar.post(new xma(zmaVar, b2));
                break;
            default:
                zmaVar.c0.N0 = true;
                zmaVar.I.clear();
                zmaVar.J.clear();
                zmaVar.K.clear();
                zmaVar.invalidate();
                break;
        }
    }
}
