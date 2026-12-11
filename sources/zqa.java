// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zqa extends orc {
    public final /* synthetic */ bra h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqa(bra braVar, meb mebVar, long j, int i) {
        super(i, j, mebVar);
        this.h = braVar;
    }

    @Override // orc
    public final void a(ArrayList arrayList) {
        hoa hoaVar;
        ca7 messageObject;
        bra braVar = this.h;
        era eraVar = braVar.G;
        int i = 0;
        while (true) {
            ypa[] ypaVarArr = eraVar.n0;
            if (i >= ypaVarArr.length) {
                hoaVar = null;
                break;
            }
            hoa hoaVar2 = ypaVarArr[i].h;
            if (hoaVar2 != null && hoaVar2.getAdapter() == braVar) {
                hoaVar = eraVar.n0[i].h;
                break;
            }
            i++;
        }
        if (hoaVar != null) {
            for (int i2 = 0; i2 < hoaVar.getChildCount(); i2++) {
                View childAt = hoaVar.getChildAt(i2);
                if ((childAt instanceof hra) && (messageObject = ((hra) childAt).getMessageObject()) != null && messageObject.x4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // orc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        feb febVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        febVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                ca7 ca7Var = (ca7) febVar.j.get(num);
                if (ca7Var != null && (storyItem = ca7Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                febVar.x();
            }
        }
        return true;
    }
}
