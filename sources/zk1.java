// default package

import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zk1 extends gq5 implements yk1 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final gq5[] g;

    public zk1(String str, int i, int i2, long j, long j2, gq5[] gq5VarArr) {
        super("CHAP");
        String str2;
        u4f.f(i <= i2);
        this.b = str;
        this.c = i;
        this.d = i2;
        int length = gq5VarArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            gq5 gq5Var = gq5VarArr[i3];
            if (gq5Var instanceof btb) {
                btb btbVar = (btb) gq5Var;
                ys5 ys5Var = btbVar.c;
                if (btbVar.a.equals("TIT2") && !ys5Var.isEmpty()) {
                    str2 = (String) ys5Var.get(0);
                    break;
                }
            }
            i3++;
        }
        if (str2 != null) {
            new j36(null, str2);
        }
        this.e = j;
        this.f = j2;
        this.g = gq5VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zk1.class != obj.getClass()) {
            return false;
        }
        zk1 zk1Var = (zk1) obj;
        return this.c == zk1Var.c && this.d == zk1Var.d && this.e == zk1Var.e && this.f == zk1Var.f && this.b.equals(zk1Var.b) && Arrays.equals(this.g, zk1Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
