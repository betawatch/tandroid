// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ ppb c;
    public final /* synthetic */ qzc d;

    public /* synthetic */ xp1(yv1 yv1Var, ppb ppbVar, qzc qzcVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = ppbVar;
        this.d = qzcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qzc qzcVar = this.d;
        ppb ppbVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new dq1(yv1Var, ppbVar, tL_error, qzcVar));
                break;
            default:
                nm.h3(new dq1(yv1Var, tL_error, ppbVar, qzcVar));
                break;
        }
    }
}
