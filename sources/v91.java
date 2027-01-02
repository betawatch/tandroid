// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v91 implements vjf, wjf, vu7 {
    public final /* synthetic */ fa1 a;

    public /* synthetic */ v91(fa1 fa1Var) {
        this.a = fa1Var;
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = zefVar.H;
        if (obj instanceof ca1) {
            this.a.g0(((ca1) obj).c, (ba1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.r0((zef) obj, (View) obj2);
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        return this.a.onInsetsInternal(view, mbgVar);
    }
}
