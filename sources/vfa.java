// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vfa extends wga {
    public final /* synthetic */ byte K;
    public final /* synthetic */ Object L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vfa(yga ygaVar, Context context, byte b) {
        super(ygaVar, context, 0, false);
        this.K = b;
        switch (b) {
            case 1:
                this.L = ygaVar;
                super(ygaVar, context, 0, true);
                break;
            default:
                this.L = ygaVar;
                break;
        }
    }

    @Override // wga, d89
    public final void f() {
        byte b = this.K;
        boolean z = false;
        Object obj = this.L;
        switch (b) {
            case 0:
                super.f();
                yga ygaVar = (yga) obj;
                ega R = ygaVar.R(8);
                if (R != null) {
                    y22 y22Var = R.r;
                    g3b g3bVar = this.s;
                    if (g3bVar != null && (g3bVar.k() || (ygaVar.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    y22Var.e(z, true);
                    break;
                }
                break;
            case 1:
                super.f();
                yga ygaVar2 = (yga) obj;
                ega R2 = ygaVar2.R(9);
                if (R2 != null) {
                    y22 y22Var2 = R2.r;
                    g3b g3bVar2 = this.s;
                    if (g3bVar2 != null && (g3bVar2.k() || (ygaVar2.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    y22Var2.e(z, true);
                    break;
                }
                break;
            default:
                super.f();
                xga xgaVar = (xga) obj;
                yga ygaVar3 = xgaVar.d;
                int i = xgaVar.a;
                int[] iArr = yga.i2;
                ega R3 = ygaVar3.R(i);
                if (R3 != null) {
                    y22 y22Var3 = R3.r;
                    g3b g3bVar3 = this.s;
                    if (g3bVar3 != null && (g3bVar3.k() || (ygaVar3.g0() && this.s.g() > 0))) {
                        z = true;
                    }
                    y22Var3.e(z, true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vfa(xga xgaVar, Context context, int i) {
        super(xgaVar.d, context, i, false);
        this.K = (byte) 2;
        this.L = xgaVar;
    }
}
