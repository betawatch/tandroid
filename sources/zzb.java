// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class zzb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zzb(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.g3(new x3b(tLObject, (n0c) this.b, (o0c) this.c, (TLRPC.TL_theme) this.d));
                break;
            case 1:
                bm.g3(new x3b(this.b, (Object) tLObject, this.c, this.d, (byte) 16));
                break;
            case 2:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.b;
                byte[] bArr = (byte[]) this.c;
                byte[] bArr2 = (byte[]) this.d;
                if (tL_error != null) {
                    bm.g3(new pfc(twoStepVerificationActivity, tL_error, (byte) 5));
                    break;
                } else {
                    Utilities.e.b(new x3b((byte) 20, (Object) twoStepVerificationActivity, (Object) bArr, (Object) bArr2, tLObject));
                    break;
                }
            case 3:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$48((TL_phone.PhoneCall) this.c, (TLMethod_phone_exportGroupCallInvite) this.d, tLObject, tL_error);
                break;
            case 4:
                VoIPService.lambda$startConferenceGroupCall$52((ArrayList) this.b, (ArrayList) this.c, (kzc) this.d, tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$startConferenceGroupCall$44((ArrayList) this.b, (ArrayList) this.c, (kzc) this.d, tLObject, tL_error);
                break;
        }
    }
}
