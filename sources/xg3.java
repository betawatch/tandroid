// default package

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xg3 extends cte {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ fr4 b;

    public xg3(yg3 yg3Var, xg3 xg3Var) {
        this.b = yg3Var;
    }

    @Override // cte
    public final View b(int i) {
        byte b = this.a;
        fr4 fr4Var = this.b;
        switch (b) {
            case 0:
                Dialog dialog = ((yg3) fr4Var).w0;
                if (dialog != null) {
                    return dialog.findViewById(i);
                }
                return null;
            default:
                throw new IllegalStateException("Fragment " + fr4Var + " does not have a view");
        }
    }

    @Override // cte
    public final boolean c() {
        switch (this.a) {
            case 0:
                return ((yg3) this.b).A0;
            default:
                return false;
        }
    }

    public xg3(fr4 fr4Var) {
        this.b = fr4Var;
    }
}
