// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class x95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x95(of6 of6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = of6Var;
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
                of6 of6Var = (of6) obj;
                if (tLObject instanceof Vector) {
                    ol.d3(new qt1((Object) of6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ x95(zr7 zr7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = zr7Var;
        this.c = i;
        this.b = z;
    }
}
