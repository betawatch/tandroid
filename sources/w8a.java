// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class w8a extends m1a {
    public zo9 f;
    public final /* synthetic */ j9a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8a(j9a j9aVar, Context context, w73 w73Var) {
        super(context, 13.0f, w73Var);
        this.h = j9aVar;
    }

    @Override // m1a
    public final void a(String str) {
        zo9 zo9Var = this.f;
        if (zo9Var != null) {
            ol.r(zo9Var);
        }
        this.f = new zo9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        zo9 zo9Var2 = this.f;
        if (isEmpty) {
            zo9Var2.run();
        } else {
            ol.e3(zo9Var2, 300L);
        }
        if (this.f != null) {
            j9a j9aVar = this.h;
            if (j9aVar.R) {
                return;
            }
            j9aVar.R = true;
            j9aVar.x.E();
            j9aVar.y.g1(0, -j9aVar.r.getPaddingTop());
        }
    }
}
