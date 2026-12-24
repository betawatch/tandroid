// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yya implements we, ct7 {
    public final /* synthetic */ a2b a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ yya(a2b a2bVar, TL_stories.StoryItem storyItem) {
        this.a = a2bVar;
        this.b = storyItem;
    }

    @Override // ct7
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        a2b a2bVar = this.a;
        e eVar = a2bVar.k1;
        eVar.getMessagesController().R1().r(arrayList, a2bVar.c1);
        d61.b0(eVar).Q(R.raw.ic_delete, 36, xo6.G(1, "StoriesDeleted", new Object[0])).j();
        a2bVar.E(false);
    }
}
