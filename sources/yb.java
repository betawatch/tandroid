// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yb extends gya {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // gya
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                fya fyaVar = this.a;
                fyaVar.q = true;
                fyaVar.J = false;
                fyaVar.K = true;
                fyaVar.H = true;
                fyaVar.c();
                break;
            case 1:
                super.a();
                fya fyaVar2 = this.a;
                fyaVar2.q = true;
                fyaVar2.J = false;
                fyaVar2.K = true;
                fyaVar2.H = true;
                fyaVar2.c();
                break;
            case 2:
                fya fyaVar3 = this.a;
                fyaVar3.q = true;
                fyaVar3.J = false;
                fyaVar3.H = true;
                fyaVar3.I = true;
                fyaVar3.k = pm.M(-14.0f);
                fya fyaVar4 = this.a;
                fyaVar4.x = (short) 2000;
                fyaVar4.y = (short) 3000;
                fyaVar4.r = (byte) 16;
                fyaVar4.G = false;
                fyaVar4.N = 28;
                fyaVar4.P = ave.vk;
                fyaVar4.c();
                break;
            case 3:
                c65 c65Var = new c65(50);
                this.a = c65Var;
                c65Var.N = 100;
                c65Var.L = false;
                c65Var.G = false;
                c65Var.J = true;
                c65Var.H = true;
                c65Var.I = false;
                c65Var.r = (byte) 4;
                c65Var.w = 0.98f;
                c65Var.v = 0.98f;
                c65Var.u = 0.98f;
                c65Var.c();
                break;
            case 4:
                fya fyaVar5 = this.a;
                fyaVar5.q = true;
                fyaVar5.J = false;
                fyaVar5.H = true;
                fyaVar5.I = true;
                fyaVar5.k = pm.M(-14.0f);
                fya fyaVar6 = this.a;
                fyaVar6.x = (short) 2000;
                fyaVar6.y = (short) 3000;
                fyaVar6.r = (byte) 16;
                fyaVar6.G = false;
                fyaVar6.N = 28;
                fyaVar6.P = ave.vk;
                fyaVar6.c();
                break;
            default:
                super.a();
                fya fyaVar7 = this.a;
                fyaVar7.q = true;
                fyaVar7.J = false;
                fyaVar7.K = true;
                fyaVar7.H = true;
                fyaVar7.c();
                break;
        }
    }

    @Override // gya
    public final int getStarsRectWidth() {
        switch (this.r) {
            case 0:
                return getMeasuredWidth();
            case 1:
                return getMeasuredWidth();
            case 2:
            default:
                return super.getStarsRectWidth();
            case 3:
                return getMeasuredWidth();
        }
    }

    @Override // gya, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pm.M(52.0f));
                break;
        }
    }
}
