// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w18 extends zf9 {
    public final /* synthetic */ sgb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w18(sgb sgbVar, Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context, m28Var, bitmap, bitmap2, qm0Var);
        this.F = sgbVar;
    }

    @Override // zf9
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        sgb sgbVar = this.F;
        sgbVar.e1.b(indexOf);
        sgbVar.s(t11Var);
    }
}
