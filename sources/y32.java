// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y32 extends d6d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ dg9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override // d6d
    public final void a(int i, Object obj) {
        byte b = this.x;
        dg9 dg9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) dg9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((d7d) dg9Var).d.G0(this, obj, i);
                break;
            default:
                ((e7d) dg9Var).F.presentFragment(new y0c(obj, null, true));
                break;
        }
    }

    @Override // d6d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((d7d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(dg9 dg9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = dg9Var;
    }
}
