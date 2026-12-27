// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ vy0(int i, byte b) {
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
                an.h3(new wy0(i, b2));
                break;
            case 1:
                String str = LaunchActivity.I1;
                an.h3(new ud6(tLObject, i, b2));
                break;
            case 2:
                String str2 = LaunchActivity.I1;
                an.h3(new ud6(tLObject, i, (byte) 1));
                break;
            case 3:
                if (tLObject instanceof b2c) {
                    b18.a(i, (b2c) tLObject);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof b2c) {
                    b18.a(i, (b2c) tLObject);
                    break;
                }
                break;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, tL_error);
                break;
            case 6:
                an.h3(new ud6(i, tLObject));
                break;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, tL_error);
                break;
            case 8:
                if (tLObject instanceof TLRPC.TL_updates) {
                    wp7.w1(i).f4((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, tL_error);
                break;
        }
    }
}
