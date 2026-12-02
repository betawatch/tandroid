// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zi6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ wi6(zi6 zi6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = zi6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        TLRPC.TL_error tL_error = this.c;
        zi6 zi6Var = this.b;
        switch (b) {
            case 0:
                xk6 xk6Var = zi6Var.b0;
                zi6Var.N = false;
                zi6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131751062, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131750639, null));
                                        break;
                                    }
                                } else {
                                    zi6Var.c(true);
                                    xk6Var.J1(0, true, null, true);
                                    xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                                    break;
                                }
                            } else {
                                xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131748929, null));
                                break;
                            }
                        } else {
                            xk6Var.z1(ue6.M0(2131745785, null), ue6.M0(2131748925, null));
                            break;
                        }
                    }
                } else {
                    zi6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    zi6Var.U = tL_auth_sentCode;
                    xk6Var.q1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                xk6 xk6Var2 = zi6Var.b0;
                zi6Var.S = false;
                if (tL_error == null) {
                    xk6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131748925, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131748929, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            zi6Var.c(true);
                            xk6Var2.J1(0, true, null, true);
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131750639, null));
                        } else if (tL_error.code != -1000) {
                            xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751062, null) + "\n" + tL_error.text);
                        }
                    }
                }
                xk6Var2.y1(false, true);
                break;
        }
    }

    public /* synthetic */ wi6(zi6 zi6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = zi6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
