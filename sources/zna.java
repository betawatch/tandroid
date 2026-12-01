// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zna extends koc {
    public final /* synthetic */ boa h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zna(boa boaVar, dbb dbbVar, long j, int i) {
        super(i, j, dbbVar);
        this.h = boaVar;
    }

    @Override // koc
    public final void a(ArrayList arrayList) {
        jla jlaVar;
        a87 messageObject;
        boa boaVar = this.h;
        eoa eoaVar = boaVar.G;
        int i = 0;
        while (true) {
            zma[] zmaVarArr = eoaVar.n0;
            if (i >= zmaVarArr.length) {
                jlaVar = null;
                break;
            }
            jla jlaVar2 = zmaVarArr[i].h;
            if (jlaVar2 != null && jlaVar2.getAdapter() == boaVar) {
                jlaVar = eoaVar.n0[i].h;
                break;
            }
            i++;
        }
        if (jlaVar != null) {
            for (int i2 = 0; i2 < jlaVar.getChildCount(); i2++) {
                View childAt = jlaVar.getChildAt(i2);
                if ((childAt instanceof ioa) && (messageObject = ((ioa) childAt).getMessageObject()) != null && messageObject.w4()) {
                    arrayList.add(Integer.valueOf(messageObject.l.id));
                }
            }
        }
    }

    @Override // koc
    public final boolean d(ArrayList arrayList, TL_stories.TL_stories_storyViews tL_stories_storyViews) {
        TL_stories.StoryItem storyItem;
        wab wabVar = this.h.s;
        ArrayList<TL_stories.StoryViews> arrayList2 = tL_stories_storyViews.views;
        wabVar.getClass();
        if (arrayList != null && arrayList2 != null) {
            boolean z = false;
            for (int i = 0; i < arrayList.size(); i++) {
                Integer num = (Integer) arrayList.get(i);
                num.getClass();
                if (i >= arrayList2.size()) {
                    break;
                }
                TL_stories.StoryViews storyViews = arrayList2.get(i);
                a87 a87Var = (a87) wabVar.j.get(num);
                if (a87Var != null && (storyItem = a87Var.l) != null) {
                    storyItem.views = storyViews;
                    z = true;
                }
            }
            if (z) {
                wabVar.x();
            }
        }
        return true;
    }
}
