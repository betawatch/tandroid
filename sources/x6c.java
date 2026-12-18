// default package

import android.content.Context;
import java.util.HashSet;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x6c extends b11 implements c6c {
    public int e;
    public final /* synthetic */ f0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6c(f0 f0Var, Context context) {
        super(context);
        this.f = f0Var;
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Ej));
    }

    @Override // c6c
    public final void updateColors() {
        a11 a11Var = this.d;
        if (a11Var != null) {
            try {
                int v0 = j6c.v0(null, j6c.Ej, false);
                if (v0 != this.e) {
                    this.e = v0;
                    a11Var.setOuterColor(v0);
                    a11Var.invalidate();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
