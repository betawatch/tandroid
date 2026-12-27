// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w54 extends csg {
    public final v54 a;

    public w54(TextView textView) {
        this.a = new v54(textView);
    }

    @Override // csg
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(f44.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // csg
    public final void b(boolean z) {
        if (f44.j != null) {
            this.a.b(z);
        }
    }

    @Override // csg
    public final void c(boolean z) {
        boolean z2 = f44.j != null;
        v54 v54Var = this.a;
        if (z2) {
            v54Var.c(z);
        } else {
            v54Var.c = z;
        }
    }
}
