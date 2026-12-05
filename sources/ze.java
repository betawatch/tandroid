// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj b;
    public final /* synthetic */ qd c;
    public final /* synthetic */ e d;

    public /* synthetic */ ze(qj qjVar, qd qdVar, e eVar, byte b) {
        this.a = b;
        this.b = qjVar;
        this.c = qdVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        qd qdVar = this.c;
        qj qjVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new ze(qjVar, qdVar, eVar, (byte) 1));
                break;
            default:
                rj.b0(qjVar, qdVar, eVar);
                break;
        }
    }
}
