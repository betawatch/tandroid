// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wk6 extends ui6 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ iqa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk6(yk6 yk6Var, Context context, byte b) {
        super(yk6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = yk6Var;
                super(yk6Var.y0, context);
                break;
            default:
                this.f = yk6Var;
                break;
        }
    }

    @Override // ui6
    public final boolean a() {
        byte b = this.e;
        iqa iqaVar = this.f;
        switch (b) {
            case 0:
                return ((yk6) iqaVar).o0;
            case 1:
                return ((yk6) iqaVar).o0;
            default:
                return ((vj6) iqaVar).Q;
        }
    }

    @Override // ui6
    public final boolean b() {
        byte b = this.e;
        iqa iqaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() == 0) {
                    yk6 yk6Var = (yk6) iqaVar;
                    if (yk6Var.e0 <= 0 || yk6Var.a0 == null) {
                        break;
                    }
                }
                break;
            case 1:
                yk6 yk6Var2 = (yk6) iqaVar;
                if (isClickable() && getVisibility() == 0 && !yk6Var2.j0) {
                    wk6 wk6Var = yk6Var2.w;
                    if ((wk6Var == null || wk6Var.getVisibility() == 8) && !yk6Var2.o0) {
                        break;
                    }
                }
                break;
            default:
                if (getVisibility() == 0) {
                    vj6 vj6Var = (vj6) iqaVar;
                    if (vj6Var.T <= 0 || vj6Var.R == null) {
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk6(vj6 vj6Var, Context context) {
        super(vj6Var.e0, context);
        this.e = (byte) 2;
        this.f = vj6Var;
    }
}
