// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xb extends t2b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // t2b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                s2b s2bVar = this.a;
                s2bVar.q = true;
                s2bVar.J = false;
                s2bVar.K = true;
                s2bVar.H = true;
                s2bVar.c();
                break;
            case 1:
                super.a();
                s2b s2bVar2 = this.a;
                s2bVar2.q = true;
                s2bVar2.J = false;
                s2bVar2.K = true;
                s2bVar2.H = true;
                s2bVar2.c();
                break;
            case 2:
                s2b s2bVar3 = this.a;
                s2bVar3.q = true;
                s2bVar3.J = false;
                s2bVar3.H = true;
                s2bVar3.I = true;
                s2bVar3.k = ul.M(-14.0f);
                s2b s2bVar4 = this.a;
                s2bVar4.x = (short) 2000;
                s2bVar4.y = (short) 3000;
                s2bVar4.r = (byte) 16;
                s2bVar4.G = false;
                s2bVar4.N = 28;
                s2bVar4.P = svb.Bk;
                s2bVar4.c();
                break;
            case 3:
                j55 j55Var = new j55(50);
                this.a = j55Var;
                j55Var.N = 100;
                j55Var.L = false;
                j55Var.G = false;
                j55Var.J = true;
                j55Var.H = true;
                j55Var.I = false;
                j55Var.r = (byte) 4;
                j55Var.w = 0.98f;
                j55Var.v = 0.98f;
                j55Var.u = 0.98f;
                j55Var.c();
                break;
            case 4:
                s2b s2bVar5 = this.a;
                s2bVar5.q = true;
                s2bVar5.J = false;
                s2bVar5.H = true;
                s2bVar5.I = true;
                s2bVar5.k = ul.M(-14.0f);
                s2b s2bVar6 = this.a;
                s2bVar6.x = (short) 2000;
                s2bVar6.y = (short) 3000;
                s2bVar6.r = (byte) 16;
                s2bVar6.G = false;
                s2bVar6.N = 28;
                s2bVar6.P = svb.Bk;
                s2bVar6.c();
                break;
            default:
                super.a();
                s2b s2bVar7 = this.a;
                s2bVar7.q = true;
                s2bVar7.J = false;
                s2bVar7.K = true;
                s2bVar7.H = true;
                s2bVar7.c();
                break;
        }
    }

    @Override // t2b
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

    @Override // t2b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - ul.M(52.0f));
                break;
        }
    }
}
