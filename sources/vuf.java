// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vuf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ hg7 c;

    public /* synthetic */ vuf(VoIPService voIPService, hg7 hg7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = hg7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        hg7 hg7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(hg7Var, tLObject, bvbVar);
                break;
            default:
                voIPService.lambda$acceptIncomingCall$100(hg7Var, tLObject, bvbVar);
                break;
        }
    }
}
