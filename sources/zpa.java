// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpa implements re, an7 {
    public final /* synthetic */ nsa a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ zpa(nsa nsaVar, TL_stories.StoryItem storyItem) {
        this.a = nsaVar;
        this.b = storyItem;
    }

    @Override // an7
    public final void a(String str) {
        this.a.F0(this.b, str);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        nsa nsaVar = this.a;
        e eVar = nsaVar.k1;
        eVar.getMessagesController().S1().r(arrayList, nsaVar.c1);
        v41.b0(eVar).Q(R.raw.ic_delete, 36, fj6.G(1, "StoriesDeleted", new Object[0])).j();
        nsaVar.E(false);
    }
}
