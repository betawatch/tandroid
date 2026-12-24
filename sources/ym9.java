// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ym9 extends to9 {
    public final /* synthetic */ cn9 c;

    public ym9(cn9 cn9Var) {
        this.c = cn9Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 3;
    }

    @Override // zo9
    public final int b() {
        return this.c.S1.size() + 3;
    }

    @Override // zo9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        cn9 cn9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) cn9Var.S1.get(i - 3);
            rla rlaVar = (rla) view;
            rlaVar.setBoost(tL_myBoost);
            rlaVar.c(cn9Var.R1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            xr5 xr5Var = (xr5) view;
            xr5Var.setTextSize(15.0f);
            xr5Var.setPadding(0, 0, 0, cn.M(2.0f));
            xr5Var.setText(xo6.M0(2131753250, null));
            return;
        }
        if (i2 == 0) {
            bn9 bn9Var = (bn9) view;
            cn9Var.V1 = bn9Var;
            TLRPC.Chat chat = cn9Var.T1;
            vj6 vj6Var = bn9Var.e;
            try {
                SpannableStringBuilder W2 = cn.W2(xo6.G(nq0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder R2 = cn.R2(xo6.M0(2131753275, "BoostingReassignBoostTextLink"), l8c.Rc, 2, new vz0(cn9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(W2, "%3$s");
                W2.replace(indexOf, indexOf + 4, (CharSequence) R2);
                vj6Var.setText(W2, TextView.BufferType.EDITABLE);
                vj6Var.post(new ds7(bn9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        cn9 cn9Var = this.c;
        if (i == 0) {
            bn9 bn9Var = new bn9(context);
            bn9Var.a(cn9Var.R1, cn9Var.T1);
            view = bn9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new rla(context, true, false, cn9Var.K0, true) : new xr5(context, 22);
        } else {
            int i2 = l8c.U6;
            view = new qva(context, l8c.v0(null, i2, false), 0);
            n9c.h(i2, null, view);
        }
        return yz6.g(view, view, -1, -2);
    }
}
