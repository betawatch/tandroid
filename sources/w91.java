// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w91 implements dkc, ekc, ux7 {
    public final /* synthetic */ ja1 a;

    public /* synthetic */ w91(ja1 ja1Var) {
        this.a = ja1Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        return this.a.onInsetsInternal(view, tadVar);
    }

    @Override // ekc
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = rfcVar.H;
        if (obj instanceof ga1) {
            this.a.a0(((ga1) obj).c, (fa1) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((rfc) obj, (View) obj2);
    }
}
