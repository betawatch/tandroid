// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wvc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ewc b;

    public /* synthetic */ wvc(ewc ewcVar, byte b) {
        this.a = b;
        this.b = ewcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ewc ewcVar = this.b;
        switch (b) {
            case 0:
                ewcVar.S1.O(true);
                break;
            default:
                ewcVar.S1.O(false);
                break;
        }
    }
}
