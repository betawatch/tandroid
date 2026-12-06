// default package

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yj0 implements qx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk0 b;

    public /* synthetic */ yj0(fk0 fk0Var, byte b) {
        this.a = b;
        this.b = fk0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // qx7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(Object obj) {
        jo7 jo7Var;
        byte b = this.a;
        fk0 fk0Var = this.b;
        switch (b) {
            case 0:
                uj0 uj0Var = (uj0) obj;
                if (uj0Var != null) {
                    int i = uj0Var.a;
                    CharSequence charSequence = uj0Var.b;
                    switch (i) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                            break;
                        case 6:
                        default:
                            i = 8;
                            break;
                    }
                    Context n = fk0Var.n();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && n != null)) {
                        KeyguardManager a = e26.a(n);
                        if ((a == null ? false : e26.b(a)) && x0e.b(fk0Var.m0.c())) {
                            fk0Var.T();
                            qk0 qk0Var = fk0Var.m0;
                            jo7Var = qk0Var.q;
                            if (jo7Var == null) {
                                jo7Var = new jo7();
                                qk0Var.q = jo7Var;
                            }
                            qk0.f(jo7Var, null);
                            break;
                        }
                    }
                    if (fk0Var.S()) {
                        if (charSequence == null) {
                            charSequence = ate.a(fk0Var.n(), i);
                        }
                        qk0 qk0Var2 = fk0Var.m0;
                        if (i == 5) {
                            byte b2 = qk0Var2.j;
                            if (b2 == 0 || b2 == 3) {
                                fk0Var.V(i, charSequence);
                            }
                            fk0Var.P();
                        } else {
                            if (qk0Var2.u) {
                                fk0Var.U(i, charSequence);
                            } else {
                                fk0Var.X(charSequence);
                                Handler handler = fk0Var.l0;
                                vj0 vj0Var = new vj0(fk0Var, i, charSequence, (byte) 1);
                                Context n2 = fk0Var.n();
                                if (n2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : n2.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(vj0Var, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(vj0Var, i3);
                            }
                            fk0Var.m0.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = fk0Var.q(R.string.default_error_msg) + " " + i;
                        }
                        fk0Var.U(i, charSequence);
                    }
                    qk0 qk0Var3 = fk0Var.m0;
                    jo7Var = qk0Var3.q;
                    if (jo7Var == null) {
                    }
                    qk0.f(jo7Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    fk0Var.O(1);
                    fk0Var.P();
                    qk0 qk0Var4 = fk0Var.m0;
                    jo7 jo7Var2 = qk0Var4.v;
                    if (jo7Var2 == null) {
                        jo7Var2 = new jo7();
                        qk0Var4.v = jo7Var2;
                    }
                    qk0.f(jo7Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
