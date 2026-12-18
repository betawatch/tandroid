// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zf9 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zf9(hg9 hg9Var, String str, byte b) {
        this.a = b;
        this.b = hg9Var;
        this.c = str;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        hg9 hg9Var = this.b;
        re9 re9Var = (re9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(hg9Var.d, str)) {
                    boolean z = hg9Var.x0 == null;
                    hg9Var.x0 = re9Var;
                    if (!hg9Var.z0) {
                        if (!z) {
                            hg9Var.i1(re9Var);
                            break;
                        } else {
                            hg9Var.w0.a(re9Var);
                            hg9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(hg9Var.e, str)) {
                    hg9Var.y0 = re9Var;
                    if (hg9Var.z0 && hg9Var.A0 && hg9Var.E0) {
                        hg9Var.E0 = false;
                        hg9Var.D0 = System.currentTimeMillis() + 60000;
                        hg9Var.F2 = -1;
                    }
                    if (hg9Var.z0) {
                        hg9Var.i1(re9Var);
                        break;
                    }
                }
                break;
        }
    }
}
