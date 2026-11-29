// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vb extends zxa {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // zxa
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                yxa yxaVar = this.a;
                yxaVar.q = true;
                yxaVar.J = false;
                yxaVar.K = true;
                yxaVar.H = true;
                yxaVar.c();
                break;
            case 1:
                super.a();
                yxa yxaVar2 = this.a;
                yxaVar2.q = true;
                yxaVar2.J = false;
                yxaVar2.K = true;
                yxaVar2.H = true;
                yxaVar2.c();
                break;
            case 2:
                yxa yxaVar3 = this.a;
                yxaVar3.q = true;
                yxaVar3.J = false;
                yxaVar3.H = true;
                yxaVar3.I = true;
                yxaVar3.k = hm.L(-14.0f);
                yxa yxaVar4 = this.a;
                yxaVar4.x = (short) 2000;
                yxaVar4.y = (short) 3000;
                yxaVar4.r = (byte) 16;
                yxaVar4.G = false;
                yxaVar4.N = 28;
                yxaVar4.P = brb.Dk;
                yxaVar4.c();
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
                yxa yxaVar5 = this.a;
                yxaVar5.q = true;
                yxaVar5.J = false;
                yxaVar5.H = true;
                yxaVar5.I = true;
                yxaVar5.k = hm.L(-14.0f);
                yxa yxaVar6 = this.a;
                yxaVar6.x = (short) 2000;
                yxaVar6.y = (short) 3000;
                yxaVar6.r = (byte) 16;
                yxaVar6.G = false;
                yxaVar6.N = 28;
                yxaVar6.P = brb.Dk;
                yxaVar6.c();
                break;
            default:
                super.a();
                yxa yxaVar7 = this.a;
                yxaVar7.q = true;
                yxaVar7.J = false;
                yxaVar7.K = true;
                yxaVar7.H = true;
                yxaVar7.c();
                break;
        }
    }

    @Override // zxa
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

    @Override // zxa, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - hm.L(52.0f));
                break;
        }
    }
}
