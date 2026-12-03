// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vb3 {
    public final String a;
    public final dr4 b;
    public final dr4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public vb3(String str, dr4 dr4Var, dr4 dr4Var2, int i, int i2) {
        w2f.f(i == 0 || i2 == 0);
        w2f.f(!TextUtils.isEmpty(str));
        this.a = str;
        dr4Var.getClass();
        this.b = dr4Var;
        dr4Var2.getClass();
        this.c = dr4Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vb3.class != obj.getClass()) {
            return false;
        }
        vb3 vb3Var = (vb3) obj;
        return this.d == vb3Var.d && this.e == vb3Var.e && this.a.equals(vb3Var.a) && this.b.equals(vb3Var.b) && this.c.equals(vb3Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + wt2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
