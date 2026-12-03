// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w91 implements oic, pic, lw7 {
    public final /* synthetic */ ja1 a;

    public /* synthetic */ w91(ja1 ja1Var) {
        this.a = ja1Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = cecVar.H;
        if (obj instanceof ga1) {
            this.a.a0(((ga1) obj).c, (fa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((cec) obj, (View) obj2);
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        return this.a.onInsetsInternal(view, d9dVar);
    }
}
