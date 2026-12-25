// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yb extends udb {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // udb
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                tdb tdbVar = this.a;
                tdbVar.q = true;
                tdbVar.J = false;
                tdbVar.K = true;
                tdbVar.H = true;
                tdbVar.c();
                break;
            case 1:
                super.a();
                tdb tdbVar2 = this.a;
                tdbVar2.q = true;
                tdbVar2.J = false;
                tdbVar2.K = true;
                tdbVar2.H = true;
                tdbVar2.c();
                break;
            case 2:
                tdb tdbVar3 = this.a;
                tdbVar3.q = true;
                tdbVar3.J = false;
                tdbVar3.H = true;
                tdbVar3.I = true;
                tdbVar3.k = cn.M(-14.0f);
                tdb tdbVar4 = this.a;
                tdbVar4.x = (short) 2000;
                tdbVar4.y = (short) 3000;
                tdbVar4.r = (byte) 16;
                tdbVar4.G = false;
                tdbVar4.N = 28;
                tdbVar4.P = d7c.vk;
                tdbVar4.c();
                break;
            case 3:
                cd5 cd5Var = new cd5(50);
                this.a = cd5Var;
                cd5Var.N = 100;
                cd5Var.L = false;
                cd5Var.G = false;
                cd5Var.J = true;
                cd5Var.H = true;
                cd5Var.I = false;
                cd5Var.r = (byte) 4;
                cd5Var.w = 0.98f;
                cd5Var.v = 0.98f;
                cd5Var.u = 0.98f;
                cd5Var.c();
                break;
            case 4:
                tdb tdbVar5 = this.a;
                tdbVar5.q = true;
                tdbVar5.J = false;
                tdbVar5.H = true;
                tdbVar5.I = true;
                tdbVar5.k = cn.M(-14.0f);
                tdb tdbVar6 = this.a;
                tdbVar6.x = (short) 2000;
                tdbVar6.y = (short) 3000;
                tdbVar6.r = (byte) 16;
                tdbVar6.G = false;
                tdbVar6.N = 28;
                tdbVar6.P = d7c.vk;
                tdbVar6.c();
                break;
            default:
                super.a();
                tdb tdbVar7 = this.a;
                tdbVar7.q = true;
                tdbVar7.J = false;
                tdbVar7.K = true;
                tdbVar7.H = true;
                tdbVar7.c();
                break;
        }
    }

    @Override // udb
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

    @Override // udb, android.view.View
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
