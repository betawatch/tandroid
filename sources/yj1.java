// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yj1 extends h51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj1(yw8 yw8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = yw8Var;
    }

    @Override // h51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((yc2) obj).r2();
                break;
            case 1:
                ((yc2) obj).r2();
                break;
            default:
                ((yw8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yj1(yc2 yc2Var, yc2 yc2Var2, byte b) {
        super(yc2Var);
        this.k = b;
        this.l = yc2Var2;
    }
}
