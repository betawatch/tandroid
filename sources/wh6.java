// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wh6 extends yf6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ ppa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh6(yh6 yh6Var, Context context, byte b) {
        super(yh6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = yh6Var;
                super(yh6Var.v0, context);
                break;
            default:
                this.f = yh6Var;
                break;
        }
    }

    @Override // yf6
    public final boolean a() {
        byte b = this.e;
        ppa ppaVar = this.f;
        switch (b) {
            case 0:
                return ((yh6) ppaVar).l0;
            case 1:
                return ((yh6) ppaVar).l0;
            default:
                return ((xg6) ppaVar).N;
        }
    }

    @Override // yf6
    public final boolean b() {
        byte b = this.e;
        ppa ppaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    yh6 yh6Var = (yh6) ppaVar;
                    if (yh6Var.b0 <= 0 || yh6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                yh6 yh6Var2 = (yh6) ppaVar;
                if (isClickable() && getVisibility() == 0 && !yh6Var2.g0) {
                    wh6 wh6Var = yh6Var2.w;
                    if ((wh6Var == null || wh6Var.getVisibility() == 8) && !yh6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    xg6 xg6Var = (xg6) ppaVar;
                    if (xg6Var.Q <= 0 || xg6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh6(xg6 xg6Var, Context context) {
        super(xg6Var.b0, context);
        this.e = (byte) 2;
        this.f = xg6Var;
    }
}
