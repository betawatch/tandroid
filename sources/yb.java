// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yb extends z4b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // z4b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                y4b y4bVar = this.a;
                y4bVar.q = true;
                y4bVar.J = false;
                y4bVar.K = true;
                y4bVar.H = true;
                y4bVar.c();
                break;
            case 1:
                super.a();
                y4b y4bVar2 = this.a;
                y4bVar2.q = true;
                y4bVar2.J = false;
                y4bVar2.K = true;
                y4bVar2.H = true;
                y4bVar2.c();
                break;
            case 2:
                y4b y4bVar3 = this.a;
                y4bVar3.q = true;
                y4bVar3.J = false;
                y4bVar3.H = true;
                y4bVar3.I = true;
                y4bVar3.k = bm.M(-14.0f);
                y4b y4bVar4 = this.a;
                y4bVar4.x = (short) 2000;
                y4bVar4.y = (short) 3000;
                y4bVar4.r = (byte) 16;
                y4bVar4.G = false;
                y4bVar4.N = 28;
                y4bVar4.P = cyb.vk;
                y4bVar4.c();
                break;
            case 3:
                f75 f75Var = new f75(50);
                this.a = f75Var;
                f75Var.N = 100;
                f75Var.L = false;
                f75Var.G = false;
                f75Var.J = true;
                f75Var.H = true;
                f75Var.I = false;
                f75Var.r = (byte) 4;
                f75Var.w = 0.98f;
                f75Var.v = 0.98f;
                f75Var.u = 0.98f;
                f75Var.c();
                break;
            case 4:
                y4b y4bVar5 = this.a;
                y4bVar5.q = true;
                y4bVar5.J = false;
                y4bVar5.H = true;
                y4bVar5.I = true;
                y4bVar5.k = bm.M(-14.0f);
                y4b y4bVar6 = this.a;
                y4bVar6.x = (short) 2000;
                y4bVar6.y = (short) 3000;
                y4bVar6.r = (byte) 16;
                y4bVar6.G = false;
                y4bVar6.N = 28;
                y4bVar6.P = cyb.vk;
                y4bVar6.c();
                break;
            default:
                super.a();
                y4b y4bVar7 = this.a;
                y4bVar7.q = true;
                y4bVar7.J = false;
                y4bVar7.K = true;
                y4bVar7.H = true;
                y4bVar7.c();
                break;
        }
    }

    @Override // z4b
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

    @Override // z4b, android.view.View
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
