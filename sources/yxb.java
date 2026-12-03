// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class yxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iyb b;

    public /* synthetic */ yxb(iyb iybVar, byte b) {
        this.a = b;
        this.b = iybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iyb iybVar = this.b;
        switch (b) {
            case 0:
                gyb gybVar = iybVar.N;
                if (gybVar != null) {
                    long j = gybVar.a;
                    if (j > 0) {
                        iybVar.I = j;
                        break;
                    }
                }
                break;
            case 1:
                byb bybVar = iybVar.a;
                if (bybVar != null) {
                    bybVar.S1();
                    break;
                }
                break;
            default:
                byb bybVar2 = iybVar.a;
                if (bybVar2 != null) {
                    bybVar2.V();
                    break;
                }
                break;
        }
    }
}
