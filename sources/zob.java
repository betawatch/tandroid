// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class zob extends fpb {
    public boolean C;
    public boolean D;
    public final String E;
    public int F;
    public final ArrayList G;
    public final ArrayList H;
    public int I;

    public zob(int i, long j, String str, rob robVar) {
        super(i, j, 4, -1, robVar);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = 0;
        this.E = str;
    }

    @Override // fpb
    public final void C(ArrayList arrayList, boolean z) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        qxc qxcVar = new qxc();
        qxcVar.order = new ArrayList<>();
        int i = this.c;
        qxcVar.bot = kq7.w1(i).s1(this.d);
        qxcVar.lang_code = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            vh7 f = f(num.intValue());
            if (f != null) {
                qxcVar.order.add(kq7.u5(f.l.media));
                arrayList2.add(f);
                arrayList3.add(num);
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(qxcVar, null);
        ArrayList arrayList4 = this.H;
        if (arrayList4.isEmpty()) {
            arrayList4.add(new ArrayList());
        }
        ((ArrayList) arrayList4.get(0)).clear();
        ((ArrayList) arrayList4.get(0)).addAll(arrayList3);
        ArrayList arrayList5 = this.i;
        arrayList5.clear();
        arrayList5.addAll(arrayList2);
    }

    public final void F(ArrayList arrayList) {
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.i;
            if (i >= arrayList2.size()) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList2.get(i);
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList.size()) {
                    break;
                }
                if (kq7.t0(vh7Var.l.media, (TLRPC.MessageMedia) arrayList.get(i2))) {
                    arrayList2.remove(i);
                    ArrayList arrayList3 = this.H;
                    if (!arrayList3.isEmpty() && vh7Var.i1() < ((ArrayList) arrayList3.get(0)).size()) {
                        ((ArrayList) arrayList3.get(0)).remove(vh7Var.i1());
                    }
                    i--;
                } else {
                    i2++;
                }
            }
            i++;
        }
        fxc fxcVar = new fxc();
        int i3 = this.c;
        fxcVar.bot = kq7.w1(i3).s1(this.d);
        fxcVar.lang_code = "";
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            fxcVar.media.add(kq7.u5((TLRPC.MessageMedia) arrayList.get(i4)));
        }
        ConnectionsManager.getInstance(i3).sendRequest(fxcVar, null);
        cpb cpbVar = this.q;
        an.r(cpbVar);
        an.h3(cpbVar);
    }

    public final void G(TLRPC.InputMedia inputMedia, q1c q1cVar) {
        ArrayList arrayList;
        vh7 vh7Var;
        int i1;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        int i = 0;
        while (true) {
            arrayList = this.i;
            if (i >= arrayList.size()) {
                vh7Var = null;
                i = 0;
                break;
            }
            vh7Var = (vh7) arrayList.get(i);
            if (inputMedia != null && (storyItem = vh7Var.l) != null && (messageMedia = storyItem.media) != null) {
                if (!(inputMedia instanceof TLRPC.TL_inputMediaPhoto)) {
                    if ((inputMedia instanceof TLRPC.TL_inputMediaDocument) && (document = messageMedia.document) != null && document.id == ((TLRPC.TL_inputMediaDocument) inputMedia).id.id) {
                        break;
                    }
                } else {
                    TLRPC.Photo photo = messageMedia.photo;
                    if (photo != null && photo.id == ((TLRPC.TL_inputMediaPhoto) inputMedia).id.id) {
                        break;
                    }
                }
            }
            i++;
        }
        ArrayList arrayList2 = this.H;
        if (vh7Var != null) {
            arrayList.remove(vh7Var);
            if (arrayList2.isEmpty()) {
                arrayList2.add(new ArrayList());
            }
            if (i > 0 && i < ((ArrayList) arrayList2.get(0)).size()) {
                ((ArrayList) arrayList2.get(0)).remove(i);
            }
        }
        vh7 vh7Var2 = new vh7(this.c, new xob(this, this.d, q1cVar));
        TLRPC.Message message = vh7Var2.k;
        if (vh7Var == null) {
            i1 = this.I;
            this.I = i1 + 1;
        } else {
            i1 = vh7Var.i1();
        }
        message.id = i1;
        vh7Var2.l.id = i1;
        vh7Var2.j = this;
        vh7Var2.s0(false);
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ArrayList());
        }
        ((ArrayList) arrayList2.get(0)).add(i, Integer.valueOf(vh7Var2.i1()));
        arrayList.add(i, vh7Var2);
        cpb cpbVar = this.q;
        an.r(cpbVar);
        an.h3(cpbVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H(Runnable runnable) {
        lxc lxcVar;
        if (this.C || this.D) {
            return false;
        }
        long j = this.d;
        String str = this.E;
        int i = this.c;
        if (str != null) {
            kxc kxcVar = new kxc();
            kxcVar.bot = kq7.w1(i).s1(j);
            kxcVar.lang_code = str;
            lxcVar = kxcVar;
        } else {
            lxc lxcVar2 = new lxc();
            lxcVar2.bot = kq7.w1(i).s1(j);
            lxcVar = lxcVar2;
        }
        this.C = true;
        this.F = ConnectionsManager.getInstance(i).sendRequest(lxcVar, new x3b(this, runnable, (byte) 13));
        return true;
    }

    public final void I(q1c q1cVar) {
        vh7 vh7Var = new vh7(this.c, new xob(this, this.d, q1cVar));
        TLRPC.Message message = vh7Var.k;
        int i = this.I;
        this.I = i + 1;
        message.id = i;
        vh7Var.l.id = i;
        vh7Var.j = this;
        vh7Var.s0(false);
        ArrayList arrayList = this.H;
        if (arrayList.isEmpty()) {
            arrayList.add(new ArrayList());
        }
        ((ArrayList) arrayList.get(0)).add(0, Integer.valueOf(vh7Var.i1()));
        this.i.add(0, vh7Var);
        cpb cpbVar = this.q;
        an.r(cpbVar);
        an.h3(cpbVar);
    }

    @Override // fpb
    public final vh7 f(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.i;
            if (i2 >= arrayList.size()) {
                return null;
            }
            if (((vh7) arrayList.get(i2)).i1() == i) {
                return (vh7) arrayList.get(i2);
            }
            i2++;
        }
    }

    @Override // fpb
    public final int g() {
        return this.i.size();
    }

    @Override // fpb
    public final ArrayList h() {
        return this.H;
    }

    @Override // fpb
    public final int i() {
        return this.i.size();
    }

    @Override // fpb
    public final boolean k() {
        return this.C;
    }

    @Override // fpb
    public final boolean l() {
        return false;
    }

    @Override // fpb
    public final boolean q(int i, List list, boolean z) {
        return H(null);
    }

    @Override // fpb
    public final boolean r(int i) {
        return false;
    }

    @Override // fpb
    public final void j() {
    }

    @Override // fpb
    public final void s() {
    }

    @Override // fpb
    public final void x() {
    }
}
