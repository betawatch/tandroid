// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wb extends j3b {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wb(Context context, byte b) {
        super(context);
        this.r = b;
    }

    @Override // j3b
    public final void a() {
        switch (this.r) {
            case 0:
                super.a();
                i3b i3bVar = this.a;
                i3bVar.q = true;
                i3bVar.J = false;
                i3bVar.K = true;
                i3bVar.H = true;
                i3bVar.c();
                break;
            case 1:
                super.a();
                i3b i3bVar2 = this.a;
                i3bVar2.q = true;
                i3bVar2.J = false;
                i3bVar2.K = true;
                i3bVar2.H = true;
                i3bVar2.c();
                break;
            case 2:
                i3b i3bVar3 = this.a;
                i3bVar3.q = true;
                i3bVar3.J = false;
                i3bVar3.H = true;
                i3bVar3.I = true;
                i3bVar3.k = nm.M(-14.0f);
                i3b i3bVar4 = this.a;
                i3bVar4.x = (short) 2000;
                i3bVar4.y = (short) 3000;
                i3bVar4.r = (byte) 16;
                i3bVar4.G = false;
                i3bVar4.N = 28;
                i3bVar4.P = aje.vk;
                i3bVar4.c();
                break;
            case 3:
                w85 w85Var = new w85(50);
                this.a = w85Var;
                w85Var.N = 100;
                w85Var.L = false;
                w85Var.G = false;
                w85Var.J = true;
                w85Var.H = true;
                w85Var.I = false;
                w85Var.r = (byte) 4;
                w85Var.w = 0.98f;
                w85Var.v = 0.98f;
                w85Var.u = 0.98f;
                w85Var.c();
                break;
            case 4:
                i3b i3bVar5 = this.a;
                i3bVar5.q = true;
                i3bVar5.J = false;
                i3bVar5.H = true;
                i3bVar5.I = true;
                i3bVar5.k = nm.M(-14.0f);
                i3b i3bVar6 = this.a;
                i3bVar6.x = (short) 2000;
                i3bVar6.y = (short) 3000;
                i3bVar6.r = (byte) 16;
                i3bVar6.G = false;
                i3bVar6.N = 28;
                i3bVar6.P = aje.vk;
                i3bVar6.c();
                break;
            default:
                super.a();
                i3b i3bVar7 = this.a;
                i3bVar7.q = true;
                i3bVar7.J = false;
                i3bVar7.K = true;
                i3bVar7.H = true;
                i3bVar7.c();
                break;
        }
    }

    @Override // j3b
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

    @Override // j3b, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r) {
            case 2:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
                break;
            case 3:
            default:
                super.onMeasure(i, i2);
                break;
            case 4:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
                break;
            case 5:
                super.onMeasure(i, i2);
                this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
                break;
        }
    }
}
