// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yvb extends b01 implements evb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yvb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Mj));
    }

    @Override // evb
    public final void updateColors() {
        a01 a01Var = this.d;
        if (a01Var != null) {
            try {
                int w0 = lvb.w0(null, lvb.Mj, false);
                if (w0 != this.e) {
                    this.e = w0;
                    a01Var.setOuterColor(w0);
                    a01Var.invalidate();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
