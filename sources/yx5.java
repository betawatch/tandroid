// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yx5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ yx5(byte b) {
        this.a = b;
    }

    public final w55 a(Context context, Looper looper, eh4 eh4Var, Object obj, d65 d65Var, e65 e65Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = eh4Var.f;
                Integer num = (Integer) eh4Var.h;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new fua(context, looper, eh4Var, bundle, d65Var, e65Var);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            case 4:
            case 5:
            case 6:
            case 8:
            case 11:
            case 14:
            case 15:
            case 17:
            case 19:
            default:
                switch (b) {
                    case 0:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new js5(ov7.W5, eh4Var, d65Var, e65Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new rfd(429, eh4Var, d65Var, e65Var, context, looper);
                    case 2:
                    case 3:
                    case 7:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 16:
                    case 18:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 4:
                        return new wid(ov7.e5, eh4Var, d65Var, e65Var, context, looper);
                    case 5:
                        return new vgd(449, eh4Var, d65Var, e65Var, context, looper);
                    case 6:
                        return new qid(context, looper, eh4Var, (gub) obj, d65Var, e65Var);
                    case 8:
                        return new ajd(eh4Var, d65Var, e65Var, context, looper);
                    case 11:
                        return new gwf(ov7.J1, eh4Var, d65Var, e65Var, context, looper);
                    case 14:
                        return new y2e(eh4Var, d65Var, e65Var, context, looper);
                    case 15:
                        return new sld(19, eh4Var, d65Var, e65Var, context, looper);
                    case 17:
                        return new i2e(457, eh4Var, d65Var, e65Var, context, looper);
                    case 19:
                        context.getClass();
                        looper.getClass();
                        eh4Var.getClass();
                        ((wo) obj).getClass();
                        return new fff(380, eh4Var, d65Var, e65Var, context, looper);
                }
            case 7:
                return new hjd(context, looper, eh4Var, (gjd) obj, d65Var, e65Var);
            case 9:
                return new ijd(context, looper, eh4Var, (GoogleSignInOptions) obj, d65Var, e65Var);
            case 10:
                return new f2f(40, eh4Var, d65Var, e65Var, context, looper);
            case 12:
                vyc vycVar = (vyc) obj;
                if (vycVar == null) {
                    vycVar = new vyc(new l10());
                }
                return new eld(vycVar.a, eh4Var, d65Var, e65Var, context, looper);
            case 13:
                ue1 ue1Var = (ue1) obj;
                z6f.i(ue1Var, "Setting the API options is required.");
                return new rwf(context, looper, eh4Var, ue1Var.a, ue1Var.c, ue1Var.d, d65Var, e65Var);
            case 16:
                ue1 ue1Var2 = (ue1) obj;
                z6f.i(ue1Var2, "Setting the API options is required.");
                return new ewf(context, looper, eh4Var, ue1Var2.a, ue1Var2.b, ue1Var2.c, d65Var, e65Var);
            case 18:
                return new pze(eh4Var, d65Var, e65Var, context, looper);
            case 20:
                return new kkf(ov7.q2, eh4Var, d65Var, e65Var, context, looper);
            case 21:
                return new xld(eh4Var, d65Var, e65Var, context, looper);
            case 22:
                return new vmf(ov7.d2, eh4Var, d65Var, e65Var, context, looper);
        }
    }
}
