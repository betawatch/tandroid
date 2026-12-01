// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class yab extends wab {
    public final ArrayList C;

    public yab(int i, ArrayList arrayList) {
        super(i, 0L, 3, -1, null);
        this.C = new ArrayList();
        F(arrayList);
    }

    public final void F(ArrayList arrayList) {
        int i;
        ArrayList arrayList2 = this.i;
        arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = arrayList.size();
            i = this.c;
            if (i2 >= size) {
                break;
            }
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (storyItem != null) {
                storyItem.messageId = arrayList2.size();
                a87 a87Var = new a87(i, storyItem);
                a87Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(a87Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            nr7.f(i).k(nr7.A5, this);
        }
    }

    @Override // wab
    public final a87 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (a87) arrayList.get(i);
        }
        return null;
    }

    @Override // wab
    public final int g() {
        return this.i.size();
    }

    @Override // wab
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // wab
    public final int i() {
        return this.i.size();
    }

    @Override // wab
    public final boolean k() {
        return false;
    }

    @Override // wab
    public final boolean l() {
        return false;
    }

    @Override // wab
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // wab
    public final boolean r(int i) {
        return false;
    }

    @Override // wab
    public final void j() {
    }

    @Override // wab
    public final void s() {
    }

    @Override // wab
    public final void x() {
    }
}
