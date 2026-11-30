// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xu2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv2 b;

    public /* synthetic */ xu2(uv2 uv2Var, byte b) {
        this.a = b;
        this.b = uv2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final uv2 uv2Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: av2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uv2 uv2Var2 = uv2Var;
                        switch (b3) {
                            case 0:
                                if (tL_error2 == null) {
                                    uv2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    uv2Var2.H = (byte) 2;
                                } else {
                                    uv2Var2.H = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    uv2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    uv2Var2.G = (byte) 2;
                                } else {
                                    uv2Var2.G = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                if (tLObject != null) {
                    TLRPC.TL_help_inviteText tL_help_inviteText = (TLRPC.TL_help_inviteText) tLObject;
                    if (tL_help_inviteText.message.length() != 0) {
                        gl.d3(new ef2(uv2Var, tL_help_inviteText, b2));
                        break;
                    }
                }
                break;
            default:
                final byte b3 = 0;
                gl.d3(new Runnable() { // from class: av2
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        uv2 uv2Var2 = uv2Var;
                        switch (b32) {
                            case 0:
                                if (tL_error2 == null) {
                                    uv2Var2.I = ((TLRPC.TL_accountDaysTTL) tLObject2).days;
                                    uv2Var2.H = (byte) 2;
                                } else {
                                    uv2Var2.H = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                            default:
                                if (tL_error2 == null) {
                                    uv2Var2.Y = (TLRPC.GlobalPrivacySettings) tLObject2;
                                    uv2Var2.G = (byte) 2;
                                } else {
                                    uv2Var2.G = (byte) 0;
                                }
                                uv2Var2.getNotificationCenter().k(48, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
