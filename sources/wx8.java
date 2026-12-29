// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx8 implements g05, sg9, gj5 {
    public final /* synthetic */ xx8 a;

    public /* synthetic */ wx8(xx8 xx8Var) {
        this.a = xx8Var;
    }

    @Override // gj5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.i0();
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        xx8 xx8Var = this.a;
        if (i < xx8Var.r || i >= xx8Var.s) {
            return false;
        }
        if (!xx8Var.H) {
            throw null;
        }
        xx8Var.h0(Long.valueOf(xx8Var.getMessagesController().C0.keyAt(i - xx8Var.r)), view);
        return true;
    }

    @Override // g05
    public final Object k(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(yle.q1(0.12f, yle.v0(null, yle.j7, false)));
        }
        return null;
    }
}
