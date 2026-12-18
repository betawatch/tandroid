// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yb extends wcb {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // wcb
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                vcb vcbVar = this.a;
                vcbVar.q = true;
                vcbVar.J = false;
                vcbVar.K = true;
                vcbVar.H = true;
                vcbVar.c();
                break;
            case 1:
                super.a();
                vcb vcbVar2 = this.a;
                vcbVar2.q = true;
                vcbVar2.J = false;
                vcbVar2.K = true;
                vcbVar2.H = true;
                vcbVar2.c();
                break;
            case 2:
                vcb vcbVar3 = this.a;
                vcbVar3.q = true;
                vcbVar3.J = false;
                vcbVar3.H = true;
                vcbVar3.I = true;
                vcbVar3.k = cm.M(-14.0f);
                vcb vcbVar4 = this.a;
                vcbVar4.x = (short) 2000;
                vcbVar4.y = (short) 3000;
                vcbVar4.r = (byte) 16;
                vcbVar4.G = false;
                vcbVar4.N = 28;
                vcbVar4.P = j6c.vk;
                vcbVar4.c();
                break;
            case 3:
                wb5 wb5Var = new wb5(50);
                this.a = wb5Var;
                wb5Var.N = 100;
                wb5Var.L = false;
                wb5Var.G = false;
                wb5Var.J = true;
                wb5Var.H = true;
                wb5Var.I = false;
                wb5Var.r = (byte) 4;
                wb5Var.w = 0.98f;
                wb5Var.v = 0.98f;
                wb5Var.u = 0.98f;
                wb5Var.c();
                break;
            case 4:
                vcb vcbVar5 = this.a;
                vcbVar5.q = true;
                vcbVar5.J = false;
                vcbVar5.H = true;
                vcbVar5.I = true;
                vcbVar5.k = cm.M(-14.0f);
                vcb vcbVar6 = this.a;
                vcbVar6.x = (short) 2000;
                vcbVar6.y = (short) 3000;
                vcbVar6.r = (byte) 16;
                vcbVar6.G = false;
                vcbVar6.N = 28;
                vcbVar6.P = j6c.vk;
                vcbVar6.c();
                break;
            default:
                super.a();
                vcb vcbVar7 = this.a;
                vcbVar7.q = true;
                vcbVar7.J = false;
                vcbVar7.K = true;
                vcbVar7.H = true;
                vcbVar7.c();
                break;
        }
    }

    @Override // wcb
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

    @Override // wcb, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - cm.M(52.0f));
                break;
        }
    }
}
