// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4b b;

    public /* synthetic */ x4b(z4b z4bVar, byte b) {
        this.a = b;
        this.b = z4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z4b z4bVar = this.b;
        switch (b) {
            case 0:
                z4bVar.X0 = false;
                if (!z4bVar.a1 && z4bVar.Y0) {
                    z4bVar.y(true);
                    break;
                }
                break;
            case 1:
                z4bVar.X0 = false;
                break;
            case 2:
                z4bVar.a1 = false;
                if (!z4bVar.X0 && z4bVar.Y0) {
                    z4bVar.y(true);
                    break;
                }
                break;
            default:
                z4bVar.a1 = false;
                break;
        }
    }
}
