// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w18 extends zf9 {
    public final /* synthetic */ sgb F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w18(sgb sgbVar, Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2, rm0 rm0Var) {
        super(context, m28Var, bitmap, bitmap2, rm0Var);
        this.F = sgbVar;
    }

    @Override // zf9
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        sgb sgbVar = this.F;
        sgbVar.e1.b(indexOf);
        sgbVar.s(u11Var);
    }
}
