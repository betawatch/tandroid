// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yj6 extends ai6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ csa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj6(ak6 ak6Var, Context context, byte b) {
        super(ak6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ak6Var;
                super(ak6Var.v0, context);
                break;
            default:
                this.f = ak6Var;
                break;
        }
    }

    @Override // ai6
    public final boolean a() {
        byte b = this.e;
        csa csaVar = this.f;
        switch (b) {
            case 0:
                return ((ak6) csaVar).l0;
            case 1:
                return ((ak6) csaVar).l0;
            default:
                return ((zi6) csaVar).N;
        }
    }

    @Override // ai6
    public final boolean b() {
        byte b = this.e;
        csa csaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    ak6 ak6Var = (ak6) csaVar;
                    if (ak6Var.b0 <= 0 || ak6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                ak6 ak6Var2 = (ak6) csaVar;
                if (isClickable() && getVisibility() == 0 && !ak6Var2.g0) {
                    yj6 yj6Var = ak6Var2.w;
                    if ((yj6Var == null || yj6Var.getVisibility() == 8) && !ak6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    zi6 zi6Var = (zi6) csaVar;
                    if (zi6Var.Q <= 0 || zi6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj6(zi6 zi6Var, Context context) {
        super(zi6Var.b0, context);
        this.e = (byte) 2;
        this.f = zi6Var;
    }
}
