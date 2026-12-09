// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yfc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgc b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ yfc(fgc fgcVar, byte[] bArr, byte b) {
        this.a = b;
        this.b = fgcVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte[] bArr = this.c;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                fgcVar.s0(bArr);
                break;
            default:
                fgcVar.B0();
                fgcVar.W = bArr;
                fgcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                fgc fgcVar2 = new fgc(9, fgcVar.V);
                fgcVar2.I = fgcVar.I;
                fgcVar2.H = fgcVar.H;
                fgcVar.presentFragment(fgcVar2, true);
                break;
        }
    }
}
