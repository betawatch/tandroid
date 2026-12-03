// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class y95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y95(pf6 pf6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = pf6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                ol.d3(new qt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                pf6 pf6Var = (pf6) obj;
                if (tLObject instanceof Vector) {
                    ol.d3(new qt1((Object) pf6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ y95(as7 as7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = as7Var;
        this.c = i;
        this.b = z;
    }
}
