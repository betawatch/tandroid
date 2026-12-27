// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z89 implements ql3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ s79 c;

    public z89(s79 s79Var, e eVar, Context context) {
        this.c = s79Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // ql3
    public final void k(ul3 ul3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(ul3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ul3Var.getDialogId(), new vob(this.c));
        }
    }

    @Override // ql3
    public final boolean l() {
        return true;
    }

    @Override // ql3
    public final void r() {
        e eVar = this.a;
        nob S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, cm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = cm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new vob(this.c), false);
    }

    @Override // ql3
    public final void o(ul3 ul3Var) {
    }

    @Override // ql3
    public final void u(ul3 ul3Var) {
    }

    @Override // ql3
    public final void v(ul3 ul3Var) {
    }
}
