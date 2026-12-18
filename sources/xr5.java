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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xr5 {
    public final zf3 a;
    public final ib3 b;
    public final ib3 c;
    public final zzb d;
    public final us5[] e;
    public final ew4[] f;
    public final dg3 g;
    public final yr5 h;
    public final nkc i;
    public final List j;
    public final wv8 l;
    public boolean m;
    public fj0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public id4 s;
    public final ah3 k = new ah3((byte) 9);
    public byte[] n = ovc.b;
    public long t = -9223372036854775807L;

    public xr5(zf3 zf3Var, dg3 dg3Var, us5[] us5VarArr, ew4[] ew4VarArr, ha5 ha5Var, olc olcVar, zzb zzbVar, List list, wv8 wv8Var) {
        this.a = zf3Var;
        this.g = dg3Var;
        this.h = dg3Var.y;
        this.e = us5VarArr;
        this.f = ew4VarArr;
        this.d = zzbVar;
        this.j = list;
        this.l = wv8Var;
        gb3 gb3Var = (gb3) ha5Var.a;
        ib3 createDataSource = gb3Var.createDataSource();
        this.b = createDataSource;
        if (olcVar != null) {
            createDataSource.addTransferListener(olcVar);
        }
        this.c = gb3Var.createDataSource();
        this.i = new nkc("", ew4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < us5VarArr.length; i++) {
            if ((ew4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        nkc nkcVar = this.i;
        int[] f = bcf.f(arrayList);
        vr5 vr5Var = new vr5(0, nkcVar, f);
        vr5Var.h = vr5Var.e(nkcVar.d[f[0]]);
        this.s = vr5Var;
    }

    public static wr5 f(js5 js5Var, long j, int i) {
        long j2 = js5Var.k;
        uz5 uz5Var = js5Var.s;
        int i2 = (int) (j - j2);
        uz5 uz5Var2 = js5Var.r;
        if (i2 == uz5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < uz5Var.size()) {
                return new wr5((hs5) uz5Var.get(i), j, i);
            }
            return null;
        }
        gs5 gs5Var = (gs5) uz5Var2.get(i2);
        if (i == -1) {
            return new wr5(gs5Var, j, -1);
        }
        if (i < gs5Var.y.size()) {
            return new wr5((hs5) gs5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < uz5Var2.size()) {
            return new wr5((hs5) uz5Var2.get(i3), j + 1, -1);
        }
        if (uz5Var.isEmpty()) {
            return null;
        }
        return new wr5((hs5) uz5Var.get(0), j + 1, 0);
    }

    public final fm6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        dg3 dg3Var = this.g;
        cg3 cg3Var = (cg3) dg3Var.d.get(uri);
        us5 us5Var = cg3Var != null ? cg3Var.a : null;
        us5Var.getClass();
        HashMap hashMap = us5Var.b;
        int size = hashMap.size();
        xsc it = g06.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (dg3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        yr5 yr5Var = this.h;
        if (yr5Var != null && yr5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new fm6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final wy6[] b(zr5 zr5Var, long j) {
        List list;
        xr5 xr5Var = this;
        zr5 zr5Var2 = zr5Var;
        int a = zr5Var2 == null ? -1 : xr5Var.i.a(zr5Var2.d);
        int length = xr5Var.s.length();
        wy6[] wy6VarArr = new wy6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = xr5Var.s.j(i);
            Uri b = xr5Var.e[j2].b();
            dg3 dg3Var = xr5Var.g;
            if (dg3Var.g(b)) {
                js5 b2 = dg3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - dg3Var.P;
                Pair e = xr5Var.e(zr5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                uz5 uz5Var = b2.s;
                uz5 uz5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || uz5Var2.size() < i2) {
                    xu4 xu4Var = uz5.b;
                    list = hp9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < uz5Var2.size()) {
                        if (intValue != -1) {
                            gs5 gs5Var = (gs5) uz5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(gs5Var);
                            } else if (intValue < gs5Var.y.size()) {
                                uz5 uz5Var3 = gs5Var.y;
                                arrayList.addAll(uz5Var3.subList(intValue, uz5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(uz5Var2.subList(i2, uz5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < uz5Var.size()) {
                            arrayList.addAll(uz5Var.subList(intValue, uz5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                wy6VarArr[i] = new ur5(j3, list);
            } else {
                wy6VarArr[i] = wy6.z;
            }
            i++;
            xr5Var = this;
            zr5Var2 = zr5Var;
            z = false;
        }
        return wy6VarArr;
    }

    public final int c(zr5 zr5Var) {
        int i = zr5Var.I;
        if (i == -1) {
            return 1;
        }
        js5 b = this.g.b(zr5Var.y, false);
        b.getClass();
        uz5 uz5Var = b.r;
        int i2 = (int) (zr5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        uz5 uz5Var2 = i2 < uz5Var.size() ? ((gs5) uz5Var.get(i2)).y : b.s;
        if (i >= uz5Var2.size()) {
            return 2;
        }
        es5 es5Var = (es5) uz5Var2.get(i);
        if (es5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(oof.c(b.a, es5Var.a)), zr5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        id4 id4Var = this.s;
        int length = id4Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = id4Var.j(i2);
            us5[] us5VarArr = this.e;
            dg3 dg3Var = this.g;
            if (z) {
                if (!id4Var.a(i2, j) && !dg3Var.e(j, us5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!id4Var.a(i2, j) && !dg3Var.f(us5VarArr[j2], j)) {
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
    public final Pair e(zr5 zr5Var, boolean z, js5 js5Var, long j, long j2) {
        uz5 uz5Var;
        boolean z2 = true;
        if (zr5Var != null) {
            long j3 = zr5Var.s;
            int i = zr5Var.I;
            if (!z) {
                if (!zr5Var.b0) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = zr5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = js5Var.u;
        long j5 = js5Var.k;
        uz5 uz5Var2 = js5Var.s;
        uz5 uz5Var3 = js5Var.r;
        long j6 = j + j4;
        long j7 = (zr5Var == null || this.r) ? j2 : zr5Var.h;
        if (!js5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + uz5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        dg3 dg3Var = this.g;
        int i2 = 0;
        if (dg3Var.O && zr5Var != null) {
            z2 = false;
        }
        int d = ovc.d(uz5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!dg3Var.O) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!uz5Var3.isEmpty()) {
                gs5 gs5Var = (gs5) uz5Var3.get(d);
                if (j8 < gs5Var.e + gs5Var.c) {
                    uz5Var = gs5Var.y;
                    while (true) {
                        if (i2 < uz5Var.size()) {
                            break;
                        }
                        es5 es5Var = (es5) uz5Var.get(i2);
                        if (j8 >= es5Var.e + es5Var.c) {
                            i2++;
                        } else if (es5Var.x) {
                            j9 += (uz5Var != uz5Var2 || uz5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            uz5Var = uz5Var2;
            while (true) {
                if (i2 < uz5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final tr5 g(Uri uri, int i, boolean z) {
        uz4 uz4Var = (uz4) this.k.a;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) uz4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        ob3 ob3Var = new ob3(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        ew4 ew4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        tr5 tr5Var = new tr5(this.c, ob3Var, 3, ew4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = ovc.b;
        }
        tr5Var.s = bArr2;
        return tr5Var;
    }
}
