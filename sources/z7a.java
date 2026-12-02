// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e8a b;

    public /* synthetic */ z7a(e8a e8aVar, byte b) {
        this.a = b;
        this.b = e8aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                e8aVar.Y0(true);
                break;
            case 1:
                e8aVar.d1(true, false);
                break;
            case 2:
                e8aVar.T0();
                break;
            case 3:
                e8aVar.d1(true, false);
                break;
            case 4:
                e8aVar.d1(true, false);
                break;
            case 5:
                e8aVar.d1(true, false);
                break;
            case 6:
                e8aVar.V1.clear();
                e8aVar.W1.clear();
                e8aVar.dismiss();
                break;
            default:
                e8aVar.dismiss();
                break;
        }
    }
}
