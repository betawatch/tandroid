// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z19 implements gi3 {
    public final /* synthetic */ e a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ r09 c;

    public z19(r09 r09Var, e eVar, Context context) {
        this.c = r09Var;
        this.a = eVar;
        this.b = context;
    }

    @Override // gi3
    public final void k(ki3 ki3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(ki3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ki3Var.getDialogId(), new mgb(this.c));
        }
    }

    @Override // gi3
    public final boolean l() {
        return true;
    }

    @Override // gi3
    public final void r() {
        e eVar = this.a;
        egb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = O1.D(0, si3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = si3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new mgb(this.c), false);
    }

    @Override // gi3
    public final void o(ki3 ki3Var) {
    }

    @Override // gi3
    public final void v(ki3 ki3Var) {
    }

    @Override // gi3
    public final void w(ki3 ki3Var) {
    }
}
