// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z14 extends jve {
    public final y14 a;

    public z14(TextView textView) {
        this.a = new y14(textView);
    }

    @Override // jve
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(h04.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // jve
    public final void b(boolean z) {
        if (h04.j != null) {
            this.a.b(z);
        }
    }

    @Override // jve
    public final void c(boolean z) {
        boolean z2 = h04.j != null;
        y14 y14Var = this.a;
        if (z2) {
            y14Var.c(z);
        } else {
            y14Var.c = z;
        }
    }
}
