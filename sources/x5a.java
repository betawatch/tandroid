// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x5a extends my9 {
    public ep9 f;
    public final /* synthetic */ k6a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5a(k6a k6aVar, Context context, g63 g63Var) {
        super(context, 13.0f, g63Var);
        this.h = k6aVar;
    }

    @Override // my9
    public final void a(String str) {
        ep9 ep9Var = this.f;
        if (ep9Var != null) {
            gl.r(ep9Var);
        }
        this.f = new ep9(this, str, (byte) 26);
        boolean isEmpty = TextUtils.isEmpty(str);
        ep9 ep9Var2 = this.f;
        if (isEmpty) {
            ep9Var2.run();
        } else {
            gl.e3(ep9Var2, 300L);
        }
        if (this.f != null) {
            k6a k6aVar = this.h;
            if (k6aVar.R) {
                return;
            }
            k6aVar.R = true;
            k6aVar.x.E();
            k6aVar.y.g1(0, -k6aVar.r.getPaddingTop());
        }
    }
}
