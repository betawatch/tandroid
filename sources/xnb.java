// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xnb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uob b;

    public /* synthetic */ xnb(uob uobVar, byte b) {
        this.a = b;
        this.b = uobVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uob uobVar = this.b;
        switch (b) {
            case 0:
                uobVar.s = true;
                uobVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                uobVar.R = false;
                uobVar.S = null;
                break;
        }
    }
}
