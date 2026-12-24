// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class x0a extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new x0a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // gtc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        y0a y0aVar = (y0a) view;
        nn0 nn0Var = (nn0) htcVar.H;
        uz9 uz9Var = (uz9) htcVar.I;
        ArrayList arrayList = y0aVar.H;
        y0aVar.a = nn0Var;
        y0aVar.R = uz9Var;
        y0aVar.c(nn0Var);
        if (nn0Var != null) {
            nn0 nn0Var2 = y0aVar.a;
            if (nn0Var2 != null) {
                TL_iv.PageBlock pageBlock = nn0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (nn0Var.g == null) {
                nn0Var.g = new ae7();
            }
        }
        y0aVar.p();
        y0aVar.w.b();
        if (y0aVar.d0 >= arrayList.size()) {
            y0aVar.d0 = Math.max(0, arrayList.size() - 1);
        }
        y0aVar.e0 = 0.0f;
        y0aVar.b0.f(true, y0aVar.m() ? 1.0f : 0.0f);
        y0aVar.q(false);
        y0aVar.requestLayout();
        y0aVar.invalidate();
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        y0a y0aVar = new y0a(context, h8cVar);
        y0aVar.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return y0aVar;
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }

    @Override // gtc
    public final boolean f() {
        return false;
    }
}
