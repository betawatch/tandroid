// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class x8a extends n1a {
    public zo9 f;
    public final /* synthetic */ k9a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8a(k9a k9aVar, Context context, x73 x73Var) {
        super(context, 13.0f, x73Var);
        this.h = k9aVar;
    }

    @Override // n1a
    public final void a(String str) {
        zo9 zo9Var = this.f;
        if (zo9Var != null) {
            pl.r(zo9Var);
        }
        this.f = new zo9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        zo9 zo9Var2 = this.f;
        if (isEmpty) {
            zo9Var2.run();
        } else {
            pl.f3(zo9Var2, 300L);
        }
        if (this.f != null) {
            k9a k9aVar = this.h;
            if (k9aVar.R) {
                return;
            }
            k9aVar.R = true;
            k9aVar.x.E();
            k9aVar.y.g1(0, -k9aVar.r.getPaddingTop());
        }
    }
}
