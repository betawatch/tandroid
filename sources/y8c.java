// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y8c extends b21 implements e8c {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Ej));
    }

    @Override // e8c
    public final void updateColors() {
        a21 a21Var = this.d;
        if (a21Var != null) {
            try {
                int v0 = l8c.v0(null, l8c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    a21Var.setOuterColor(v0);
                    a21Var.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
