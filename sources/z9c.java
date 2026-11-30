// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gac b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ z9c(gac gacVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                gacVar.q0(bArr);
                break;
            default:
                gacVar.A0();
                gacVar.W = bArr;
                gacVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                gac gacVar2 = new gac(9, gacVar.V);
                gacVar2.I = gacVar.I;
                gacVar2.H = gacVar.H;
                gacVar.presentFragment(gacVar2, true);
                break;
        }
    }
}
