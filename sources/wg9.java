// default package

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class wg9 extends bw3 {
    public final /* synthetic */ xg9 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg9(xg9 xg9Var, Context context, stb stbVar) {
        super(context, "", true, false, 1024, stbVar);
        this.F = xg9Var;
    }

    @Override // bw3
    public final void b(Editable editable) {
        xg9 xg9Var = this.F;
        a61 a61Var = xg9Var.s;
        if (a61Var != null) {
            a61Var.setEnabled(xg9Var.d.optional || !TextUtils.isEmpty(xg9Var.n.getText()));
        }
    }
}
