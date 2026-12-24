// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class z14 extends qye {
    public final y14 a;

    public z14(TextView textView) {
        this.a = new y14(textView);
    }

    @Override // qye
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(i04.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // qye
    public final void b(boolean z) {
        if (i04.j != null) {
            this.a.b(z);
        }
    }

    @Override // qye
    public final void c(boolean z) {
        boolean z2 = i04.j != null;
        y14 y14Var = this.a;
        if (z2) {
            y14Var.c(z);
        } else {
            y14Var.c = z;
        }
    }
}
