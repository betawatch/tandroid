// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yb4 {
    public boolean a = true;
    public byte b = 0;
    public String c = "Ad";
    public boolean d = true;

    public final boolean equals(Object obj) {
        if (!(obj instanceof yb4)) {
            return false;
        }
        yb4 yb4Var = (yb4) obj;
        return this.a == yb4Var.a && this.b == yb4Var.b && this.d == yb4Var.d && TextUtils.equals(this.c, yb4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b * 7) + ((this.a ? 1 : 0) * 31) + (this.d ? 1 : 0) + 2;
    }
}
