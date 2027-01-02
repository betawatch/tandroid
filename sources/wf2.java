// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf2 implements te, vjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag2 b;

    public /* synthetic */ wf2(ag2 ag2Var, byte b) {
        this.a = b;
        this.b = ag2Var;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.b.k0((zef) obj, (View) obj2);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        ag2 ag2Var = this.b;
        switch (b) {
            case 0:
                ag2Var.l0();
                break;
            case 1:
                ag2Var.finishFragment();
                break;
            default:
                ag2Var.l0();
                break;
        }
    }
}
