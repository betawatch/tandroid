// default package

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wk5 {
    public final hd3 a;
    public final g93 b;
    public final g93 c;
    public final mc9 d;
    public final tl5[] e;
    public final mr4[] f;
    public final ld3 g;
    public final xk5 h;
    public final f9c i;
    public final List j;
    public final vm8 l;
    public boolean m;
    public ii0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public f94 s;
    public final qj4 k = new qj4((byte) 3);
    public byte[] n = wjc.b;
    public long t = -9223372036854775807L;

    public wk5(hd3 hd3Var, ld3 ld3Var, tl5[] tl5VarArr, mr4[] mr4VarArr, p35 p35Var, hac hacVar, mc9 mc9Var, List list, vm8 vm8Var) {
        this.a = hd3Var;
        this.g = ld3Var;
        this.h = ld3Var.y;
        this.e = tl5VarArr;
        this.f = mr4VarArr;
        this.d = mc9Var;
        this.j = list;
        this.l = vm8Var;
        e93 e93Var = (e93) p35Var.a;
        g93 createDataSource = e93Var.createDataSource();
        this.b = createDataSource;
        if (hacVar != null) {
            createDataSource.addTransferListener(hacVar);
        }
        this.c = e93Var.createDataSource();
        this.i = new f9c("", mr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < tl5VarArr.length; i++) {
            if ((mr4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        f9c f9cVar = this.i;
        int[] e = kye.e(arrayList);
        uk5 uk5Var = new uk5(0, f9cVar, e);
        uk5Var.h = uk5Var.e(f9cVar.d[e[0]]);
        this.s = uk5Var;
    }

    public static vk5 f(il5 il5Var, long j, int i) {
        long j2 = il5Var.k;
        rs5 rs5Var = il5Var.s;
        int i2 = (int) (j - j2);
        rs5 rs5Var2 = il5Var.r;
        if (i2 == rs5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < rs5Var.size()) {
                return new vk5((gl5) rs5Var.get(i), j, i);
            }
            return null;
        }
        fl5 fl5Var = (fl5) rs5Var2.get(i2);
        if (i == -1) {
            return new vk5(fl5Var, j, -1);
        }
        if (i < fl5Var.y.size()) {
            return new vk5((gl5) fl5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < rs5Var2.size()) {
            return new vk5((gl5) rs5Var2.get(i3), j + 1, -1);
        }
        if (rs5Var.isEmpty()) {
            return null;
        }
        return new vk5((gl5) rs5Var.get(0), j + 1, 0);
    }

    public final re6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ld3 ld3Var = this.g;
        kd3 kd3Var = (kd3) ld3Var.d.get(uri);
        tl5 tl5Var = kd3Var != null ? kd3Var.a : null;
        tl5Var.getClass();
        HashMap hashMap = tl5Var.b;
        int size = hashMap.size();
        khc it = dt5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (ld3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        xk5 xk5Var = this.h;
        if (xk5Var != null && xk5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new re6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final rq6[] b(yk5 yk5Var, long j) {
        List list;
        wk5 wk5Var = this;
        yk5 yk5Var2 = yk5Var;
        int a = yk5Var2 == null ? -1 : wk5Var.i.a(yk5Var2.d);
        int length = wk5Var.s.length();
        rq6[] rq6VarArr = new rq6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = wk5Var.s.j(i);
            Uri b = wk5Var.e[j2].b();
            ld3 ld3Var = wk5Var.g;
            if (ld3Var.g(b)) {
                il5 b2 = ld3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - ld3Var.M;
                Pair e = wk5Var.e(yk5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                rs5 rs5Var = b2.s;
                rs5 rs5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || rs5Var2.size() < i2) {
                    ps5 ps5Var = rs5.b;
                    list = yf9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < rs5Var2.size()) {
                        if (intValue != -1) {
                            fl5 fl5Var = (fl5) rs5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(fl5Var);
                            } else if (intValue < fl5Var.y.size()) {
                                rs5 rs5Var3 = fl5Var.y;
                                arrayList.addAll(rs5Var3.subList(intValue, rs5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(rs5Var2.subList(i2, rs5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < rs5Var.size()) {
                            arrayList.addAll(rs5Var.subList(intValue, rs5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                rq6VarArr[i] = new tk5(j3, list);
            } else {
                rq6VarArr[i] = rq6.z;
            }
            i++;
            wk5Var = this;
            yk5Var2 = yk5Var;
            z = false;
        }
        return rq6VarArr;
    }

    public final int c(yk5 yk5Var) {
        int i = yk5Var.F;
        if (i == -1) {
            return 1;
        }
        il5 b = this.g.b(yk5Var.y, false);
        b.getClass();
        rs5 rs5Var = b.r;
        int i2 = (int) (yk5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        rs5 rs5Var2 = i2 < rs5Var.size() ? ((fl5) rs5Var.get(i2)).y : b.s;
        if (i >= rs5Var2.size()) {
            return 2;
        }
        dl5 dl5Var = (dl5) rs5Var2.get(i);
        if (dl5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(saf.c(b.a, dl5Var.a)), yk5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        f94 f94Var = this.s;
        int length = f94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = f94Var.j(i2);
            tl5[] tl5VarArr = this.e;
            ld3 ld3Var = this.g;
            if (z) {
                if (!f94Var.a(i2, j) && !ld3Var.e(j, tl5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!f94Var.a(i2, j) && !ld3Var.f(tl5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6 A[EDGE_INSN: B:58:0x00d6->B:60:0x00d6 BREAK  A[LOOP:0: B:44:0x00aa->B:48:0x00d3], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair e(yk5 yk5Var, boolean z, il5 il5Var, long j, long j2) {
        rs5 rs5Var;
        boolean z2 = true;
        if (yk5Var != null) {
            long j3 = yk5Var.s;
            int i = yk5Var.F;
            if (!z) {
                if (!yk5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = yk5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = il5Var.u;
        long j5 = il5Var.k;
        rs5 rs5Var2 = il5Var.s;
        rs5 rs5Var3 = il5Var.r;
        long j6 = j + j4;
        long j7 = (yk5Var == null || this.r) ? j2 : yk5Var.h;
        if (!il5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + rs5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        ld3 ld3Var = this.g;
        int i2 = 0;
        if (ld3Var.L && yk5Var != null) {
            z2 = false;
        }
        int d = wjc.d(rs5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!ld3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!rs5Var3.isEmpty()) {
                fl5 fl5Var = (fl5) rs5Var3.get(d);
                if (j8 < fl5Var.e + fl5Var.c) {
                    rs5Var = fl5Var.y;
                    while (true) {
                        if (i2 < rs5Var.size()) {
                            break;
                        }
                        dl5 dl5Var = (dl5) rs5Var.get(i2);
                        if (j8 >= dl5Var.e + dl5Var.c) {
                            i2++;
                        } else if (dl5Var.x) {
                            j9 += (rs5Var != rs5Var2 || rs5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            rs5Var = rs5Var2;
            while (true) {
                if (i2 < rs5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sk5 g(Uri uri, int i, boolean z) {
        su4 su4Var = (su4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) su4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        m93 m93Var = new m93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        mr4 mr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        sk5 sk5Var = new sk5(this.c, m93Var, 3, mr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = wjc.b;
        }
        sk5Var.s = bArr2;
        return sk5Var;
    }
}
