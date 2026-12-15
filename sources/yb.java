// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yb extends c5b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // c5b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                b5b b5bVar = this.a;
                b5bVar.q = true;
                b5bVar.J = false;
                b5bVar.K = true;
                b5bVar.H = true;
                b5bVar.c();
                break;
            case 1:
                super.a();
                b5b b5bVar2 = this.a;
                b5bVar2.q = true;
                b5bVar2.J = false;
                b5bVar2.K = true;
                b5bVar2.H = true;
                b5bVar2.c();
                break;
            case 2:
                b5b b5bVar3 = this.a;
                b5bVar3.q = true;
                b5bVar3.J = false;
                b5bVar3.H = true;
                b5bVar3.I = true;
                b5bVar3.k = bm.M(-14.0f);
                b5b b5bVar4 = this.a;
                b5bVar4.x = (short) 2000;
                b5bVar4.y = (short) 3000;
                b5bVar4.r = (byte) 16;
                b5bVar4.G = false;
                b5bVar4.N = 28;
                b5bVar4.P = gyb.vk;
                b5bVar4.c();
                break;
            case 3:
                i75 i75Var = new i75(50);
                this.a = i75Var;
                i75Var.N = 100;
                i75Var.L = false;
                i75Var.G = false;
                i75Var.J = true;
                i75Var.H = true;
                i75Var.I = false;
                i75Var.r = (byte) 4;
                i75Var.w = 0.98f;
                i75Var.v = 0.98f;
                i75Var.u = 0.98f;
                i75Var.c();
                break;
            case 4:
                b5b b5bVar5 = this.a;
                b5bVar5.q = true;
                b5bVar5.J = false;
                b5bVar5.H = true;
                b5bVar5.I = true;
                b5bVar5.k = bm.M(-14.0f);
                b5b b5bVar6 = this.a;
                b5bVar6.x = (short) 2000;
                b5bVar6.y = (short) 3000;
                b5bVar6.r = (byte) 16;
                b5bVar6.G = false;
                b5bVar6.N = 28;
                b5bVar6.P = gyb.vk;
                b5bVar6.c();
                break;
            default:
                super.a();
                b5b b5bVar7 = this.a;
                b5bVar7.q = true;
                b5bVar7.J = false;
                b5bVar7.K = true;
                b5bVar7.H = true;
                b5bVar7.c();
                break;
        }
    }

    @Override // c5b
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

    @Override // c5b, android.view.View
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
