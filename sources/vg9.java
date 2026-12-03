// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vg9 extends bw3 {
    public final /* synthetic */ wg9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg9(wg9 wg9Var, Context context, rtb rtbVar) {
        super(context, "", true, false, 1024, rtbVar);
        this.F = wg9Var;
    }

    @Override // bw3
    public final void b(Editable editable) {
        wg9 wg9Var = this.F;
        a61 a61Var = wg9Var.s;
        if (a61Var != null) {
            a61Var.setEnabled(wg9Var.d.optional || !TextUtils.isEmpty(wg9Var.n.getText()));
        }
    }
}
