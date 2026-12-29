// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w1f extends h2f {
    public final /* synthetic */ Runnable f2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1f(Activity activity, String str, String str2, CharSequence charSequence, ArrayList arrayList, g8c g8cVar, int i, boolean z, Runnable runnable) {
        super(activity, str, str2, charSequence, arrayList, g8cVar, i, z, null);
        this.f2 = runnable;
    }

    @Override // h2f, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.f2.run();
    }
}
