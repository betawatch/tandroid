// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ vx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 0;
        int i = this.b;
        switch (b) {
            case 0:
                nm.h3(new wx0(i, b2));
                break;
            case 1:
                String str = LaunchActivity.I1;
                nm.h3(new x76(tLObject, i, (byte) 1));
                break;
            case 2:
                String str2 = LaunchActivity.I1;
                nm.h3(new x76(tLObject, i, b2));
                break;
            case 3:
                if (tLObject instanceof m0c) {
                    ju7.a(i, (m0c) tLObject);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof m0c) {
                    ju7.a(i, (m0c) tLObject);
                    break;
                }
                break;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, tL_error);
                break;
            case 6:
                nm.h3(new x76(i, tLObject));
                break;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, tL_error);
                break;
            case 8:
                if (tLObject instanceof jzc) {
                    gj7.w1(i).f4((jzc) tLObject, false);
                    break;
                }
                break;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, tL_error);
                break;
        }
    }
}
