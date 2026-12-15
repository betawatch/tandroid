// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xzc implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;
    public final /* synthetic */ vy0 c;
    public final /* synthetic */ yxb d;

    public /* synthetic */ xzc(o61 o61Var, vy0 vy0Var, yxb yxbVar, byte b) {
        this.a = b;
        this.b = o61Var;
        this.c = vy0Var;
        this.d = yxbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        yxb yxbVar = this.d;
        vy0 vy0Var = this.c;
        o61 o61Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o61Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new m41(vy0Var.E, yxbVar).f0(str, false);
                    break;
                } else {
                    vy0Var.dismiss();
                    break;
                }
            default:
                o61Var.setLoading(false);
                if (str == null) {
                    vy0Var.dismiss();
                    break;
                } else {
                    new m41(vy0Var.E, yxbVar).f0(str, false);
                    break;
                }
        }
    }
}
