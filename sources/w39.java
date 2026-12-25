// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w39 implements j45, kn9, vo5 {
    public final /* synthetic */ a49 a;

    public /* synthetic */ w39(a49 a49Var) {
        this.a = a49Var;
    }

    @Override // vo5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.h0();
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        a49 a49Var = this.a;
        if (i < a49Var.r || i >= a49Var.s) {
            return false;
        }
        if (!a49Var.H) {
            throw null;
        }
        a49Var.g0(Long.valueOf(a49Var.getMessagesController().C0.keyAt(i - a49Var.r)), view);
        return true;
    }

    @Override // j45
    public final Object l(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(d7c.q1(0.12f, d7c.v0(null, d7c.j7, false)));
        }
        return null;
    }
}
