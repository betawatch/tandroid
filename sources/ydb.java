// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ydb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eeb b;

    public /* synthetic */ ydb(eeb eebVar, byte b) {
        this.a = b;
        this.b = eebVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eeb eebVar = this.b;
        switch (b) {
            case 0:
                eebVar.b();
                break;
            case 1:
                ol.d3(new ydb(eebVar, (byte) 0));
                break;
            case 2:
                eebVar.dismiss();
                break;
            default:
                an9 an9Var = eebVar.I;
                if (an9Var != null) {
                    an9Var.a(null);
                    eebVar.I = null;
                }
                eebVar.dismiss();
                break;
        }
    }
}
