// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vw2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sx2 b;

    public /* synthetic */ vw2(sx2 sx2Var, byte b) {
        this.a = b;
        this.b = sx2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final sx2 sx2Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: yw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sx2 sx2Var2 = sx2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    sx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    sx2Var2.H = (byte) 2;
                                } else {
                                    sx2Var2.H = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    sx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    sx2Var2.G = (byte) 2;
                                } else {
                                    sx2Var2.G = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        bm.f3(new ug2(sx2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                bm.f3(new Runnable() { // from class: yw2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        sx2 sx2Var2 = sx2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    sx2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    sx2Var2.H = (byte) 2;
                                } else {
                                    sx2Var2.H = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    sx2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    sx2Var2.G = (byte) 2;
                                } else {
                                    sx2Var2.G = (byte) 0;
                                }
                                sx2Var2.getNotificationCenter().k(50, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
