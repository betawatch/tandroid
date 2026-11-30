// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class zh9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new zh9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        ai9 ai9Var = (ai9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        gk9 gk9Var = (gk9) tacVar.I;
        mi9 mi9Var = ai9Var.d;
        boolean z2 = ai9Var.f != mk0Var;
        ai9Var.f = mk0Var;
        ai9Var.h = gk9Var;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            ai9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = uo9.r(pageblockdetails.title, null, true);
            if (!mk0Var.s) {
                mk0Var.s = true;
                mk0Var.r = r.length() == 0 || (uo9.q(0, r.length(), r) & 1) != 0;
            }
            mi9Var.setAutoBold(mk0Var.r);
            if (z2 || !String.valueOf(mi9Var.getText()).equals(uo9.l(pageblockdetails.title))) {
                mi9Var.setTextSilently(r);
                mi9Var.f();
            }
        }
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new ai9(context, kqbVar);
    }

    @Override // sac
    public final boolean f() {
        return false;
    }
}
