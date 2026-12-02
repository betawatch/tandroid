// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yj1 extends h51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj1(zw8 zw8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = zw8Var;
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
                ((zw8) obj).invalidateSelf();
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
