// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yb extends neb {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // neb
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                meb mebVar = this.a;
                mebVar.q = true;
                mebVar.J = false;
                mebVar.K = true;
                mebVar.H = true;
                mebVar.c();
                break;
            case 1:
                super.a();
                meb mebVar2 = this.a;
                mebVar2.q = true;
                mebVar2.J = false;
                mebVar2.K = true;
                mebVar2.H = true;
                mebVar2.c();
                break;
            case 2:
                meb mebVar3 = this.a;
                mebVar3.q = true;
                mebVar3.J = false;
                mebVar3.H = true;
                mebVar3.I = true;
                mebVar3.k = an.M(-14.0f);
                meb mebVar4 = this.a;
                mebVar4.x = (short) 2000;
                mebVar4.y = (short) 3000;
                mebVar4.r = (byte) 16;
                mebVar4.G = false;
                mebVar4.N = 28;
                mebVar4.P = ord.vk;
                mebVar4.c();
                break;
            case 3:
                zc5 zc5Var = new zc5(50);
                this.a = zc5Var;
                zc5Var.N = 100;
                zc5Var.L = false;
                zc5Var.G = false;
                zc5Var.J = true;
                zc5Var.H = true;
                zc5Var.I = false;
                zc5Var.r = (byte) 4;
                zc5Var.w = 0.98f;
                zc5Var.v = 0.98f;
                zc5Var.u = 0.98f;
                zc5Var.c();
                break;
            case 4:
                meb mebVar5 = this.a;
                mebVar5.q = true;
                mebVar5.J = false;
                mebVar5.H = true;
                mebVar5.I = true;
                mebVar5.k = an.M(-14.0f);
                meb mebVar6 = this.a;
                mebVar6.x = (short) 2000;
                mebVar6.y = (short) 3000;
                mebVar6.r = (byte) 16;
                mebVar6.G = false;
                mebVar6.N = 28;
                mebVar6.P = ord.vk;
                mebVar6.c();
                break;
            default:
                super.a();
                meb mebVar7 = this.a;
                mebVar7.q = true;
                mebVar7.J = false;
                mebVar7.K = true;
                mebVar7.H = true;
                mebVar7.c();
                break;
        }
    }

    @Override // neb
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

    @Override // neb, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                break;
        }
    }
}
