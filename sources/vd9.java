// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vd9 extends ju3 {
    public final /* synthetic */ wd9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd9(wd9 wd9Var, Context context, kqb kqbVar) {
        super(context, "", true, false, 1024, kqbVar);
        this.F = wd9Var;
    }

    @Override // ju3
    public final void b(Editable editable) {
        wd9 wd9Var = this.F;
        d51 d51Var = wd9Var.s;
        if (d51Var != null) {
            d51Var.setEnabled(wd9Var.d.optional || !TextUtils.isEmpty(wd9Var.n.getText()));
        }
    }
}
