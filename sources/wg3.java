// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wg3 implements uf4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final la7 f = new la7(new kf3((byte) 17));
    public static final la7 h = new la7(new kf3((byte) 18));
    public zp9 a;
    public ntf b = new ntf((byte) 18);
    public boolean c;
    public boolean d;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new f4());
                break;
            case 1:
                arrayList.add(new h4());
                break;
            case 2:
                arrayList.add(new ob(1));
                break;
            case 3:
                arrayList.add(new ll(1));
                break;
            case 4:
                rf4 p = f.p(0);
                if (p == null) {
                    arrayList.add(new ys4());
                    break;
                } else {
                    arrayList.add(p);
                    break;
                }
            case 5:
                arrayList.add(new cw4());
                break;
            case 6:
                arrayList.add(new hz6(this.b, 0));
                break;
            case 7:
                arrayList.add(new vu7(1));
                break;
            case 8:
                ntf ntfVar = this.b;
                int g = 512 | l05.g(3);
                zv4 zv4Var = x06.b;
                arrayList.add(new l05(ntfVar, g, null, zp9.e, null));
                arrayList.add(new dv7(this.b, 0 | v28.p2));
                break;
            case 9:
                arrayList.add(new u68());
                break;
            case 10:
                arrayList.add(new ke9());
                break;
            case 11:
                if (this.a == null) {
                    zv4 zv4Var2 = x06.b;
                    this.a = zp9.e;
                }
                arrayList.add(new gqc(1, 0, this.b, new kcc(0L), new re(0, this.a, (byte) 5)));
                break;
            case 12:
                xid xidVar = new xid();
                xidVar.c = (byte) 0;
                xidVar.d = -1L;
                xidVar.f = -1;
                xidVar.g = -1L;
                arrayList.add(xidVar);
                break;
            case 14:
                arrayList.add(new es5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                rf4 p2 = h.p(new Object[0]);
                if (p2 != null) {
                    arrayList.add(p2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new mf0(0, this.b));
                break;
            case 17:
                arrayList.add(new yo0((byte) 1));
                break;
            case 18:
                arrayList.add(new pf0((byte) 1));
                break;
            case 19:
                arrayList.add(new yo0((byte) 0));
                break;
            case 20:
                arrayList.add(new es5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new pf0((byte) 0));
                break;
        }
    }

    public final synchronized void b() {
    }

    @Override // uf4
    public final synchronized rf4[] e(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = n9f.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = n9f.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (rf4[]) arrayList.toArray(new rf4[0]);
    }
}
