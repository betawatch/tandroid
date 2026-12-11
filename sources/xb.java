// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xb extends k3b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // k3b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                j3b j3bVar = this.a;
                j3bVar.q = true;
                j3bVar.J = false;
                j3bVar.K = true;
                j3bVar.H = true;
                j3bVar.c();
                break;
            case 1:
                super.a();
                j3b j3bVar2 = this.a;
                j3bVar2.q = true;
                j3bVar2.J = false;
                j3bVar2.K = true;
                j3bVar2.H = true;
                j3bVar2.c();
                break;
            case 2:
                j3b j3bVar3 = this.a;
                j3bVar3.q = true;
                j3bVar3.J = false;
                j3bVar3.H = true;
                j3bVar3.I = true;
                j3bVar3.k = am.M(-14.0f);
                j3b j3bVar4 = this.a;
                j3bVar4.x = (short) 2000;
                j3bVar4.y = (short) 3000;
                j3bVar4.r = (byte) 16;
                j3bVar4.G = false;
                j3bVar4.N = 28;
                j3bVar4.P = jwb.Bk;
                j3bVar4.c();
                break;
            case 3:
                n65 n65Var = new n65(50);
                this.a = n65Var;
                n65Var.N = 100;
                n65Var.L = false;
                n65Var.G = false;
                n65Var.J = true;
                n65Var.H = true;
                n65Var.I = false;
                n65Var.r = (byte) 4;
                n65Var.w = 0.98f;
                n65Var.v = 0.98f;
                n65Var.u = 0.98f;
                n65Var.c();
                break;
            case 4:
                j3b j3bVar5 = this.a;
                j3bVar5.q = true;
                j3bVar5.J = false;
                j3bVar5.H = true;
                j3bVar5.I = true;
                j3bVar5.k = am.M(-14.0f);
                j3b j3bVar6 = this.a;
                j3bVar6.x = (short) 2000;
                j3bVar6.y = (short) 3000;
                j3bVar6.r = (byte) 16;
                j3bVar6.G = false;
                j3bVar6.N = 28;
                j3bVar6.P = jwb.Bk;
                j3bVar6.c();
                break;
            default:
                super.a();
                j3b j3bVar7 = this.a;
                j3bVar7.q = true;
                j3bVar7.J = false;
                j3bVar7.K = true;
                j3bVar7.H = true;
                j3bVar7.c();
                break;
        }
    }

    @Override // k3b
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

    @Override // k3b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - am.M(52.0f));
                break;
        }
    }
}
