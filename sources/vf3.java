// default package

import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vf3 {
    public final sn6 a;
    public final ira b;
    public final int[] c;
    public final int d;
    public final ec3 e;
    public final long f;
    public final bx8 g;
    public final tf3[] h;
    public ge4 i;
    public wa3 j;
    public int k;
    public ck0 l;
    public boolean m;

    public vf3(h61 h61Var, sn6 sn6Var, wa3 wa3Var, ira iraVar, int i, int[] iArr, ge4 ge4Var, int i2, ec3 ec3Var, long j, boolean z, tq9 tq9Var, bx8 bx8Var) {
        gt9 gt9Var;
        tf3[] tf3VarArr;
        mf4 h05Var;
        cx4 cx4Var;
        i61 i61Var;
        this.a = sn6Var;
        this.j = wa3Var;
        this.b = iraVar;
        this.c = iArr;
        this.i = ge4Var;
        this.d = i2;
        this.e = ec3Var;
        this.k = i;
        this.f = j;
        bx8 bx8Var2 = bx8Var;
        this.g = bx8Var2;
        long d = wa3Var.d(i);
        ArrayList a = a();
        this.h = new tf3[ge4Var.length()];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.h.length) {
            gt9 gt9Var2 = (gt9) a.get(ge4Var.j(i4));
            pj0 F = iraVar.F(gt9Var2.b);
            tf3[] tf3VarArr2 = this.h;
            pj0 pj0Var = F == null ? (pj0) gt9Var2.b.get(i3) : F;
            cx4 cx4Var2 = gt9Var2.a;
            String str = cx4Var2.s;
            if (!vt7.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    gt9Var = gt9Var2;
                    cx4Var = cx4Var2;
                    tf3VarArr = tf3VarArr2;
                    h05Var = new oz6((ceh) h61Var.c, !h61Var.b ? 3 : 1);
                } else if (Objects.equals(str, "image/jpeg")) {
                    h05Var = new zr5(1, (byte) 1);
                } else if (Objects.equals(str, "image/png")) {
                    h05Var = new vo0((byte) 1);
                } else {
                    int i5 = z ? 4 : 0;
                    gt9Var = gt9Var2;
                    tf3VarArr = tf3VarArr2;
                    h05Var = new h05((ceh) h61Var.c, (h61Var.b ? i5 : i5 | 32) | h05.g(3), null, tq9Var, bx8Var2);
                    cx4Var = cx4Var2;
                }
                i61Var = new i61(h05Var, i2, cx4Var);
                i61 i61Var2 = i61Var;
                long j2 = d;
                int i6 = i4;
                tf3VarArr[i6] = new tf3(j2, gt9Var, pj0Var, i61Var2, 0L, gt9Var.b());
                i4 = i6 + 1;
                bx8Var2 = bx8Var;
                d = j2;
                i3 = 0;
            } else if (h61Var.b) {
                h05Var = new oyb(((ceh) h61Var.c).Y(cx4Var2), cx4Var2);
            } else {
                i61Var = null;
                gt9Var = gt9Var2;
                tf3VarArr = tf3VarArr2;
                i61 i61Var22 = i61Var;
                long j22 = d;
                int i62 = i4;
                tf3VarArr[i62] = new tf3(j22, gt9Var, pj0Var, i61Var22, 0L, gt9Var.b());
                i4 = i62 + 1;
                bx8Var2 = bx8Var;
                d = j22;
                i3 = 0;
            }
            gt9Var = gt9Var2;
            cx4Var = cx4Var2;
            tf3VarArr = tf3VarArr2;
            i61Var = new i61(h05Var, i2, cx4Var);
            i61 i61Var222 = i61Var;
            long j222 = d;
            int i622 = i4;
            tf3VarArr[i622] = new tf3(j222, gt9Var, pj0Var, i61Var222, 0L, gt9Var.b());
            i4 = i622 + 1;
            bx8Var2 = bx8Var;
            d = j222;
            i3 = 0;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((ia) list.get(i)).c);
        }
        return arrayList;
    }

    public final tf3 b(int i) {
        tf3[] tf3VarArr = this.h;
        tf3 tf3Var = tf3VarArr[i];
        pj0 F = this.b.F(tf3Var.b.b);
        if (F == null || F.equals(tf3Var.c)) {
            return tf3Var;
        }
        tf3 tf3Var2 = new tf3(tf3Var.e, tf3Var.b, F, tf3Var.a, tf3Var.f, tf3Var.d);
        tf3VarArr[i] = tf3Var2;
        return tf3Var2;
    }
}
