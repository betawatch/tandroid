// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ydb extends wdb {
    public final ArrayList C;

    public ydb(int i, ArrayList arrayList) {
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
                xa7 xa7Var = new xa7(i, storyItem);
                xa7Var.s0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(xa7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            yv7.f(i).k(yv7.G5, this);
        }
    }

    @Override // wdb
    public final xa7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (xa7) arrayList.get(i);
        }
        return null;
    }

    @Override // wdb
    public final int g() {
        return this.i.size();
    }

    @Override // wdb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // wdb
    public final int i() {
        return this.i.size();
    }

    @Override // wdb
    public final boolean k() {
        return false;
    }

    @Override // wdb
    public final boolean l() {
        return false;
    }

    @Override // wdb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // wdb
    public final boolean r(int i) {
        return false;
    }

    @Override // wdb
    public final void j() {
    }

    @Override // wdb
    public final void s() {
    }

    @Override // wdb
    public final void x() {
    }
}
