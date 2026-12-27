// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ys6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ TLObject e;

    public /* synthetic */ ws6(ys6 ys6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ys6Var;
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
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                xu6 xu6Var = ys6Var.e0;
                ys6Var.Q = false;
                ys6Var.w.invalidate();
                if (tLObject == null) {
                    if (tL_error != null && (str = tL_error.text) != null) {
                        if (!str.contains("PHONE_NUMBER_INVALID")) {
                            if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                                if (!tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                                        if (tL_error.code != -1000) {
                                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, null) + "\n" + tL_error.text);
                                            break;
                                        }
                                    } else {
                                        xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, null));
                                        break;
                                    }
                                } else {
                                    ys6Var.c(true);
                                    xu6Var.a2(0, true, null, true);
                                    xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                                    break;
                                }
                            } else {
                                xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, null));
                                break;
                            }
                        } else {
                            xu6Var.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, null));
                            break;
                        }
                    }
                } else {
                    ys6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ys6Var.a0 = tL_auth_sentCode;
                    xu6Var.F1(bundle, tL_auth_sentCode, true);
                    break;
                }
                break;
            default:
                xu6 xu6Var2 = ys6Var.e0;
                ys6Var.V = false;
                if (tL_error == null) {
                    xu6Var2.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131748821, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EMPTY") || tL_error.text.contains("PHONE_CODE_INVALID")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, null));
                        } else if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ys6Var.c(true);
                            xu6Var2.a2(0, true, null, true);
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, null));
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, null));
                        } else if (tL_error.code != -1000) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751028, null) + "\n" + tL_error.text);
                        }
                    }
                }
                xu6Var2.O1(false, true);
                break;
        }
    }

    public /* synthetic */ ws6(ys6 ys6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ys6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
