// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wvc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wvc(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((VoIPService) obj3).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) obj2, (TL_phone.exportGroupCallInvite) obj, tLObject, tL_error);
                break;
            case 1:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) obj3, (ArrayList) obj2, (awc) obj, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) obj3, (ArrayList) obj2, (awc) obj, tLObject, tL_error);
                break;
        }
    }
}
