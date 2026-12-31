// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xuf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ wi7 c;

    public /* synthetic */ xuf(VoIPService voIPService, wi7 wi7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = wi7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        wi7 wi7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(wi7Var, tLObject, jxbVar);
                break;
            default:
                voIPService.lambda$acceptIncomingCall$100(wi7Var, tLObject, jxbVar);
                break;
        }
    }
}
