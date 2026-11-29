// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vf9 extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new vf9());
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        wf9 wf9Var = (wf9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ebcVar.H;
        int i = ebcVar.A;
        String str = (String) ebcVar.m;
        boolean z2 = ebcVar.e;
        wqb wqbVar = wf9Var.P;
        t49 t49Var = wf9Var.c;
        uf9 uf9Var = wf9Var.b0;
        if (uf9Var == null || wf9Var.a0 != stargiftattributepattern.document.id) {
            wf9Var.a0 = stargiftattributepattern.document.id;
            if (uf9Var != null) {
                uf9Var.o(t49Var);
            }
            uf9 uf9Var2 = new uf9(3, wf9Var.W, stargiftattributepattern.document);
            wf9Var.b0 = uf9Var2;
            asb.x(wf9Var, uf9Var2, brb.E8, wqbVar, PorterDuff.Mode.SRC_IN);
        }
        if (t49Var.isAttachedToWindow()) {
            wf9Var.b0.b(t49Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = hm.u1(charSequence, str, wqbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new bbc(hm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        wf9Var.j(charSequence, 0, wf9Var.b0);
        wf9Var.setChecked(z2);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new wf9(i, wqbVar, context);
    }
}
