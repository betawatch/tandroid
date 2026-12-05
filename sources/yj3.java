// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yj3 extends fo {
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

    @Override // fo
    public final void c(Object obj, float f) {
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
