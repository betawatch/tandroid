// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ x99(ga9 ga9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ga9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        ga9 ga9Var = this.b;
        switch (b) {
            case 0:
                rt7.f(ga9Var.b).d(new x99(ga9Var, tLObject, (byte) 1));
                break;
            default:
                ga9Var.b(tLObject);
                break;
        }
    }
}
