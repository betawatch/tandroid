// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class wz9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new wz9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // xrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        xz9 xz9Var = (xz9) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        ty9 ty9Var = (ty9) yrcVar.I;
        ArrayList arrayList = xz9Var.H;
        xz9Var.a = mn0Var;
        xz9Var.R = ty9Var;
        xz9Var.c(mn0Var);
        if (mn0Var != null) {
            mn0 mn0Var2 = xz9Var.a;
            if (mn0Var2 != null) {
                TL_iv.PageBlock pageBlock = mn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (mn0Var.g == null) {
                mn0Var.g = new ld7();
            }
        }
        xz9Var.p();
        xz9Var.w.b();
        if (xz9Var.d0 >= arrayList.size()) {
            xz9Var.d0 = Math.max(0, arrayList.size() - 1);
        }
        xz9Var.e0 = 0.0f;
        xz9Var.b0.f(true, xz9Var.m() ? 1.0f : 0.0f);
        xz9Var.q(false);
        xz9Var.requestLayout();
        xz9Var.invalidate();
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        xz9 xz9Var = new xz9(context, z6cVar);
        xz9Var.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return xz9Var;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
