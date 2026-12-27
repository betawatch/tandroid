// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ frb b;

    public /* synthetic */ yqb(frb frbVar, byte b) {
        this.a = b;
        this.b = frbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        frb frbVar = this.b;
        switch (b) {
            case 0:
                frbVar.b();
                break;
            case 1:
                an.h3(new yqb(frbVar, (byte) 0));
                break;
            case 2:
                frbVar.dismiss();
                break;
            default:
                sw9 sw9Var = frbVar.L;
                if (sw9Var != null) {
                    sw9Var.a(null);
                    frbVar.L = null;
                }
                frbVar.dismiss();
                break;
        }
    }
}
