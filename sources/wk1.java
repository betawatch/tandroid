// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wk1 extends e61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk1(p09 p09Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = p09Var;
    }

    @Override // e61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((vd2) obj).q2();
                break;
            case 1:
                ((vd2) obj).q2();
                break;
            default:
                ((p09) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wk1(vd2 vd2Var, vd2 vd2Var2, byte b) {
        super(vd2Var);
        this.k = b;
        this.l = vd2Var2;
    }
}
