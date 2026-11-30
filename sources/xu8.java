// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xu8 implements tf3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ st8 c;

    public xu8(st8 st8Var, e eVar, Context context) {
        this.c = st8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // tf3
    public final void k(xf3 xf3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(xf3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xf3Var.getDialogId(), new a9b(this.c));
        }
    }

    @Override // tf3
    public final boolean m() {
        return true;
    }

    @Override // tf3
    public final void r() {
        e eVar = this.a;
        s8b O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, fg3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fg3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new a9b(this.c), false);
    }

    @Override // tf3
    public final void o(xf3 xf3Var) {
    }

    @Override // tf3
    public final void v(xf3 xf3Var) {
    }

    @Override // tf3
    public final void w(xf3 xf3Var) {
    }
}
