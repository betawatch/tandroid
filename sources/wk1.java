// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wk1 extends e61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk1(n19 n19Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = n19Var;
    }

    @Override // e61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((yd2) obj).s2();
                break;
            case 1:
                ((yd2) obj).s2();
                break;
            default:
                ((n19) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wk1(yd2 yd2Var, yd2 yd2Var2, byte b) {
        super(yd2Var);
        this.k = b;
        this.l = yd2Var2;
    }
}
