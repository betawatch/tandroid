// default package

import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x81 implements efc, ffc, it7 {
    public final /* synthetic */ k91 a;

    public /* synthetic */ x81(k91 k91Var) {
        this.a = k91Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        return this.a.onInsetsInternal(view, i5dVar);
    }

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        Object obj = tacVar.H;
        if (obj instanceof h91) {
            this.a.Y(((h91) obj).c, (g91) view);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((tac) obj, (View) obj2);
    }
}
