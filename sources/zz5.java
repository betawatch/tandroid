// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zz5 extends jb9 {
    public final /* synthetic */ Bitmap I;
    public final /* synthetic */ ue8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz5(ue8 ue8Var, Context context, a18 a18Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, a18Var, bitmap, null, null);
        this.J = ue8Var;
        this.I = bitmap2;
    }

    @Override // jb9
    public final void g(x11 x11Var) {
        int indexOf = x11.a.indexOf(x11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.I != null) {
            indexOf = i;
        }
        ue8 ue8Var = this.J;
        ue8Var.X0.b(indexOf);
        ue8Var.s(x11Var);
    }
}
