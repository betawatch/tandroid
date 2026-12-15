// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class x14 extends zue {
    public final w14 a;

    public x14(TextView textView) {
        this.a = new w14(textView);
    }

    @Override // zue
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(f04.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // zue
    public final void b(boolean z) {
        if (f04.j != null) {
            this.a.b(z);
        }
    }

    @Override // zue
    public final void c(boolean z) {
        boolean z2 = f04.j != null;
        w14 w14Var = this.a;
        if (z2) {
            w14Var.c(z);
        } else {
            w14Var.c = z;
        }
    }
}
