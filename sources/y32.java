// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y32 extends r5d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ zf9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override // r5d
    public final void a(int i, Object obj) {
        byte b = this.x;
        zf9 zf9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) zf9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((r6d) zf9Var).d.G0(this, obj, i);
                break;
            default:
                ((s6d) zf9Var).F.presentFragment(new p0c(obj, null, true));
                break;
        }
    }

    @Override // r5d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((r6d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(zf9 zf9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = zf9Var;
    }
}
