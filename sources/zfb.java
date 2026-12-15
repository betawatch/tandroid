// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zfb extends xfb {
    public final ArrayList C;

    public zfb(int i, ArrayList arrayList) {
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
                db7 db7Var = new db7(i, storyItem);
                db7Var.r0(false);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(Integer.valueOf(arrayList2.size()));
                this.C.add(arrayList3);
                arrayList2.add(db7Var);
                i3++;
            }
            i2++;
        }
        if (i3 > 0) {
            uv7.f(i).k(uv7.C5, this);
        }
    }

    @Override // xfb
    public final db7 f(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            return (db7) arrayList.get(i);
        }
        return null;
    }

    @Override // xfb
    public final int g() {
        return this.i.size();
    }

    @Override // xfb
    public final ArrayList h() {
        return new ArrayList(this.C);
    }

    @Override // xfb
    public final int i() {
        return this.i.size();
    }

    @Override // xfb
    public final boolean k() {
        return false;
    }

    @Override // xfb
    public final boolean l() {
        return false;
    }

    @Override // xfb
    public final boolean q(int i, List list, boolean z) {
        return false;
    }

    @Override // xfb
    public final boolean r(int i) {
        return false;
    }

    @Override // xfb
    public final void j() {
    }

    @Override // xfb
    public final void s() {
    }

    @Override // xfb
    public final void x() {
    }
}
