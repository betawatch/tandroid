// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p8b b;

    public /* synthetic */ z7b(p8b p8bVar, byte b) {
        this.a = b;
        this.b = p8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p8b p8bVar = this.b;
        switch (b) {
            case 0:
                p8bVar.J1 = true;
                p8bVar.z0(null);
                bm.g3(new z7b(p8bVar, (byte) 1), 240L);
                break;
            case 1:
                p8bVar.dismiss();
                break;
            default:
                e8b e8bVar = p8bVar.o1;
                e8bVar.G = false;
                e8bVar.invalidate();
                break;
        }
    }
}
