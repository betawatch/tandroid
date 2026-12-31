// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws8 implements qx4, hb9, hg5 {
    public final /* synthetic */ xs8 a;

    public /* synthetic */ ws8(xs8 xs8Var) {
        this.a = xs8Var;
    }

    @Override // hg5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.f0();
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        xs8 xs8Var = this.a;
        if (i < xs8Var.r || i >= xs8Var.s) {
            return false;
        }
        if (!xs8Var.H) {
            throw null;
        }
        xs8Var.e0(Long.valueOf(xs8Var.getMessagesController().C0.keyAt(i - xs8Var.r)), view);
        return true;
    }

    @Override // qx4
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(ave.q1(0.12f, ave.v0(null, ave.j7, false)));
        }
        return null;
    }
}
