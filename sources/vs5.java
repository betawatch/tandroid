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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vs5 {
    public final vg3 a;
    public final ec3 b;
    public final ec3 c;
    public final h35 d;
    public final st5[] e;
    public final cx4[] f;
    public final zg3 g;
    public final ws5 h;
    public final v5e i;
    public final List j;
    public final ex8 l;
    public boolean m;
    public ck0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public ge4 s;
    public final zo4 k = new zo4((byte) 3);
    public byte[] n = ghe.b;
    public long t = -9223372036854775807L;

    public vs5(vg3 vg3Var, zg3 zg3Var, st5[] st5VarArr, cx4[] cx4VarArr, xv6 xv6Var, w6e w6eVar, h35 h35Var, List list, ex8 ex8Var) {
        this.a = vg3Var;
        this.g = zg3Var;
        this.h = zg3Var.y;
        this.e = st5VarArr;
        this.f = cx4VarArr;
        this.d = h35Var;
        this.j = list;
        this.l = ex8Var;
        cc3 cc3Var = (cc3) xv6Var.a;
        ec3 createDataSource = cc3Var.createDataSource();
        this.b = createDataSource;
        if (w6eVar != null) {
            createDataSource.addTransferListener(w6eVar);
        }
        this.c = cc3Var.createDataSource();
        this.i = new v5e("", cx4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < st5VarArr.length; i++) {
            if ((cx4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        v5e v5eVar = this.i;
        int[] f = wxg.f(arrayList);
        ts5 ts5Var = new ts5(0, v5eVar, f);
        ts5Var.h = ts5Var.e(v5eVar.d[f[0]]);
        this.s = ts5Var;
    }

    public static us5 f(ht5 ht5Var, long j, int i) {
        long j2 = ht5Var.k;
        t06 t06Var = ht5Var.s;
        int i2 = (int) (j - j2);
        t06 t06Var2 = ht5Var.r;
        if (i2 == t06Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < t06Var.size()) {
                return new us5((ft5) t06Var.get(i), j, i);
            }
            return null;
        }
        et5 et5Var = (et5) t06Var2.get(i2);
        if (i == -1) {
            return new us5(et5Var, j, -1);
        }
        if (i < et5Var.y.size()) {
            return new us5((ft5) et5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < t06Var2.size()) {
            return new us5((ft5) t06Var2.get(i3), j + 1, -1);
        }
        if (t06Var.isEmpty()) {
            return null;
        }
        return new us5((ft5) t06Var.get(0), j + 1, 0);
    }

    public final hn6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zg3 zg3Var = this.g;
        yg3 yg3Var = (yg3) zg3Var.d.get(uri);
        st5 st5Var = yg3Var != null ? yg3Var.a : null;
        st5Var.getClass();
        HashMap hashMap = st5Var.b;
        int size = hashMap.size();
        jee it = f16.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (zg3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        ws5 ws5Var = this.h;
        if (ws5Var != null && ws5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new hn6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final zz6[] b(xs5 xs5Var, long j) {
        List list;
        vs5 vs5Var = this;
        xs5 xs5Var2 = xs5Var;
        int a = xs5Var2 == null ? -1 : vs5Var.i.a(xs5Var2.d);
        int length = vs5Var.s.length();
        zz6[] zz6VarArr = new zz6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = vs5Var.s.j(i);
            Uri b = vs5Var.e[j2].b();
            zg3 zg3Var = vs5Var.g;
            if (zg3Var.g(b)) {
                ht5 b2 = zg3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - zg3Var.P;
                Pair e = vs5Var.e(xs5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                t06 t06Var = b2.s;
                t06 t06Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || t06Var2.size() < i2) {
                    vv4 vv4Var = t06.b;
                    list = tq9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < t06Var2.size()) {
                        if (intValue != -1) {
                            et5 et5Var = (et5) t06Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(et5Var);
                            } else if (intValue < et5Var.y.size()) {
                                t06 t06Var3 = et5Var.y;
                                arrayList.addAll(t06Var3.subList(intValue, t06Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(t06Var2.subList(i2, t06Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < t06Var.size()) {
                            arrayList.addAll(t06Var.subList(intValue, t06Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                zz6VarArr[i] = new ss5(j3, list);
            } else {
                zz6VarArr[i] = zz6.z;
            }
            i++;
            vs5Var = this;
            xs5Var2 = xs5Var;
            z = false;
        }
        return zz6VarArr;
    }

    public final int c(xs5 xs5Var) {
        int i = xs5Var.I;
        if (i == -1) {
            return 1;
        }
        ht5 b = this.g.b(xs5Var.y, false);
        b.getClass();
        t06 t06Var = b.r;
        int i2 = (int) (xs5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        t06 t06Var2 = i2 < t06Var.size() ? ((et5) t06Var.get(i2)).y : b.s;
        if (i >= t06Var2.size()) {
            return 2;
        }
        ct5 ct5Var = (ct5) t06Var2.get(i);
        if (ct5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(oah.c(b.a, ct5Var.a)), xs5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        ge4 ge4Var = this.s;
        int length = ge4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = ge4Var.j(i2);
            st5[] st5VarArr = this.e;
            zg3 zg3Var = this.g;
            if (z) {
                if (!ge4Var.a(i2, j) && !zg3Var.e(j, st5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!ge4Var.a(i2, j) && !zg3Var.f(st5VarArr[j2], j)) {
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
    public final Pair e(xs5 xs5Var, boolean z, ht5 ht5Var, long j, long j2) {
        t06 t06Var;
        boolean z2 = true;
        if (xs5Var != null) {
            long j3 = xs5Var.s;
            int i = xs5Var.I;
            if (!z) {
                if (!xs5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = xs5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = ht5Var.u;
        long j5 = ht5Var.k;
        t06 t06Var2 = ht5Var.s;
        t06 t06Var3 = ht5Var.r;
        long j6 = j + j4;
        long j7 = (xs5Var == null || this.r) ? j2 : xs5Var.h;
        if (!ht5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + t06Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        zg3 zg3Var = this.g;
        int i2 = 0;
        if (zg3Var.O && xs5Var != null) {
            z2 = false;
        }
        int d = ghe.d(t06Var3, valueOf, z2);
        long j9 = d + j5;
        if (!zg3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!t06Var3.isEmpty()) {
                et5 et5Var = (et5) t06Var3.get(d);
                if (j8 < et5Var.e + et5Var.c) {
                    t06Var = et5Var.y;
                    while (true) {
                        if (i2 < t06Var.size()) {
                            break;
                        }
                        ct5 ct5Var = (ct5) t06Var.get(i2);
                        if (j8 >= ct5Var.e + ct5Var.c) {
                            i2++;
                        } else if (ct5Var.x) {
                            j9 += (t06Var != t06Var2 || t06Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            t06Var = t06Var2;
            while (true) {
                if (i2 < t06Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final rs5 g(Uri uri, int i, boolean z) {
        t05 t05Var = (t05) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) t05Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        kc3 kc3Var = new kc3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        cx4 cx4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        rs5 rs5Var = new rs5(this.c, kc3Var, 3, cx4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = ghe.b;
        }
        rs5Var.s = bArr2;
        return rs5Var;
    }
}
