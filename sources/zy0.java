// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ zy0(int i, byte b) {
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
                cn.g3(new az0(i, b2));
                break;
            case 1:
                String str = LaunchActivity.I1;
                cn.g3(new be6(tLObject, i, b2));
                break;
            case 2:
                String str2 = LaunchActivity.I1;
                cn.g3(new be6(tLObject, i, (byte) 1));
                break;
            case 3:
                if (tLObject instanceof TL_feed.FeedSettings) {
                    g18.a(i, (TL_feed.FeedSettings) tLObject);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof TL_feed.FeedSettings) {
                    g18.a(i, (TL_feed.FeedSettings) tLObject);
                    break;
                }
                break;
            case 5:
                OpusDred.lambda$download$8(i, tLObject, tL_error);
                break;
            case 6:
                cn.g3(new be6(i, tLObject));
                break;
            case 7:
                VoIPGroupNotification.lambda$decline$3(i, tLObject, tL_error);
                break;
            case 8:
                if (tLObject instanceof TLRPC.TL_updates) {
                    cq7.w1(i).e4((TLRPC.TL_updates) tLObject, false);
                    break;
                }
                break;
            default:
                VoIPPreNotificationService.lambda$decline$4(i, tLObject, tL_error);
                break;
        }
    }
}
