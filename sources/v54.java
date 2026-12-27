// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class v54 extends sqg {
    public final u54 a;

    public v54(TextView textView) {
        this.a = new u54(textView);
    }

    @Override // sqg
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(e44.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // sqg
    public final void b(boolean z) {
        if (e44.j != null) {
            this.a.b(z);
        }
    }

    @Override // sqg
    public final void c(boolean z) {
        boolean z2 = e44.j != null;
        u54 u54Var = this.a;
        if (z2) {
            u54Var.c(z);
        } else {
            u54Var.c = z;
        }
    }
}
