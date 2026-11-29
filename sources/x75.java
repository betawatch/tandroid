// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class x75 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x75(nd6 nd6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = nd6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                hm.c3(new pt1(obj, (Object) tLObject, this.c, this.b, (byte) 4));
                break;
            case 1:
                nd6 nd6Var = (nd6) obj;
                if (tLObject instanceof Vector) {
                    hm.c3(new pt1((Object) nd6Var, tLObject, this.b, this.c, (byte) 6));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ x75(kp7 kp7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = kp7Var;
        this.c = i;
        this.b = z;
    }
}
