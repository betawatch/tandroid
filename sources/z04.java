// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class z04 extends xvh {
    public final y04 a;

    public z04(TextView textView) {
        this.a = new y04(textView);
    }

    @Override // xvh
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(mz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // xvh
    public final void b(boolean z) {
        if (mz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // xvh
    public final void c(boolean z) {
        boolean z2 = mz3.j != null;
        y04 y04Var = this.a;
        if (z2) {
            y04Var.c(z);
        } else {
            y04Var.c = z;
        }
    }
}
