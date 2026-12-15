// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zd3 implements fb4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final v37 f = new v37(new yc3((byte) 12));
    public static final v37 h = new v37(new yc3((byte) 13));
    public ji9 a;
    public wtf b = new wtf(17);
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
                arrayList.add(new kk(1));
                break;
            case 4:
                cb4 B = f.B(0);
                if (B == null) {
                    arrayList.add(new co4());
                    break;
                } else {
                    arrayList.add(B);
                    break;
                }
            case 5:
                arrayList.add(new er4());
                break;
            case 6:
                arrayList.add(new os6(this.b, 0));
                break;
            case 7:
                arrayList.add(new eo7(1));
                break;
            case 8:
                wtf wtfVar = this.b;
                int g = 512 | gv4.g(3);
                xu5 xu5Var = zu5.b;
                arrayList.add(new gv4(wtfVar, g, null, ji9.e, null));
                arrayList.add(new mo7(this.b, sv7.p2));
                break;
            case 9:
                arrayList.add(new qz7());
                break;
            case 10:
                arrayList.add(new x69());
                break;
            case 11:
                if (this.a == null) {
                    xu5 xu5Var2 = zu5.b;
                    this.a = ji9.e;
                }
                arrayList.add(new tgc(1, 0, this.b, new e3c(0L), new qd(0, this.a, (byte) 6)));
                break;
            case 12:
                i7d i7dVar = new i7d();
                i7dVar.c = (byte) 0;
                i7dVar.d = -1L;
                i7dVar.f = -1;
                i7dVar.g = -1L;
                arrayList.add(i7dVar);
                break;
            case 14:
                arrayList.add(new hm5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                cb4 B2 = h.B(new Object[0]);
                if (B2 != null) {
                    arrayList.add(B2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new be0(0, this.b));
                break;
            case 17:
                arrayList.add(new in0((byte) 1));
                break;
            case 18:
                arrayList.add(new ee0((byte) 1));
                break;
            case 19:
                arrayList.add(new in0((byte) 0));
                break;
            case 20:
                arrayList.add(new hm5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new ee0((byte) 0));
                break;
        }
    }

    @Override // fb4
    public final synchronized cb4[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = owe.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = owe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (cb4[]) arrayList.toArray(new cb4[0]);
    }
}
