// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zj3 extends fo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sl3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(sl3 sl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = sl3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = sl3Var;
                break;
        }
    }

    @Override // fo
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((sl3) obj).W4(f);
                break;
            default:
                sl3 sl3Var = this.c;
                sl3Var.J0 = f;
                ((View) obj).setTranslationY(sl3Var.K0 + f);
                sl3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        sl3 sl3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(sl3Var.O);
            default:
                return Float.valueOf(sl3Var.J0);
        }
    }
}
