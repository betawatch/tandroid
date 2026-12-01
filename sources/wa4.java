// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wa4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (!(obj instanceof wa4)) {
            return false;
        }
        wa4 wa4Var = (wa4) obj;
        return this.a == wa4Var.a && this.b == wa4Var.b && this.d == wa4Var.d && TextUtils.equals(this.c, wa4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b * 7) + ((this.a ? 1 : 0) * 31) + (this.d ? 1 : 0) + 2;
    }
}
