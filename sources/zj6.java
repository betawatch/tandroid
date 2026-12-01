// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zj6 extends bi6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ bsa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj6(bk6 bk6Var, Context context, byte b) {
        super(bk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = bk6Var;
                super(bk6Var.v0, context);
                break;
            default:
                this.f = bk6Var;
                break;
        }
    }

    @Override // bi6
    public final boolean a() {
        byte b = this.e;
        bsa bsaVar = this.f;
        switch (b) {
            case 0:
                return ((bk6) bsaVar).l0;
            case 1:
                return ((bk6) bsaVar).l0;
            default:
                return ((aj6) bsaVar).N;
        }
    }

    @Override // bi6
    public final boolean b() {
        byte b = this.e;
        bsa bsaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    bk6 bk6Var = (bk6) bsaVar;
                    if (bk6Var.b0 <= 0 || bk6Var.U == null) {
                        break;
                    }
                }
                break;
            case 1:
                bk6 bk6Var2 = (bk6) bsaVar;
                if (isClickable() && getVisibility() == 0 && !bk6Var2.g0) {
                    zj6 zj6Var = bk6Var2.w;
                    if ((zj6Var == null || zj6Var.getVisibility() == 8) && !bk6Var2.l0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    aj6 aj6Var = (aj6) bsaVar;
                    if (aj6Var.Q <= 0 || aj6Var.O == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj6(aj6 aj6Var, Context context) {
        super(aj6Var.b0, context);
        this.e = (byte) 2;
        this.f = aj6Var;
    }
}
