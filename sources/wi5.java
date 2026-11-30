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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wi5 {
    public final ub3 a;
    public final t73 b;
    public final t73 c;
    public final du8 d;
    public final tj5[] e;
    public final np4[] f;
    public final yb3 g;
    public final xi5 h;
    public final r5c i;
    public final List j;
    public final sj8 l;
    public boolean m;
    public kh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public p74 s;
    public final h44 k = new h44((byte) 5);
    public byte[] n = egc.b;
    public long t = -9223372036854775807L;

    public wi5(ub3 ub3Var, yb3 yb3Var, tj5[] tj5VarArr, np4[] np4VarArr, pdd pddVar, t6c t6cVar, du8 du8Var, List list, sj8 sj8Var) {
        this.a = ub3Var;
        this.g = yb3Var;
        this.h = yb3Var.y;
        this.e = tj5VarArr;
        this.f = np4VarArr;
        this.d = du8Var;
        this.j = list;
        this.l = sj8Var;
        r73 r73Var = (r73) pddVar.b;
        t73 createDataSource = r73Var.createDataSource();
        this.b = createDataSource;
        if (t6cVar != null) {
            createDataSource.addTransferListener(t6cVar);
        }
        this.c = r73Var.createDataSource();
        this.i = new r5c("", np4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < tj5VarArr.length; i++) {
            if ((np4VarArr[i].f & TLObject.FLAG_14) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        r5c r5cVar = this.i;
        int[] e = que.e(arrayList);
        ui5 ui5Var = new ui5(0, r5cVar, e);
        ui5Var.h = ui5Var.e(r5cVar.d[e[0]]);
        this.s = ui5Var;
    }

    public static vi5 f(ij5 ij5Var, long j, int i) {
        long j2 = ij5Var.k;
        sq5 sq5Var = ij5Var.s;
        int i2 = (int) (j - j2);
        sq5 sq5Var2 = ij5Var.r;
        if (i2 == sq5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < sq5Var.size()) {
                return new vi5((gj5) sq5Var.get(i), j, i);
            }
            return null;
        }
        fj5 fj5Var = (fj5) sq5Var2.get(i2);
        if (i == -1) {
            return new vi5(fj5Var, j, -1);
        }
        if (i < fj5Var.y.size()) {
            return new vi5((gj5) fj5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < sq5Var2.size()) {
            return new vi5((gj5) sq5Var2.get(i3), j + 1, -1);
        }
        if (sq5Var.isEmpty()) {
            return null;
        }
        return new vi5((gj5) sq5Var.get(0), j + 1, 0);
    }

    public final oc6 a(Uri uri) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        yb3 yb3Var = this.g;
        xb3 xb3Var = (xb3) yb3Var.d.get(uri);
        tj5 tj5Var = xb3Var != null ? xb3Var.a : null;
        tj5Var.getClass();
        HashMap hashMap = tj5Var.b;
        int size = hashMap.size();
        tdc it = er5.q(hashMap.values()).iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            if (yb3Var.e(elapsedRealtime, (Uri) it.next())) {
                i++;
            }
        }
        int length = this.s.length();
        xi5 xi5Var = this.h;
        if (xi5Var != null && xi5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new oc6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final no6[] b(yi5 yi5Var, long j) {
        List list;
        wi5 wi5Var = this;
        yi5 yi5Var2 = yi5Var;
        int a = yi5Var2 == null ? -1 : wi5Var.i.a(yi5Var2.d);
        int length = wi5Var.s.length();
        no6[] no6VarArr = new no6[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int j2 = wi5Var.s.j(i);
            Uri b = wi5Var.e[j2].b();
            yb3 yb3Var = wi5Var.g;
            if (yb3Var.g(b)) {
                ij5 b2 = yb3Var.b(b, z);
                b2.getClass();
                long j3 = b2.h - yb3Var.M;
                Pair e = wi5Var.e(yi5Var2, j2 != a ? true : z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                sq5 sq5Var = b2.s;
                sq5 sq5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 < 0 || sq5Var2.size() < i2) {
                    qq5 qq5Var = sq5.b;
                    list = yc9.e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < sq5Var2.size()) {
                        if (intValue != -1) {
                            fj5 fj5Var = (fj5) sq5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(fj5Var);
                            } else if (intValue < fj5Var.y.size()) {
                                sq5 sq5Var3 = fj5Var.y;
                                arrayList.addAll(sq5Var3.subList(intValue, sq5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(sq5Var2.subList(i2, sq5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < sq5Var.size()) {
                            arrayList.addAll(sq5Var.subList(intValue, sq5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                }
                no6VarArr[i] = new ti5(j3, list);
            } else {
                no6VarArr[i] = no6.z;
            }
            i++;
            wi5Var = this;
            yi5Var2 = yi5Var;
            z = false;
        }
        return no6VarArr;
    }

    public final int c(yi5 yi5Var) {
        int i = yi5Var.F;
        if (i == -1) {
            return 1;
        }
        ij5 b = this.g.b(yi5Var.y, false);
        b.getClass();
        sq5 sq5Var = b.r;
        int i2 = (int) (yi5Var.s - b.k);
        if (i2 < 0) {
            return 1;
        }
        sq5 sq5Var2 = i2 < sq5Var.size() ? ((fj5) sq5Var.get(i2)).y : b.s;
        if (i >= sq5Var2.size()) {
            return 2;
        }
        dj5 dj5Var = (dj5) sq5Var2.get(i);
        if (dj5Var.y) {
            return 0;
        }
        return Objects.equals(Uri.parse(w6f.c(b.a, dj5Var.a)), yi5Var.b.a) ? 1 : 2;
    }

    public final int d(long j, boolean z) {
        p74 p74Var = this.s;
        int length = p74Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = p74Var.j(i2);
            tj5[] tj5VarArr = this.e;
            yb3 yb3Var = this.g;
            if (z) {
                if (!p74Var.a(i2, j) && !yb3Var.e(j, tj5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!p74Var.a(i2, j) && !yb3Var.f(tj5VarArr[j2], j)) {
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
    public final Pair e(yi5 yi5Var, boolean z, ij5 ij5Var, long j, long j2) {
        sq5 sq5Var;
        boolean z2 = true;
        if (yi5Var != null) {
            long j3 = yi5Var.s;
            int i = yi5Var.F;
            if (!z) {
                if (!yi5Var.Y) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i));
                }
                if (i == -1) {
                    j3 = yi5Var.b();
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i != -1 ? i + 1 : -1));
            }
        }
        long j4 = ij5Var.u;
        long j5 = ij5Var.k;
        sq5 sq5Var2 = ij5Var.s;
        sq5 sq5Var3 = ij5Var.r;
        long j6 = j + j4;
        long j7 = (yi5Var == null || this.r) ? j2 : yi5Var.h;
        if (!ij5Var.o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + sq5Var3.size()), -1);
        }
        long j8 = j7 - j;
        Long valueOf = Long.valueOf(j8);
        yb3 yb3Var = this.g;
        int i2 = 0;
        if (yb3Var.L && yi5Var != null) {
            z2 = false;
        }
        int d = egc.d(sq5Var3, valueOf, z2);
        long j9 = d + j5;
        if (!yb3Var.L) {
            return new Pair(Long.valueOf(j9), -1);
        }
        if (d >= 0) {
            if (!sq5Var3.isEmpty()) {
                fj5 fj5Var = (fj5) sq5Var3.get(d);
                if (j8 < fj5Var.e + fj5Var.c) {
                    sq5Var = fj5Var.y;
                    while (true) {
                        if (i2 < sq5Var.size()) {
                            break;
                        }
                        dj5 dj5Var = (dj5) sq5Var.get(i2);
                        if (j8 >= dj5Var.e + dj5Var.c) {
                            i2++;
                        } else if (dj5Var.x) {
                            j9 += (sq5Var != sq5Var2 || sq5Var3.isEmpty()) ? 0L : 1L;
                            r3 = i2;
                        }
                    }
                }
            }
            sq5Var = sq5Var2;
            while (true) {
                if (i2 < sq5Var.size()) {
                }
                i2++;
            }
        }
        return new Pair(Long.valueOf(j9), Integer.valueOf(r3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final si5 g(Uri uri, int i, boolean z) {
        ts4 ts4Var = (ts4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ts4Var.remove(uri);
        if (bArr != null) {
            return null;
        }
        z73 z73Var = new z73(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        np4 np4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr2 = this.n;
        si5 si5Var = new si5(this.c, z73Var, 3, np4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr2 == null) {
            bArr2 = egc.b;
        }
        si5Var.s = bArr2;
        return si5Var;
    }
}
