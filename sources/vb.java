// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vb extends x0b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // x0b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                w0b w0bVar = this.a;
                w0bVar.q = true;
                w0bVar.J = false;
                w0bVar.K = true;
                w0bVar.H = true;
                w0bVar.c();
                break;
            case 1:
                super.a();
                w0b w0bVar2 = this.a;
                w0bVar2.q = true;
                w0bVar2.J = false;
                w0bVar2.K = true;
                w0bVar2.H = true;
                w0bVar2.c();
                break;
            case 2:
                w0b w0bVar3 = this.a;
                w0bVar3.q = true;
                w0bVar3.J = false;
                w0bVar3.H = true;
                w0bVar3.I = true;
                w0bVar3.k = ol.M(-14.0f);
                w0b w0bVar4 = this.a;
                w0bVar4.x = (short) 2000;
                w0bVar4.y = (short) 3000;
                w0bVar4.r = (byte) 16;
                w0bVar4.G = false;
                w0bVar4.N = 28;
                w0bVar4.P = xtb.Dk;
                w0bVar4.c();
                break;
            case 3:
                u45 u45Var = new u45(50);
                this.a = u45Var;
                u45Var.N = 100;
                u45Var.L = false;
                u45Var.G = false;
                u45Var.J = true;
                u45Var.H = true;
                u45Var.I = false;
                u45Var.r = (byte) 4;
                u45Var.w = 0.98f;
                u45Var.v = 0.98f;
                u45Var.u = 0.98f;
                u45Var.c();
                break;
            case 4:
                w0b w0bVar5 = this.a;
                w0bVar5.q = true;
                w0bVar5.J = false;
                w0bVar5.H = true;
                w0bVar5.I = true;
                w0bVar5.k = ol.M(-14.0f);
                w0b w0bVar6 = this.a;
                w0bVar6.x = (short) 2000;
                w0bVar6.y = (short) 3000;
                w0bVar6.r = (byte) 16;
                w0bVar6.G = false;
                w0bVar6.N = 28;
                w0bVar6.P = xtb.Dk;
                w0bVar6.c();
                break;
            default:
                super.a();
                w0b w0bVar7 = this.a;
                w0bVar7.q = true;
                w0bVar7.J = false;
                w0bVar7.K = true;
                w0bVar7.H = true;
                w0bVar7.c();
                break;
        }
    }

    @Override // x0b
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

    @Override // x0b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ol.M(52.0f));
                break;
        }
    }
}
