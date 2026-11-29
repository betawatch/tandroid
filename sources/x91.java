// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x91 implements pfc, qfc, st7 {
    public final /* synthetic */ ka1 a;

    public /* synthetic */ x91(ka1 ka1Var) {
        this.a = ka1Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        return this.a.onInsetsInternal(view, t5dVar);
    }

    @Override // qfc
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = ebcVar.H;
        if (obj instanceof ha1) {
            this.a.a0(((ha1) obj).c, (ga1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((ebc) obj, (View) obj2);
    }
}
