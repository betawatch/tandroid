// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya9 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ya9(hb9 hb9Var, String str, byte b) {
        this.a = b;
        this.b = hb9Var;
        this.c = str;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        hb9 hb9Var = this.b;
        s99 s99Var = (s99) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(hb9Var.d, str)) {
                    boolean z = hb9Var.u0 == null;
                    hb9Var.u0 = s99Var;
                    if (!hb9Var.w0) {
                        if (!z) {
                            hb9Var.i1(s99Var);
                            break;
                        } else {
                            hb9Var.t0.a(s99Var);
                            hb9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(hb9Var.e, str)) {
                    hb9Var.v0 = s99Var;
                    if (hb9Var.w0 && hb9Var.x0 && hb9Var.B0) {
                        hb9Var.B0 = false;
                        hb9Var.A0 = System.currentTimeMillis() + 60000;
                        hb9Var.C2 = -1;
                    }
                    if (hb9Var.w0) {
                        hb9Var.i1(s99Var);
                        break;
                    }
                }
                break;
        }
    }
}
