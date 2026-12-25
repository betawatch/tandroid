// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class v52 extends shd {
    public final /* synthetic */ byte x;
    public final /* synthetic */ tn9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v52(h11 h11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = h11Var;
    }

    @Override // shd
    public final void a(int i, Object obj) {
        byte b = this.x;
        tn9 tn9Var = this.y;
        switch (b) {
            case 0:
                my2 my2Var = ((w52) ((h11) tn9Var).f).R;
                if (my2Var != null) {
                    my2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((sid) tn9Var).d.N0(this, obj, i);
                break;
            default:
                ((tid) tn9Var).I.presentFragment(new y9c(obj, null, true));
                break;
        }
    }

    @Override // shd
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((sid) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v52(tn9 tn9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = tn9Var;
    }
}
