// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y32 extends n3d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ be9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(pz0 pz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = pz0Var;
    }

    @Override // n3d
    public final void a(int i, Object obj) {
        byte b = this.x;
        be9 be9Var = this.y;
        switch (b) {
            case 0:
                pv2 pv2Var = ((z32) ((pz0) be9Var).f).O;
                if (pv2Var != null) {
                    pv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((m4d) be9Var).d.F0(this, obj, i);
                break;
            default:
                ((o4d) be9Var).F.presentFragment(new jyb(obj, null, true));
                break;
        }
    }

    @Override // n3d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((m4d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(be9 be9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = be9Var;
    }
}
