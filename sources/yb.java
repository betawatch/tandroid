// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yb extends v6b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // v6b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                u6b u6bVar = this.a;
                u6bVar.q = true;
                u6bVar.J = false;
                u6bVar.K = true;
                u6bVar.H = true;
                u6bVar.c();
                break;
            case 1:
                super.a();
                u6b u6bVar2 = this.a;
                u6bVar2.q = true;
                u6bVar2.J = false;
                u6bVar2.K = true;
                u6bVar2.H = true;
                u6bVar2.c();
                break;
            case 2:
                u6b u6bVar3 = this.a;
                u6bVar3.q = true;
                u6bVar3.J = false;
                u6bVar3.H = true;
                u6bVar3.I = true;
                u6bVar3.k = bm.M(-14.0f);
                u6b u6bVar4 = this.a;
                u6bVar4.x = (short) 2000;
                u6bVar4.y = (short) 3000;
                u6bVar4.r = (byte) 16;
                u6bVar4.G = false;
                u6bVar4.N = 28;
                u6bVar4.P = p0c.vk;
                u6bVar4.c();
                break;
            case 3:
                q75 q75Var = new q75(50);
                this.a = q75Var;
                q75Var.N = 100;
                q75Var.L = false;
                q75Var.G = false;
                q75Var.J = true;
                q75Var.H = true;
                q75Var.I = false;
                q75Var.r = (byte) 4;
                q75Var.w = 0.98f;
                q75Var.v = 0.98f;
                q75Var.u = 0.98f;
                q75Var.c();
                break;
            case 4:
                u6b u6bVar5 = this.a;
                u6bVar5.q = true;
                u6bVar5.J = false;
                u6bVar5.H = true;
                u6bVar5.I = true;
                u6bVar5.k = bm.M(-14.0f);
                u6b u6bVar6 = this.a;
                u6bVar6.x = (short) 2000;
                u6bVar6.y = (short) 3000;
                u6bVar6.r = (byte) 16;
                u6bVar6.G = false;
                u6bVar6.N = 28;
                u6bVar6.P = p0c.vk;
                u6bVar6.c();
                break;
            default:
                super.a();
                u6b u6bVar7 = this.a;
                u6bVar7.q = true;
                u6bVar7.J = false;
                u6bVar7.K = true;
                u6bVar7.H = true;
                u6bVar7.c();
                break;
        }
    }

    @Override // v6b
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

    @Override // v6b, android.view.View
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
