// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xfb extends vfb {
    public final ArrayList C;

    public xfb(int i, ArrayList arrayList) {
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
                bb7 bb7Var = new bb7(i, storyItem);
                bb7Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(bb7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            sv7.f(i).k(sv7.C5, this);
        }
    }

    @Override // vfb
    public final bb7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (bb7) arrayList.get(i);
        }
        return null;
    }

    @Override // vfb
    public final int g() {
        return this.i.size();
    }

    @Override // vfb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // vfb
    public final int i() {
        return this.i.size();
    }

    @Override // vfb
    public final boolean k() {
        return false;
    }

    @Override // vfb
    public final boolean l() {
        return false;
    }

    @Override // vfb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // vfb
    public final boolean r(int i) {
        return false;
    }

    @Override // vfb
    public final void j() {
    }

    @Override // vfb
    public final void s() {
    }

    @Override // vfb
    public final void x() {
    }
}
