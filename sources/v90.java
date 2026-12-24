// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class v90 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public x90 g;
    public wa0 h;
    public va0 i;
    public aa0 j;
    public List k;
    public int l;
    public byte m;

    public final w90 a() {
        String str;
        String str2;
        x90 x90Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (x90Var = this.g) != null) {
            return new w90(str, str2, this.c, this.d, this.e, this.f, x90Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        cub.b(xu2.m("Missing required properties:", sb));
        return null;
    }
}
