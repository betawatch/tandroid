// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vb3 {
    public final String a;
    public final mr4 b;
    public final mr4 c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public vb3(String str, mr4 mr4Var, mr4 mr4Var2, int i, int i2) {
        q4f.f(i == 0 || i2 == 0);
        q4f.f(!TextUtils.isEmpty(str));
        this.a = str;
        mr4Var.getClass();
        this.b = mr4Var;
        mr4Var2.getClass();
        this.c = mr4Var2;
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
        return this.c.hashCode() + ((this.b.hashCode() + zt2.j((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
