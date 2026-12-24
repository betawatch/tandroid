// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x49 implements l45, ko9, zo5 {
    public final /* synthetic */ z49 a;

    public /* synthetic */ x49(z49 z49Var) {
        this.a = z49Var;
    }

    @Override // zo5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.h0();
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        z49 z49Var = this.a;
        if (i < z49Var.r || i >= z49Var.s) {
            return false;
        }
        if (!z49Var.H) {
            throw null;
        }
        z49Var.g0(Long.valueOf(z49Var.getMessagesController().C0.keyAt(i - z49Var.r)), view);
        return true;
    }

    @Override // l45
    public final Object l(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(l8c.q1(0.12f, l8c.v0(null, l8c.j7, false)));
        }
        return null;
    }
}
