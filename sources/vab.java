// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;
    public final /* synthetic */ zmc c;

    public /* synthetic */ vab(hdb hdbVar, zmc zmcVar, byte b) {
        this.a = b;
        this.b = hdbVar;
        this.c = zmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                wp7.w1(hdbVar.a).f4(zmcVar.updates, false);
                break;
            default:
                wp7.w1(hdbVar.a).f4(zmcVar.updates, false);
                break;
        }
    }
}
