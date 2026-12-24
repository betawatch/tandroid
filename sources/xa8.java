// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za8 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ xa8(za8 za8Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.b = za8Var;
        this.d = tLObject;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                za8 za8Var = this.b;
                TLObject tLObject = this.d;
                TLRPC.TL_error tL_error = this.c;
                jb8 jb8Var = za8Var.e;
                if (tLObject instanceof Vector) {
                    jb8Var.E = new TL_account.authorizationForm();
                    Vector vector = (Vector) tLObject;
                    int size = vector.objects.size();
                    for (int i = 0; i < size; i++) {
                        jb8Var.E.values.add((TLRPC.TL_secureValue) vector.objects.get(i));
                    }
                    za8Var.a();
                    break;
                } else {
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        dk.u0(jb8Var.getParentActivity(), wi6.M0(2131743297, null), true);
                    } else {
                        jb8Var.Q1(wi6.M0(R.string.AppName, null), tL_error.text);
                    }
                    jb8Var.R1(true, false);
                    break;
                }
            case 1:
                za8 za8Var2 = this.b;
                TLRPC.TL_error tL_error2 = this.c;
                TLObject tLObject2 = this.d;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    za8Var2.e.K = password;
                    TwoStepVerificationActivity.f0(password);
                    za8Var2.b();
                    break;
                }
                break;
            default:
                za8 za8Var3 = this.b;
                TLRPC.TL_error tL_error3 = this.c;
                TLObject tLObject3 = this.d;
                if (tL_error3 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject3;
                    za8Var3.e.K = password2;
                    TwoStepVerificationActivity.f0(password2);
                    Utilities.e.b(new w38((Object) za8Var3, (Object) za8Var3.b, (Object) za8Var3.d, (byte) 3));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xa8(za8 za8Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = za8Var;
        this.c = tL_error;
        this.d = tLObject;
    }
}
