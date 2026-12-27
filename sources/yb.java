// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yb extends odb {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // odb
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                ndb ndbVar = this.a;
                ndbVar.q = true;
                ndbVar.J = false;
                ndbVar.K = true;
                ndbVar.H = true;
                ndbVar.c();
                break;
            case 1:
                super.a();
                ndb ndbVar2 = this.a;
                ndbVar2.q = true;
                ndbVar2.J = false;
                ndbVar2.K = true;
                ndbVar2.H = true;
                ndbVar2.c();
                break;
            case 2:
                ndb ndbVar3 = this.a;
                ndbVar3.q = true;
                ndbVar3.J = false;
                ndbVar3.H = true;
                ndbVar3.I = true;
                ndbVar3.k = an.M(-14.0f);
                ndb ndbVar4 = this.a;
                ndbVar4.x = (short) 2000;
                ndbVar4.y = (short) 3000;
                ndbVar4.r = (byte) 16;
                ndbVar4.G = false;
                ndbVar4.N = 28;
                ndbVar4.P = fqd.vk;
                ndbVar4.c();
                break;
            case 3:
                yc5 yc5Var = new yc5(50);
                this.a = yc5Var;
                yc5Var.N = 100;
                yc5Var.L = false;
                yc5Var.G = false;
                yc5Var.J = true;
                yc5Var.H = true;
                yc5Var.I = false;
                yc5Var.r = (byte) 4;
                yc5Var.w = 0.98f;
                yc5Var.v = 0.98f;
                yc5Var.u = 0.98f;
                yc5Var.c();
                break;
            case 4:
                ndb ndbVar5 = this.a;
                ndbVar5.q = true;
                ndbVar5.J = false;
                ndbVar5.H = true;
                ndbVar5.I = true;
                ndbVar5.k = an.M(-14.0f);
                ndb ndbVar6 = this.a;
                ndbVar6.x = (short) 2000;
                ndbVar6.y = (short) 3000;
                ndbVar6.r = (byte) 16;
                ndbVar6.G = false;
                ndbVar6.N = 28;
                ndbVar6.P = fqd.vk;
                ndbVar6.c();
                break;
            default:
                super.a();
                ndb ndbVar7 = this.a;
                ndbVar7.q = true;
                ndbVar7.J = false;
                ndbVar7.K = true;
                ndbVar7.H = true;
                ndbVar7.c();
                break;
        }
    }

    @Override // odb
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

    @Override // odb, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - an.M(52.0f));
                break;
        }
    }
}
