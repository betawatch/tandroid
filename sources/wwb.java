// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wwb extends l01 implements bwb {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwb(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Kj));
    }

    @Override // bwb
    public final void updateColors() {
        k01 k01Var = this.d;
        if (k01Var != null) {
            try {
                int x0 = jwb.x0(null, jwb.Kj, false);
                if (x0 != this.e) {
                    this.e = x0;
                    k01Var.setOuterColor(x0);
                    k01Var.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
