// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vb extends k2b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // k2b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                j2b j2bVar = this.a;
                j2bVar.q = true;
                j2bVar.J = false;
                j2bVar.K = true;
                j2bVar.H = true;
                j2bVar.c();
                break;
            case 1:
                super.a();
                j2b j2bVar2 = this.a;
                j2bVar2.q = true;
                j2bVar2.J = false;
                j2bVar2.K = true;
                j2bVar2.H = true;
                j2bVar2.c();
                break;
            case 2:
                j2b j2bVar3 = this.a;
                j2bVar3.q = true;
                j2bVar3.J = false;
                j2bVar3.H = true;
                j2bVar3.I = true;
                j2bVar3.k = pl.M(-14.0f);
                j2b j2bVar4 = this.a;
                j2bVar4.x = (short) 2000;
                j2bVar4.y = (short) 3000;
                j2bVar4.r = (byte) 16;
                j2bVar4.G = false;
                j2bVar4.N = 28;
                j2bVar4.P = lvb.Dk;
                j2bVar4.c();
                break;
            case 3:
                d55 d55Var = new d55(50);
                this.a = d55Var;
                d55Var.N = 100;
                d55Var.L = false;
                d55Var.G = false;
                d55Var.J = true;
                d55Var.H = true;
                d55Var.I = false;
                d55Var.r = (byte) 4;
                d55Var.w = 0.98f;
                d55Var.v = 0.98f;
                d55Var.u = 0.98f;
                d55Var.c();
                break;
            case 4:
                j2b j2bVar5 = this.a;
                j2bVar5.q = true;
                j2bVar5.J = false;
                j2bVar5.H = true;
                j2bVar5.I = true;
                j2bVar5.k = pl.M(-14.0f);
                j2b j2bVar6 = this.a;
                j2bVar6.x = (short) 2000;
                j2bVar6.y = (short) 3000;
                j2bVar6.r = (byte) 16;
                j2bVar6.G = false;
                j2bVar6.N = 28;
                j2bVar6.P = lvb.Dk;
                j2bVar6.c();
                break;
            default:
                super.a();
                j2b j2bVar7 = this.a;
                j2bVar7.q = true;
                j2bVar7.J = false;
                j2bVar7.K = true;
                j2bVar7.H = true;
                j2bVar7.c();
                break;
        }
    }

    @Override // k2b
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

    @Override // k2b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - pl.M(52.0f));
                break;
        }
    }
}
