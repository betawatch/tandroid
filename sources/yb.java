// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yb extends o3b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // o3b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                n3b n3bVar = this.a;
                n3bVar.q = true;
                n3bVar.J = false;
                n3bVar.K = true;
                n3bVar.H = true;
                n3bVar.c();
                break;
            case 1:
                super.a();
                n3b n3bVar2 = this.a;
                n3bVar2.q = true;
                n3bVar2.J = false;
                n3bVar2.K = true;
                n3bVar2.H = true;
                n3bVar2.c();
                break;
            case 2:
                n3b n3bVar3 = this.a;
                n3bVar3.q = true;
                n3bVar3.J = false;
                n3bVar3.H = true;
                n3bVar3.I = true;
                n3bVar3.k = bm.M(-14.0f);
                n3b n3bVar4 = this.a;
                n3bVar4.x = (short) 2000;
                n3bVar4.y = (short) 3000;
                n3bVar4.r = (byte) 16;
                n3bVar4.G = false;
                n3bVar4.N = 28;
                n3bVar4.P = nwb.Bk;
                n3bVar4.c();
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
                n3b n3bVar5 = this.a;
                n3bVar5.q = true;
                n3bVar5.J = false;
                n3bVar5.H = true;
                n3bVar5.I = true;
                n3bVar5.k = bm.M(-14.0f);
                n3b n3bVar6 = this.a;
                n3bVar6.x = (short) 2000;
                n3bVar6.y = (short) 3000;
                n3bVar6.r = (byte) 16;
                n3bVar6.G = false;
                n3bVar6.N = 28;
                n3bVar6.P = nwb.Bk;
                n3bVar6.c();
                break;
            default:
                super.a();
                n3b n3bVar7 = this.a;
                n3bVar7.q = true;
                n3bVar7.J = false;
                n3bVar7.K = true;
                n3bVar7.H = true;
                n3bVar7.c();
                break;
        }
    }

    @Override // o3b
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

    @Override // o3b, android.view.View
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
