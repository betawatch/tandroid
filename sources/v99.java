// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v99 extends sb9 {
    public final /* synthetic */ z99 c;

    public v99(z99 z99Var) {
        this.c = z99Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 3;
    }

    @Override // bc9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        z99 z99Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) z99Var.P1.get(i - 3);
            z7a z7aVar = (z7a) view;
            z7aVar.setBoost(tL_myBoost);
            z7aVar.c(z99Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            mi5 mi5Var = (mi5) view;
            mi5Var.setTextSize(15.0f);
            mi5Var.setPadding(0, 0, 0, gl.M(2.0f));
            mi5Var.setText(ve6.M0(2131753280, null));
            return;
        }
        if (i2 == 0) {
            y99 y99Var = (y99) view;
            z99Var.S1 = y99Var;
            TLRPC.Chat chat = z99Var.Q1;
            t96 t96Var = y99Var.e;
            try {
                SpannableStringBuilder T2 = gl.T2(ve6.G(zn0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder O2 = gl.O2(ve6.M0(2131753305, "BoostingReassignBoostTextLink"), ctb.Xc, 2, new lx0(z99Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                t96Var.setText(T2, TextView.BufferType.EDITABLE);
                t96Var.post(new zh7(y99Var, indexOf, (byte) 13));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        z99 z99Var = this.c;
        if (i == 0) {
            y99 y99Var = new y99(context);
            y99Var.a(z99Var.O1, z99Var.Q1);
            view = y99Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new z7a(context, true, false, z99Var.H0, true) : new mi5(context, 22);
        } else {
            int i2 = ctb.a7;
            view = new oha(context, ctb.w0(null, i2, false), 0);
            aub.h(i2, null, view);
        }
        return sw6.h(view, view, -1, -2);
    }
}
