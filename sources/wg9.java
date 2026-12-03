// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wg9 extends cw3 {
    public final /* synthetic */ xg9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg9(xg9 xg9Var, Context context, stb stbVar) {
        super(context, "", true, false, 1024, stbVar);
        this.F = xg9Var;
    }

    @Override // cw3
    public final void b(Editable editable) {
        xg9 xg9Var = this.F;
        b61 b61Var = xg9Var.s;
        if (b61Var != null) {
            b61Var.setEnabled(xg9Var.d.optional || !TextUtils.isEmpty(xg9Var.n.getText()));
        }
    }
}
