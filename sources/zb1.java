// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zb1 implements iyc, jyc, x78 {
    public final /* synthetic */ mc1 a;

    public /* synthetic */ zb1(mc1 mc1Var) {
        this.a = mc1Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        return this.a.onInsetsInternal(view, rqdVar);
    }

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = htcVar.H;
        if (obj instanceof jc1) {
            this.a.h0(((jc1) obj).c, (ic1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.q0((htc) obj, (View) obj2);
    }
}
