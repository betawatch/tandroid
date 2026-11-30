// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vb extends zya {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // zya
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                yya yyaVar = this.a;
                yyaVar.q = true;
                yyaVar.J = false;
                yyaVar.K = true;
                yyaVar.H = true;
                yyaVar.c();
                break;
            case 1:
                super.a();
                yya yyaVar2 = this.a;
                yyaVar2.q = true;
                yyaVar2.J = false;
                yyaVar2.K = true;
                yyaVar2.H = true;
                yyaVar2.c();
                break;
            case 2:
                yya yyaVar3 = this.a;
                yyaVar3.q = true;
                yyaVar3.J = false;
                yyaVar3.H = true;
                yyaVar3.I = true;
                yyaVar3.k = hl.M(-14.0f);
                yya yyaVar4 = this.a;
                yyaVar4.x = (short) 2000;
                yyaVar4.y = (short) 3000;
                yyaVar4.r = (byte) 16;
                yyaVar4.G = false;
                yyaVar4.N = 28;
                yyaVar4.P = xrb.Dk;
                yyaVar4.c();
                break;
            case 3:
                c35 c35Var = new c35(50);
                this.a = c35Var;
                c35Var.N = 100;
                c35Var.L = false;
                c35Var.G = false;
                c35Var.J = true;
                c35Var.H = true;
                c35Var.I = false;
                c35Var.r = (byte) 4;
                c35Var.w = 0.98f;
                c35Var.v = 0.98f;
                c35Var.u = 0.98f;
                c35Var.c();
                break;
            case 4:
                yya yyaVar5 = this.a;
                yyaVar5.q = true;
                yyaVar5.J = false;
                yyaVar5.H = true;
                yyaVar5.I = true;
                yyaVar5.k = hl.M(-14.0f);
                yya yyaVar6 = this.a;
                yyaVar6.x = (short) 2000;
                yyaVar6.y = (short) 3000;
                yyaVar6.r = (byte) 16;
                yyaVar6.G = false;
                yyaVar6.N = 28;
                yyaVar6.P = xrb.Dk;
                yyaVar6.c();
                break;
            default:
                super.a();
                yya yyaVar7 = this.a;
                yyaVar7.q = true;
                yyaVar7.J = false;
                yyaVar7.K = true;
                yyaVar7.H = true;
                yyaVar7.c();
                break;
        }
    }

    @Override // zya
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

    @Override // zya, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hl.M(52.0f));
                break;
        }
    }
}
