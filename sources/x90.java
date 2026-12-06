// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x90 {
    public z90 a;
    public List b;
    public List c;
    public Boolean d;
    public s13 e;
    public List f;
    public int g;
    public byte h;

    public final y90 a() {
        z90 z90Var;
        if (this.h == 1 && (z90Var = this.a) != null) {
            return new y90(z90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        fpb.c(gu2.n("Missing required properties:", sb));
        return null;
    }
}
