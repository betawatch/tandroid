// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vk3 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ om3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk3(om3 om3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = om3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = om3Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((om3) obj).X4(f);
                break;
            default:
                om3 om3Var = this.c;
                om3Var.J0 = f;
                ((View) obj).setTranslationY(om3Var.K0 + f);
                om3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        om3 om3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(om3Var.O);
            default:
                return Float.valueOf(om3Var.J0);
        }
    }
}
