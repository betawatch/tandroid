// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ws9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ws9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        xs9 xs9Var = (xs9) view;
        xs9Var.set((TL_iv.RichMessage) kicVar.H);
        xs9Var.setTranslationLoading(kicVar.e);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d && kicVar.H == kicVar2.H && kicVar.e == kicVar2.e;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        xs9 xs9Var = new xs9(i, cybVar, context);
        xs9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return xs9Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.d == kicVar2.d;
    }
}
