// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ zza(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.V1();
                break;
            case 1:
                d2bVar.onBackPressed();
                break;
            default:
                new ai5(d2bVar.getContext()).show();
                break;
        }
    }
}
