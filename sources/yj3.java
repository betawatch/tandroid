// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yj3 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rl3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj3(rl3 rl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = rl3Var;
                super("viewPagerTranslation", (byte) 0);
                break;
            default:
                this.c = rl3Var;
                break;
        }
    }

    @Override // eo
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((rl3) obj).W4(f);
                break;
            default:
                rl3 rl3Var = this.c;
                rl3Var.J0 = f;
                ((View) obj).setTranslationY(rl3Var.K0 + f);
                rl3Var.b3();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        rl3 rl3Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(rl3Var.O);
            default:
                return Float.valueOf(rl3Var.J0);
        }
    }
}
