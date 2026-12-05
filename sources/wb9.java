// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wb9 extends sd9 {
    public final /* synthetic */ ac9 c;

    public wb9(ac9 ac9Var) {
        this.c = ac9Var;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 3;
    }

    @Override // yd9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        ac9 ac9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ac9Var.P1.get(i - 3);
            w9a w9aVar = (w9a) view;
            w9aVar.setBoost(tL_myBoost);
            w9aVar.c(ac9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            pj5 pj5Var = (pj5) view;
            pj5Var.setTextSize(15.0f);
            pj5Var.setPadding(0, 0, 0, pl.M(2.0f));
            pj5Var.setText(ag6.M0(2131753280, null));
            return;
        }
        if (i2 == 0) {
            zb9 zb9Var = (zb9) view;
            ac9Var.S1 = zb9Var;
            TLRPC.Chat chat = ac9Var.Q1;
            ya6 ya6Var = zb9Var.e;
            try {
                SpannableStringBuilder U2 = pl.U2(ag6.G(mo0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder P2 = pl.P2(ag6.M0(2131753305, "BoostingReassignBoostTextLink"), lvb.Xc, 2, new yx0(ac9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(U2, "%3$s");
                U2.replace(indexOf, indexOf + 4, (CharSequence) P2);
                ya6Var.setText(U2, TextView.BufferType.EDITABLE);
                ya6Var.post(new yi7(zb9Var, indexOf, (byte) 16));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ac9 ac9Var = this.c;
        if (i == 0) {
            zb9 zb9Var = new zb9(context);
            zb9Var.a(ac9Var.O1, ac9Var.Q1);
            view = zb9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new w9a(context, true, false, ac9Var.H0, true) : new pj5(context, 22);
        } else {
            int i2 = lvb.a7;
            view = new mja(context, lvb.w0(null, i2, false), 0);
            jwb.h(i2, null, view);
        }
        return wx6.h(view, view, -1, -2);
    }
}
