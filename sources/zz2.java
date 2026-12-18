// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz2 implements i68, gk9 {
    public final /* synthetic */ n03 a;

    public /* synthetic */ zz2(n03 n03Var) {
        this.a = n03Var;
    }

    @Override // gk9
    public final boolean A() {
        return true;
    }

    @Override // gk9
    public final boolean E() {
        return false;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        this.a.q = cm.I0(codVar, false);
        return codVar;
    }

    @Override // gk9
    public final boolean S() {
        return false;
    }

    @Override // gk9
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        if (vk9Var != null) {
            n03 n03Var = this.a;
            c93 reactionsWindow = n03Var.P.getReactionsWindow();
            boolean contains = n03Var.o.contains(vk9Var.f);
            ArrayList arrayList = n03Var.o;
            if (!contains) {
                arrayList.add(vk9Var.f);
                if (n03Var.o.size() > 7) {
                    n03Var.o.remove(0);
                }
            } else if (arrayList.size() <= 1) {
                return;
            } else {
                n03Var.o.remove(vk9Var.f);
            }
            n03Var.P.setSelectedEmojis(n03Var.o);
            if (reactionsWindow != null) {
                y83 y83Var = reactionsWindow.m;
                n03Var.P.m(null, null, false);
                if (y83Var != null) {
                    y83Var.setSelectedReactions(n03Var.o);
                    y83Var.setRecentReactions(n03Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override // gk9
    public final void O() {
    }

    @Override // gk9
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
