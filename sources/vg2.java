// default package

import android.graphics.RectF;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class vg2 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ vg2(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 1;
        switch (this.a) {
            case 0:
                break;
            case 1:
                am.f3(new uc((byte) 10));
                break;
            case 2:
                am.f3(new ck1(tL_error, b));
                break;
            case 3:
                am.f3(new yd7(tLObject, b));
                break;
            case 4:
                RectF rectF = ProfileActivity.s7;
                break;
            case 5:
                am.f3(new uc((byte) 10));
                break;
            case 6:
                am.f3(new uc((byte) 10));
                break;
            case 7:
                am.f3(new uc((byte) 10));
                break;
            case 8:
                am.f3(new uc((byte) 10));
                break;
            case 9:
                am.f3(new uc((byte) 10));
                break;
            case 10:
                am.f3(new uc((byte) 10));
                break;
            case 11:
                am.f3(new uc((byte) 10));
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
