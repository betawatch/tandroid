// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e40 b;
    public final /* synthetic */ wx5 c;

    public /* synthetic */ z20(e40 e40Var, wx5 wx5Var, byte b) {
        this.a = b;
        this.b = e40Var;
        this.c = wx5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wx5 wx5Var = this.c;
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                wx5Var.v();
                e40Var.E0(1);
                break;
            case 1:
                wx5Var.v();
                e40Var.E0(2);
                break;
            case 2:
                wx5Var.v();
                e40Var.E0(4);
                break;
            case 3:
                wx5Var.v();
                e40Var.E0(7);
                break;
            default:
                e40Var.K0(true);
                os2.v(null, 2131753866, new j41((FrameLayout) e40Var.b, e40Var.K0), R.raw.saved_messages, 36);
                wx5Var.v();
                break;
        }
    }
}
