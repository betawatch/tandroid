// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xd3 {
    public static final hx7 l = new wp2(new p03((byte) 4));
    public n74 a;
    public xa3 b;
    public sv4 c;
    public final Context d;
    public final uef e;
    public sd3 f;
    public sd3 g;
    public volatile Thread h;
    public hsa i;
    public nz j;
    public Boolean k;

    public xd3(Context context, uef uefVar) {
        sd3 sd3Var = sd3.F0;
        this.d = context != null ? context.getApplicationContext() : null;
        this.e = uefVar;
        if (sd3Var == null) {
            sd3Var.getClass();
            rd3 rd3Var = new rd3(sd3Var);
            rd3Var.d(sd3Var);
            sd3Var = new sd3(rd3Var);
        }
        this.f = sd3Var;
        this.g = sd3Var;
        this.j = nz.i;
        if (sd3Var.A0 && context == null) {
            xjd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(sv4 sv4Var, sd3 sd3Var, o74[] o74VarArr) {
        int i = sv4Var.a;
        for (int i2 = 0; i2 < i; i2++) {
            s5c s5cVar = ((s5c[]) sv4Var.c)[i2];
            Map map = (Map) sd3Var.D0.get(i2);
            if (map != null && map.containsKey(s5cVar)) {
                Map map2 = (Map) sd3Var.D0.get(i2);
                if (map2 != null && map2.get(s5cVar) != null) {
                    fhc.d();
                    return;
                }
                o74VarArr[i2] = null;
            }
        }
    }

    public static void b(sv4 sv4Var, sd3 sd3Var, o74[] o74VarArr) {
        for (int i = 0; i < sv4Var.a; i++) {
            int i2 = ((int[]) sv4Var.b)[i];
            if (sd3Var.E0.get(i) || sd3Var.I.contains(Integer.valueOf(i2))) {
                o74VarArr[i] = null;
            }
        }
    }

    public static void c(sv4 sv4Var, sd3 sd3Var, o74[] o74VarArr) {
        int i = sv4Var.a;
        s5c[] s5cVarArr = (s5c[]) sv4Var.c;
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(s5cVarArr[i2], sd3Var, hashMap);
        }
        d((s5c) sv4Var.f, sd3Var, hashMap);
        for (int i3 = 0; i3 < i; i3++) {
            x5c x5cVar = (x5c) hashMap.get(Integer.valueOf(((int[]) sv4Var.b)[i3]));
            if (x5cVar != null) {
                r5c r5cVar = x5cVar.a;
                sq5 sq5Var = x5cVar.b;
                o74VarArr[i3] = (sq5Var.isEmpty() || s5cVarArr[i3].b(r5cVar) == -1) ? null : new o74(r5cVar, que.e(sq5Var));
            }
        }
    }

    public static void d(s5c s5cVar, sd3 sd3Var, HashMap hashMap) {
        for (int i = 0; i < s5cVar.a; i++) {
            x5c x5cVar = (x5c) sd3Var.H.get(s5cVar.a(i));
            if (x5cVar != null) {
                r5c r5cVar = x5cVar.a;
                x5c x5cVar2 = (x5c) hashMap.get(Integer.valueOf(r5cVar.c));
                if (x5cVar2 == null || (x5cVar2.b.isEmpty() && !x5cVar.b.isEmpty())) {
                    hashMap.put(Integer.valueOf(r5cVar.c), x5cVar);
                }
            }
        }
    }

    public static Pair e(o74[] o74VarArr, int i) {
        for (int i2 = 0; i2 < o74VarArr.length; i2++) {
            o74 o74Var = o74VarArr[i2];
            if (o74Var != null && o74Var.a.c == i) {
                return Pair.create(o74Var, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(np4 np4Var, yc9 yc9Var) {
        for (int i = 0; i < yc9Var.d; i++) {
            for (int i2 = 0; i2 < np4Var.c.size(); i2++) {
                if (((c16) np4Var.c.get(i2)).b.equals(yc9Var.get(i))) {
                    return i;
                }
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public static int g(np4 np4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(np4Var.d)) {
            return 4;
        }
        String h = h(str);
        String h2 = h(np4Var.d);
        if (h2 == null || h == null) {
            return (z && h2 == null) ? 1 : 0;
        }
        if (h2.startsWith(h) || h.startsWith(h2)) {
            return 3;
        }
        String str2 = egc.a;
        return h2.split("-", 2)[0].equals(h.split("-", 2)[0]) ? 2 : 0;
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean j(sd3 sd3Var, int i, np4 np4Var) {
        if ((i & 3584) == 0) {
            return false;
        }
        y5c y5cVar = sd3Var.w;
        if (y5cVar.c && (i & 2048) == 0) {
            return false;
        }
        if (y5cVar.b) {
            boolean z = (np4Var.R == 0 && np4Var.S == 0) ? false : true;
            boolean z2 = (i & 1024) != 0;
            if (z && !z2) {
                return false;
            }
        }
        return true;
    }

    public static o74 k(s5c s5cVar, int[][] iArr, sd3 sd3Var) {
        if (sd3Var.w.a != 2) {
            int i = 0;
            r5c r5cVar = null;
            qd3 qd3Var = null;
            for (int i2 = 0; i2 < s5cVar.a; i2++) {
                r5c a = s5cVar.a(i2);
                int[] iArr2 = iArr[i2];
                for (int i3 = 0; i3 < a.a; i3++) {
                    if (uv6.c(iArr2[i3], sd3Var.B0)) {
                        qd3 qd3Var2 = new qd3(a.d[i3], iArr2[i3]);
                        if (qd3Var != null) {
                            if (zp2.a.c(qd3Var2.b, qd3Var.b).c(qd3Var2.a, qd3Var.a).e() <= 0) {
                            }
                        }
                        r5cVar = a;
                        i = i3;
                        qd3Var = qd3Var2;
                    }
                }
            }
            if (r5cVar != null) {
                return new o74(r5cVar, i);
            }
        }
        return null;
    }

    public static Pair l(int i, sv4 sv4Var, int[][][] iArr, ud3 ud3Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccess;
        sv4 sv4Var2 = sv4Var;
        ArrayList arrayList = new ArrayList();
        int i3 = sv4Var2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ((int[]) sv4Var2.b)[i4]) {
                s5c s5cVar = ((s5c[]) sv4Var2.c)[i4];
                for (int i5 = 0; i5 < s5cVar.a; i5++) {
                    r5c a = s5cVar.a(i5);
                    yc9 k = ud3Var.k(i4, a, iArr[i4][i5]);
                    int i6 = a.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        vd3 vd3Var = (vd3) k.get(i7);
                        int a2 = vd3Var.a();
                        if (zArr[i7] || a2 == 0) {
                            i2 = i3;
                        } else {
                            if (a2 == 1) {
                                randomAccess = sq5.u(vd3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(vd3Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    vd3 vd3Var2 = (vd3) k.get(i8);
                                    int i9 = i3;
                                    if (vd3Var2.a() == 2 && vd3Var.b(vd3Var2)) {
                                        arrayList2.add(vd3Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccess = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccess);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            sv4Var2 = sv4Var;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((vd3) list.get(i10)).c;
        }
        vd3 vd3Var3 = (vd3) list.get(0);
        return Pair.create(new o74(vd3Var3.b, iArr2), Integer.valueOf(vd3Var3.a));
    }

    public final void i(a6c a6cVar) {
        if (a6cVar == null) {
            return;
        }
        if (a6cVar instanceof sd3) {
            this.g = (sd3) a6cVar;
            return;
        }
        rd3 rd3Var = new rd3(this.g);
        rd3Var.d(a6cVar);
        this.g = new sd3(rd3Var);
    }

    public final void m(a6c a6cVar) {
        if (a6cVar instanceof sd3) {
            n((sd3) a6cVar);
        }
        rd3 rd3Var = new rd3(this.f);
        rd3Var.d(a6cVar);
        n(new sd3(rd3Var));
    }

    public final void n(sd3 sd3Var) {
        boolean equals = this.f.equals(sd3Var);
        this.f = sd3Var;
        if (equals) {
            return;
        }
        if (sd3Var.A0 && this.d == null) {
            xjd.f("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        n74 n74Var = this.a;
        if (n74Var != null) {
            n74Var.h.c(10, sd3Var).b();
        }
    }
}
