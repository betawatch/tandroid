// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ xec(efc efcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = efcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        efc efcVar = this.b;
        switch (b) {
            case 0:
                efcVar.s0(bArr);
                break;
            default:
                efcVar.B0();
                efcVar.W = bArr;
                efcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                efc efcVar2 = new efc(9, efcVar.V);
                efcVar2.I = efcVar.I;
                efcVar2.H = efcVar.H;
                efcVar.presentFragment(efcVar2, true);
                break;
        }
    }
}
