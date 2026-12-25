// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yxa implements we, os7 {
    public final /* synthetic */ a1b a;
    public final /* synthetic */ TL_stories.StoryItem b;

    public /* synthetic */ yxa(a1b a1bVar, TL_stories.StoryItem storyItem) {
        this.a = a1bVar;
        this.b = storyItem;
    }

    @Override // os7
    public final void a(String str) {
        this.a.E0(this.b, str);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(this.b);
        a1b a1bVar = this.a;
        e eVar = a1bVar.k1;
        eVar.getMessagesController().S1().r(arrayList, a1bVar.c1);
        b61.b0(eVar).Q(R.raw.ic_delete, 36, uo6.G(1, "StoriesDeleted", new Object[0])).j();
        a1bVar.E(false);
    }
}
