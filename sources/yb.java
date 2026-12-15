// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yb extends w4b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // w4b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                v4b v4bVar = this.a;
                v4bVar.q = true;
                v4bVar.J = false;
                v4bVar.K = true;
                v4bVar.H = true;
                v4bVar.c();
                break;
            case 1:
                super.a();
                v4b v4bVar2 = this.a;
                v4bVar2.q = true;
                v4bVar2.J = false;
                v4bVar2.K = true;
                v4bVar2.H = true;
                v4bVar2.c();
                break;
            case 2:
                v4b v4bVar3 = this.a;
                v4bVar3.q = true;
                v4bVar3.J = false;
                v4bVar3.H = true;
                v4bVar3.I = true;
                v4bVar3.k = bm.M(-14.0f);
                v4b v4bVar4 = this.a;
                v4bVar4.x = (short) 2000;
                v4bVar4.y = (short) 3000;
                v4bVar4.r = (byte) 16;
                v4bVar4.G = false;
                v4bVar4.N = 28;
                v4bVar4.P = vxb.vk;
                v4bVar4.c();
                break;
            case 3:
                d75 d75Var = new d75(50);
                this.a = d75Var;
                d75Var.N = 100;
                d75Var.L = false;
                d75Var.G = false;
                d75Var.J = true;
                d75Var.H = true;
                d75Var.I = false;
                d75Var.r = (byte) 4;
                d75Var.w = 0.98f;
                d75Var.v = 0.98f;
                d75Var.u = 0.98f;
                d75Var.c();
                break;
            case 4:
                v4b v4bVar5 = this.a;
                v4bVar5.q = true;
                v4bVar5.J = false;
                v4bVar5.H = true;
                v4bVar5.I = true;
                v4bVar5.k = bm.M(-14.0f);
                v4b v4bVar6 = this.a;
                v4bVar6.x = (short) 2000;
                v4bVar6.y = (short) 3000;
                v4bVar6.r = (byte) 16;
                v4bVar6.G = false;
                v4bVar6.N = 28;
                v4bVar6.P = vxb.vk;
                v4bVar6.c();
                break;
            default:
                super.a();
                v4b v4bVar7 = this.a;
                v4bVar7.q = true;
                v4bVar7.J = false;
                v4bVar7.K = true;
                v4bVar7.H = true;
                v4bVar7.c();
                break;
        }
    }

    @Override // w4b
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

    @Override // w4b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - bm.M(52.0f));
                break;
        }
    }
}
