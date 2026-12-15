// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y32 extends b6d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ cg9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override // b6d
    public final void a(int i, Object obj) {
        byte b = this.x;
        cg9 cg9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) cg9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((b7d) cg9Var).d.G0(this, obj, i);
                break;
            default:
                ((c7d) cg9Var).F.presentFragment(new w0c(obj, null, true));
                break;
        }
    }

    @Override // b6d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((b7d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(cg9 cg9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = cg9Var;
    }
}
