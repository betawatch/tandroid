// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wk1 extends e61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk1(l19 l19Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = l19Var;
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
                ((l19) obj).invalidateSelf();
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
