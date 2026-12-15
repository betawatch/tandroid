// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z62 extends fue {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public z62(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override // fue
    public final boolean a(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj)[i];
                Object obj4 = ((Object[]) obj2)[i2];
                return obj3 == obj4 || ((obj3 instanceof Integer) && obj3.equals(obj4));
            case 1:
                return ((wm3) ((ym3) obj2).O.get(i)).a == ((wm3) ((ArrayList) obj).get(i2)).a;
            case 2:
            case 3:
            case 4:
                return true;
            case 5:
                return b(i, i2);
            case 6:
                return true;
            default:
                return false;
        }
    }

    @Override // fue
    public final boolean b(int i, int i2) {
        TLRPC.TL_contact tL_contact;
        String str;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Object obj3 = ((Object[]) obj2)[i];
                Object obj4 = ((Object[]) obj)[i2];
                if ((obj3 instanceof nx4) && (obj4 instanceof nx4)) {
                    return ((nx4) obj3).d((nx4) obj4);
                }
                if (obj3 != obj4) {
                    return (obj3 instanceof Integer) && obj3.equals(obj4);
                }
                return true;
            case 1:
                wm3 wm3Var = (wm3) ((ym3) obj).O.get(i);
                wm3 wm3Var2 = (wm3) ((ArrayList) obj2).get(i2);
                TLRPC.Dialog dialog = wm3Var.c;
                int i3 = wm3Var.a;
                int i4 = wm3Var2.a;
                TLRPC.Dialog dialog2 = wm3Var2.c;
                if (i3 == i4) {
                    if (i3 == 0) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && wm3Var.h == wm3Var2.h && wm3Var.f == wm3Var2.f && wm3Var.g == wm3Var2.g) {
                            return true;
                        }
                    } else if (i3 == 14) {
                        if (dialog != null && dialog2 != null && dialog.id == dialog2.id && dialog.isFolder == dialog2.isFolder) {
                            return true;
                        }
                    } else if (i3 == 4) {
                        TLRPC.RecentMeUrl recentMeUrl = wm3Var.d;
                        if (recentMeUrl != null && wm3Var2.d != null && (str = recentMeUrl.url) != null && str.equals(str)) {
                            return true;
                        }
                    } else if (i3 == 6) {
                        TLRPC.TL_contact tL_contact2 = wm3Var.e;
                        if (tL_contact2 != null && (tL_contact = wm3Var2.e) != null && tL_contact2.user_id == tL_contact.user_id) {
                            return true;
                        }
                    } else if (i3 == 5) {
                        if (wm3Var.j == wm3Var2.j) {
                            return true;
                        }
                    } else if (i3 != 10) {
                        return true;
                    }
                }
                return false;
            case 2:
                return ((Integer) ((ArrayList) obj2).get(i)).equals(((z34) obj).n.get(i2));
            case 3:
                return ((Long) ((ArrayList) obj2).get(i)).longValue() == ((x05) ((b15) obj).j1.get(i2)).a;
            case 4:
                fi5 fi5Var = (fi5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= fi5Var.e.size()) {
                    return false;
                }
                return ((af2) arrayList.get(i)).equals(fi5Var.e.get(i2));
            case 5:
                return Objects.equals(((ArrayList) obj2).get(i), ((bg9) obj).n.get(i2));
            case 6:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((paa) obj).w0.get(i2));
            default:
                return ((sac) ((ArrayList) obj2).get(i)).a() == ((sac) ((rac) obj).c.get(i2)).a();
        }
    }

    @Override // fue
    public final int c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ((Object[]) obj).length;
            case 1:
                return ((ArrayList) this.b).size();
            case 2:
                return ((z34) obj).n.size();
            case 3:
                return ((b15) obj).j1.size();
            case 4:
                return ((fi5) obj).e.size();
            case 5:
                return ((bg9) obj).n.size();
            case 6:
                return ((paa) obj).w0.size();
            default:
                return ((rac) obj).c.size();
        }
    }

    @Override // fue
    public final int d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
        }
        return ((ArrayList) obj).size();
    }

    public /* synthetic */ z62(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
