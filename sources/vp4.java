// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vp4 extends na {
    public CharSequence c;
    public qp7 d;
    public n2c e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vp4)) {
            return false;
        }
        vp4 vp4Var = (vp4) obj;
        int i = vp4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, vp4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            qp7 qp7Var = this.d;
            boolean z = qp7Var == null;
            qp7 qp7Var2 = vp4Var.d;
            if (z != (qp7Var2 == null)) {
                return false;
            }
            if (qp7Var != null && qp7Var.a != qp7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            n2c n2cVar = this.e;
            boolean z2 = n2cVar == null;
            n2c n2cVar2 = vp4Var.e;
            if (z2 != (n2cVar2 == null)) {
                return false;
            }
            if (n2cVar != null && n2cVar.filter.id != n2cVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}
