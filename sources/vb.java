// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                w0bVar3.k = pl.M(-14.0f);
                w0b w0bVar4 = this.a;
                w0bVar4.x = (short) 2000;
                w0bVar4.y = (short) 3000;
                w0bVar4.r = (byte) 16;
                w0bVar4.G = false;
                w0bVar4.N = 28;
                w0bVar4.P = wtb.Dk;
                w0bVar4.c();
                break;
            case 3:
                v45 v45Var = new v45(50);
                this.a = v45Var;
                v45Var.N = 100;
                v45Var.L = false;
                v45Var.G = false;
                v45Var.J = true;
                v45Var.H = true;
                v45Var.I = false;
                v45Var.r = (byte) 4;
                v45Var.w = 0.98f;
                v45Var.v = 0.98f;
                v45Var.u = 0.98f;
                v45Var.c();
                break;
            case 4:
                w0b w0bVar5 = this.a;
                w0bVar5.q = true;
                w0bVar5.J = false;
                w0bVar5.H = true;
                w0bVar5.I = true;
                w0bVar5.k = pl.M(-14.0f);
                w0b w0bVar6 = this.a;
                w0bVar6.x = (short) 2000;
                w0bVar6.y = (short) 3000;
                w0bVar6.r = (byte) 16;
                w0bVar6.G = false;
                w0bVar6.N = 28;
                w0bVar6.P = wtb.Dk;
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
