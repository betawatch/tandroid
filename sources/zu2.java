// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv2 b;

    public /* synthetic */ zu2(wv2 wv2Var, byte b) {
        this.a = b;
        this.b = wv2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final wv2 wv2Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() { // from class: cv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wv2 wv2Var2 = wv2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    wv2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    wv2Var2.H = (byte) 2;
                                } else {
                                    wv2Var2.H = (byte) 0;
                                }
                                wv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    wv2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    wv2Var2.G = (byte) 2;
                                } else {
                                    wv2Var2.G = (byte) 0;
                                }
                                wv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        hl.d3(new ff2(wv2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                hl.d3(new Runnable() { // from class: cv2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wv2 wv2Var2 = wv2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    wv2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    wv2Var2.H = (byte) 2;
                                } else {
                                    wv2Var2.H = (byte) 0;
                                }
                                wv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    wv2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    wv2Var2.G = (byte) 2;
                                } else {
                                    wv2Var2.G = (byte) 0;
                                }
                                wv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
