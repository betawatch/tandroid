// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xma extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new xma());
    }

    public static sgc i(yt6 yt6Var, hlc hlcVar) {
        sgc L = sgc.L(xma.class);
        L.H = yt6Var;
        L.I = hlcVar;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yma ymaVar = (yma) view;
        Object obj = sgcVar.H;
        if (obj instanceof pa7) {
            ymaVar.f((pa7) obj, z);
        } else if (obj instanceof yt6) {
            yt6 yt6Var = (yt6) obj;
            ymaVar.setTag(yt6Var);
            ymaVar.f(yt6Var.e, z);
        }
        Object obj2 = sgcVar.I;
        if (obj2 instanceof hlc) {
            ymaVar.setNeedPlayMessageListener((hlc) obj2);
        }
        ymaVar.e(sgcVar.e, false);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d && sgcVar.H == sgcVar2.H;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        yma ymaVar = new yma(0, iwbVar, context);
        ymaVar.setCheckForButtonPress(true);
        return ymaVar;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d && sgcVar.H == sgcVar2.H;
    }
}
