// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y32 extends f6d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ fg9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override // f6d
    public final void a(int i, Object obj) {
        byte b = this.x;
        fg9 fg9Var = this.y;
        switch (b) {
            case 0:
                fw2 fw2Var = ((z32) ((uz0) fg9Var).f).O;
                if (fw2Var != null) {
                    fw2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((f7d) fg9Var).d.G0(this, obj, i);
                break;
            default:
                ((g7d) fg9Var).F.presentFragment(new a1c(obj, null, true));
                break;
        }
    }

    @Override // f6d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((f7d) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y32(fg9 fg9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = fg9Var;
    }
}
