// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yb extends a5b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // a5b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                z4b z4bVar = this.a;
                z4bVar.q = true;
                z4bVar.J = false;
                z4bVar.K = true;
                z4bVar.H = true;
                z4bVar.c();
                break;
            case 1:
                super.a();
                z4b z4bVar2 = this.a;
                z4bVar2.q = true;
                z4bVar2.J = false;
                z4bVar2.K = true;
                z4bVar2.H = true;
                z4bVar2.c();
                break;
            case 2:
                z4b z4bVar3 = this.a;
                z4bVar3.q = true;
                z4bVar3.J = false;
                z4bVar3.H = true;
                z4bVar3.I = true;
                z4bVar3.k = bm.M(-14.0f);
                z4b z4bVar4 = this.a;
                z4bVar4.x = (short) 2000;
                z4bVar4.y = (short) 3000;
                z4bVar4.r = (byte) 16;
                z4bVar4.G = false;
                z4bVar4.N = 28;
                z4bVar4.P = eyb.vk;
                z4bVar4.c();
                break;
            case 3:
                g75 g75Var = new g75(50);
                this.a = g75Var;
                g75Var.N = 100;
                g75Var.L = false;
                g75Var.G = false;
                g75Var.J = true;
                g75Var.H = true;
                g75Var.I = false;
                g75Var.r = (byte) 4;
                g75Var.w = 0.98f;
                g75Var.v = 0.98f;
                g75Var.u = 0.98f;
                g75Var.c();
                break;
            case 4:
                z4b z4bVar5 = this.a;
                z4bVar5.q = true;
                z4bVar5.J = false;
                z4bVar5.H = true;
                z4bVar5.I = true;
                z4bVar5.k = bm.M(-14.0f);
                z4b z4bVar6 = this.a;
                z4bVar6.x = (short) 2000;
                z4bVar6.y = (short) 3000;
                z4bVar6.r = (byte) 16;
                z4bVar6.G = false;
                z4bVar6.N = 28;
                z4bVar6.P = eyb.vk;
                z4bVar6.c();
                break;
            default:
                super.a();
                z4b z4bVar7 = this.a;
                z4bVar7.q = true;
                z4bVar7.J = false;
                z4bVar7.K = true;
                z4bVar7.H = true;
                z4bVar7.c();
                break;
        }
    }

    @Override // a5b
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

    @Override // a5b, android.view.View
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
