// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fka b;

    public /* synthetic */ zja(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                fkaVar.Z0(true);
                break;
            case 1:
                fkaVar.e1(true, false);
                break;
            case 2:
                fkaVar.U0();
                break;
            case 3:
                fkaVar.e1(true, false);
                break;
            case 4:
                fkaVar.e1(true, false);
                break;
            case 5:
                fkaVar.e1(true, false);
                break;
            case 6:
                fkaVar.Y1.clear();
                fkaVar.Z1.clear();
                fkaVar.dismiss();
                break;
            default:
                fkaVar.dismiss();
                break;
        }
    }
}
