// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wh4 extends na {
    public CharSequence c;
    public xc7 d;
    public mrb e;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wh4)) {
            return false;
        }
        wh4 wh4Var = (wh4) obj;
        int i = wh4Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if ((i2 == 0 || i2 == 4 || i2 == 3 || i2 == 6) && !TextUtils.equals(this.c, wh4Var.c)) {
            return false;
        }
        int i3 = this.a;
        if (i3 == 2) {
            xc7 xc7Var = this.d;
            boolean z = xc7Var == null;
            xc7 xc7Var2 = wh4Var.d;
            if (z != (xc7Var2 == null)) {
                return false;
            }
            if (xc7Var != null && xc7Var.a != xc7Var2.a) {
                return false;
            }
        }
        if (i3 == 5) {
            mrb mrbVar = this.e;
            boolean z2 = mrbVar == null;
            mrb mrbVar2 = wh4Var.e;
            if (z2 != (mrbVar2 == null)) {
                return false;
            }
            if (mrbVar != null && mrbVar.filter.id != mrbVar2.filter.id) {
                return false;
            }
        }
        return true;
    }
}
