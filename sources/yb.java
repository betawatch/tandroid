// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yb extends ita {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // ita
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                hta htaVar = this.a;
                htaVar.q = true;
                htaVar.J = false;
                htaVar.K = true;
                htaVar.H = true;
                htaVar.c();
                break;
            case 1:
                super.a();
                hta htaVar2 = this.a;
                htaVar2.q = true;
                htaVar2.J = false;
                htaVar2.K = true;
                htaVar2.H = true;
                htaVar2.c();
                break;
            case 2:
                hta htaVar3 = this.a;
                htaVar3.q = true;
                htaVar3.J = false;
                htaVar3.H = true;
                htaVar3.I = true;
                htaVar3.k = pm.M(-14.0f);
                hta htaVar4 = this.a;
                htaVar4.x = (short) 2000;
                htaVar4.y = (short) 3000;
                htaVar4.r = (byte) 16;
                htaVar4.G = false;
                htaVar4.N = 28;
                htaVar4.P = eve.vk;
                htaVar4.c();
                break;
            case 3:
                g45 g45Var = new g45(50);
                this.a = g45Var;
                g45Var.N = 100;
                g45Var.L = false;
                g45Var.G = false;
                g45Var.J = true;
                g45Var.H = true;
                g45Var.I = false;
                g45Var.r = (byte) 4;
                g45Var.w = 0.98f;
                g45Var.v = 0.98f;
                g45Var.u = 0.98f;
                g45Var.c();
                break;
            case 4:
                hta htaVar5 = this.a;
                htaVar5.q = true;
                htaVar5.J = false;
                htaVar5.H = true;
                htaVar5.I = true;
                htaVar5.k = pm.M(-14.0f);
                hta htaVar6 = this.a;
                htaVar6.x = (short) 2000;
                htaVar6.y = (short) 3000;
                htaVar6.r = (byte) 16;
                htaVar6.G = false;
                htaVar6.N = 28;
                htaVar6.P = eve.vk;
                htaVar6.c();
                break;
            default:
                super.a();
                hta htaVar7 = this.a;
                htaVar7.q = true;
                htaVar7.J = false;
                htaVar7.K = true;
                htaVar7.H = true;
                htaVar7.c();
                break;
        }
    }

    @Override // ita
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

    @Override // ita, android.view.View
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
