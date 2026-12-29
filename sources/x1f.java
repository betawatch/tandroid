// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x1f extends h2f {
    public final /* synthetic */ so1 f2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1f(Activity activity, String str, String str2, g8c g8cVar, int i, qoc qocVar, so1 so1Var) {
        super(activity, str, str2, null, null, g8cVar, i, false, qocVar);
        this.f2 = so1Var;
    }

    @Override // h2f, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.f2.run();
    }
}
