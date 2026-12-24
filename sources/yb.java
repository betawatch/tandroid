// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yb extends teb {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // teb
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                seb sebVar = this.a;
                sebVar.q = true;
                sebVar.J = false;
                sebVar.K = true;
                sebVar.H = true;
                sebVar.c();
                break;
            case 1:
                super.a();
                seb sebVar2 = this.a;
                sebVar2.q = true;
                sebVar2.J = false;
                sebVar2.K = true;
                sebVar2.H = true;
                sebVar2.c();
                break;
            case 2:
                seb sebVar3 = this.a;
                sebVar3.q = true;
                sebVar3.J = false;
                sebVar3.H = true;
                sebVar3.I = true;
                sebVar3.k = cn.M(-14.0f);
                seb sebVar4 = this.a;
                sebVar4.x = (short) 2000;
                sebVar4.y = (short) 3000;
                sebVar4.r = (byte) 16;
                sebVar4.G = false;
                sebVar4.N = 28;
                sebVar4.P = l8c.vk;
                sebVar4.c();
                break;
            case 3:
                fd5 fd5Var = new fd5(50);
                this.a = fd5Var;
                fd5Var.N = 100;
                fd5Var.L = false;
                fd5Var.G = false;
                fd5Var.J = true;
                fd5Var.H = true;
                fd5Var.I = false;
                fd5Var.r = (byte) 4;
                fd5Var.w = 0.98f;
                fd5Var.v = 0.98f;
                fd5Var.u = 0.98f;
                fd5Var.c();
                break;
            case 4:
                seb sebVar5 = this.a;
                sebVar5.q = true;
                sebVar5.J = false;
                sebVar5.H = true;
                sebVar5.I = true;
                sebVar5.k = cn.M(-14.0f);
                seb sebVar6 = this.a;
                sebVar6.x = (short) 2000;
                sebVar6.y = (short) 3000;
                sebVar6.r = (byte) 16;
                sebVar6.G = false;
                sebVar6.N = 28;
                sebVar6.P = l8c.vk;
                sebVar6.c();
                break;
            default:
                super.a();
                seb sebVar7 = this.a;
                sebVar7.q = true;
                sebVar7.J = false;
                sebVar7.K = true;
                sebVar7.H = true;
                sebVar7.c();
                break;
        }
    }

    @Override // teb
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

    @Override // teb, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cn.M(52.0f));
                break;
        }
    }
}
