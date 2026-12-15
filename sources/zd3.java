// default package

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zd3 implements cb4 {
    public static final int[] e = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final r37 f = new r37(new yc3((byte) 12));
    public static final r37 h = new r37(new yc3((byte) 13));
    public fi9 a;
    public ktf b = new ktf(17);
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
                za4 B = f.B(0);
                if (B == null) {
                    arrayList.add(new zn4());
                    break;
                } else {
                    arrayList.add(B);
                    break;
                }
            case 5:
                arrayList.add(new br4());
                break;
            case 6:
                arrayList.add(new ls6(this.b, 0));
                break;
            case 7:
                arrayList.add(new ao7(1));
                break;
            case 8:
                ktf ktfVar = this.b;
                int g = 512 | dv4.g(3);
                uu5 uu5Var = wu5.b;
                arrayList.add(new dv4(ktfVar, g, null, fi9.e, null));
                arrayList.add(new io7(this.b, ov7.p2));
                break;
            case 9:
                arrayList.add(new mz7());
                break;
            case 10:
                arrayList.add(new t69());
                break;
            case 11:
                if (this.a == null) {
                    uu5 uu5Var2 = wu5.b;
                    this.a = fi9.e;
                }
                arrayList.add(new kgc(1, 0, this.b, new u2c(0L), new qd(0, this.a, (byte) 6)));
                break;
            case 12:
                w6d w6dVar = new w6d();
                w6dVar.c = (byte) 0;
                w6dVar.d = -1L;
                w6dVar.f = -1;
                w6dVar.g = -1L;
                arrayList.add(w6dVar);
                break;
            case 14:
                arrayList.add(new em5(this.c ? 1 : 0, (byte) 1));
                break;
            case 15:
                za4 B2 = h.B(new Object[0]);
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
                arrayList.add(new em5(this.d ? 1 : 0, (byte) 0));
                break;
            case 21:
                arrayList.add(new ee0((byte) 0));
                break;
        }
    }

    @Override // cb4
    public final synchronized za4[] f(Uri uri, Map map) {
        ArrayList arrayList;
        int[] iArr = e;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        int a = cwe.a((list == null || list.isEmpty()) ? null : (String) list.get(0));
        if (a != -1) {
            a(a, arrayList);
        }
        int b = cwe.b(uri);
        if (b != -1 && b != a) {
            a(b, arrayList);
        }
        for (int i = 0; i < 21; i++) {
            int i2 = iArr[i];
            if (i2 != a && i2 != b) {
                a(i2, arrayList);
            }
        }
        return (za4[]) arrayList.toArray(new za4[0]);
    }
}
