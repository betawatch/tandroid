// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vb extends w0b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // w0b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                v0b v0bVar = this.a;
                v0bVar.q = true;
                v0bVar.J = false;
                v0bVar.K = true;
                v0bVar.H = true;
                v0bVar.c();
                break;
            case 1:
                super.a();
                v0b v0bVar2 = this.a;
                v0bVar2.q = true;
                v0bVar2.J = false;
                v0bVar2.K = true;
                v0bVar2.H = true;
                v0bVar2.c();
                break;
            case 2:
                v0b v0bVar3 = this.a;
                v0bVar3.q = true;
                v0bVar3.J = false;
                v0bVar3.H = true;
                v0bVar3.I = true;
                v0bVar3.k = ol.M(-14.0f);
                v0b v0bVar4 = this.a;
                v0bVar4.x = (short) 2000;
                v0bVar4.y = (short) 3000;
                v0bVar4.r = (byte) 16;
                v0bVar4.G = false;
                v0bVar4.N = 28;
                v0bVar4.P = wtb.Dk;
                v0bVar4.c();
                break;
            case 3:
                t45 t45Var = new t45(50);
                this.a = t45Var;
                t45Var.N = 100;
                t45Var.L = false;
                t45Var.G = false;
                t45Var.J = true;
                t45Var.H = true;
                t45Var.I = false;
                t45Var.r = (byte) 4;
                t45Var.w = 0.98f;
                t45Var.v = 0.98f;
                t45Var.u = 0.98f;
                t45Var.c();
                break;
            case 4:
                v0b v0bVar5 = this.a;
                v0bVar5.q = true;
                v0bVar5.J = false;
                v0bVar5.H = true;
                v0bVar5.I = true;
                v0bVar5.k = ol.M(-14.0f);
                v0b v0bVar6 = this.a;
                v0bVar6.x = (short) 2000;
                v0bVar6.y = (short) 3000;
                v0bVar6.r = (byte) 16;
                v0bVar6.G = false;
                v0bVar6.N = 28;
                v0bVar6.P = wtb.Dk;
                v0bVar6.c();
                break;
            default:
                super.a();
                v0b v0bVar7 = this.a;
                v0bVar7.q = true;
                v0bVar7.J = false;
                v0bVar7.K = true;
                v0bVar7.H = true;
                v0bVar7.c();
                break;
        }
    }

    @Override // w0b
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

    @Override // w0b, android.view.View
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
