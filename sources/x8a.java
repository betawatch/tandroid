// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class x8a extends n1a {
    public ap9 f;
    public final /* synthetic */ k9a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8a(k9a k9aVar, Context context, w73 w73Var) {
        super(context, 13.0f, w73Var);
        this.h = k9aVar;
    }

    @Override // n1a
    public final void a(String str) {
        ap9 ap9Var = this.f;
        if (ap9Var != null) {
            ol.r(ap9Var);
        }
        this.f = new ap9(this, str, (byte) 28);
        boolean isEmpty = TextUtils.isEmpty(str);
        ap9 ap9Var2 = this.f;
        if (isEmpty) {
            ap9Var2.run();
        } else {
            ol.e3(ap9Var2, 300L);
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
