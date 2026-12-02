// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v91 implements oic, pic, lw7 {
    public final /* synthetic */ ia1 a;

    public /* synthetic */ v91(ia1 ia1Var) {
        this.a = ia1Var;
    }

    @Override // pic
    public final Boolean e(cec cecVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = cecVar.H;
        if (obj instanceof fa1) {
            this.a.a0(((fa1) obj).c, (ea1) view);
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
    public final e9d p0(View view, e9d e9dVar) {
        return this.a.onInsetsInternal(view, e9dVar);
    }
}
