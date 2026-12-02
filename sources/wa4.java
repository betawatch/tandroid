// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
