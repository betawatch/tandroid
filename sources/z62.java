// default package

import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z62 extends due {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public z62(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 0;
        this.b = objArr;
        this.c = objArr2;
    }

    @Override // due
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

    @Override // due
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
                if ((obj3 instanceof lx4) && (obj4 instanceof lx4)) {
                    return ((lx4) obj3).d((lx4) obj4);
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
                return ((Long) ((ArrayList) obj2).get(i)).longValue() == ((v05) ((z05) obj).j1.get(i2)).a;
            case 4:
                di5 di5Var = (di5) obj;
                ArrayList arrayList = (ArrayList) obj2;
                if (i >= arrayList.size() || i2 >= di5Var.e.size()) {
                    return false;
                }
                return ((af2) arrayList.get(i)).equals(di5Var.e.get(i2));
            case 5:
                return Objects.equals(((ArrayList) obj2).get(i), ((zf9) obj).n.get(i2));
            case 6:
                return ((Long) ((ArrayList) obj2).get(i)).equals(((naa) obj).w0.get(i2));
            default:
                return ((qac) ((ArrayList) obj2).get(i)).a() == ((qac) ((pac) obj).c.get(i2)).a();
        }
    }

    @Override // due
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
                return ((z05) obj).j1.size();
            case 4:
                return ((di5) obj).e.size();
            case 5:
                return ((zf9) obj).n.size();
            case 6:
                return ((naa) obj).w0.size();
            default:
                return ((pac) obj).c.size();
        }
    }

    @Override // due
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
