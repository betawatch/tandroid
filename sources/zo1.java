// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ica b;

    public /* synthetic */ zo1(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ica icaVar = this.b;
        switch (b) {
            case 0:
                if (!icaVar.Q) {
                    icaVar.Q = true;
                    icaVar.a(new zo1(icaVar, (byte) 2), false);
                    icaVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                icaVar.dismiss();
                break;
            case 2:
                icaVar.getClass();
                an.h3(new zo1(icaVar, (byte) 4));
                break;
            case 3:
                an.h3(new zo1(icaVar, (byte) 5));
                break;
            case 4:
                icaVar.c();
                break;
            default:
                icaVar.b();
                break;
        }
    }
}
