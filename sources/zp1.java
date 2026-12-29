// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ wrb c;
    public final /* synthetic */ k2d d;

    public /* synthetic */ zp1(yv1 yv1Var, wrb wrbVar, k2d k2dVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = wrbVar;
        this.d = k2dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k2d k2dVar = this.d;
        wrb wrbVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new eq1(yv1Var, wrbVar, tL_error, k2dVar));
                break;
            default:
                nm.h3(new eq1(yv1Var, tL_error, wrbVar, k2dVar));
                break;
        }
    }
}
