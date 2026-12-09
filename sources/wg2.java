// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wg2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ wg2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                bm.f3(new vc((byte) 10));
                break;
            case 2:
                bm.f3(new fk1(tL_error, b));
                break;
            case 3:
                bm.f3(new ke7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.s7;
                break;
            case 5:
                bm.f3(new vc((byte) 10));
                break;
            case 6:
                bm.f3(new vc((byte) 10));
                break;
            case 7:
                bm.f3(new vc((byte) 10));
                break;
            case 8:
                bm.f3(new vc((byte) 10));
                break;
            case 9:
                bm.f3(new vc((byte) 10));
                break;
            case 10:
                bm.f3(new vc((byte) 10));
                break;
            case 11:
                bm.f3(new vc((byte) 10));
                break;
            case 12:
                VoIPService.lambda$createGroupInstance$71(tLObject, tL_error);
                break;
            default:
                VoIPService.lambda$callFailed$111(tLObject, tL_error);
                break;
        }
    }

    private final void a(TLObject tLObject, TLRPC.TL_error tL_error) {
    }
}
