// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vp {
    public final int a;
    public final op b;
    public final lp c;
    public final String d;

    public vp(op opVar, lp lpVar, String str) {
        this.b = opVar;
        this.c = lpVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{opVar, lpVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vp)) {
            return false;
        }
        vp vpVar = (vp) obj;
        return y5i.a(this.b, vpVar.b) && y5i.a(this.c, vpVar.c) && y5i.a(this.d, vpVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
