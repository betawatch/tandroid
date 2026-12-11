// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y32 extends y3d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ xe9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override // y3d
    public final void a(int i, Object obj) {
        byte b = this.x;
        xe9 xe9Var = this.y;
        switch (b) {
            case 0:
                tv2 tv2Var = ((z32) ((uz0) xe9Var).f).O;
                if (tv2Var != null) {
                    tv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((y4d) xe9Var).d.G0(this, obj, i);
                break;
            default:
                ((z4d) xe9Var).F.presentFragment(new zyb(obj, null, true));
                break;
        }
    }

    @Override // y3d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((y4d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(xe9 xe9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = xe9Var;
    }
}
