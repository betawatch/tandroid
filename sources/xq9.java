// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xq9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new xq9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        yq9 yq9Var = (yq9) view;
        yq9Var.set((TL_iv.RichMessage) yfcVar.H);
        yq9Var.setTranslationLoading(yfcVar.e);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d && yfcVar.H == yfcVar2.H && yfcVar.e == yfcVar2.e;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        yq9 yq9Var = new yq9(i, nvbVar, context);
        yq9Var.setPadding(ul.M(20.0f), 0, ul.M(20.0f), ul.M(16.0f));
        return yq9Var;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }
}
