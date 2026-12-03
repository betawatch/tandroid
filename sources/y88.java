// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y88 extends LinearLayout implements ptb {
    public final oa6 a;
    public final oa6 b;
    public final /* synthetic */ a98 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y88(a98 a98Var, Context context) {
        super(context);
        stb stbVar;
        stb stbVar2;
        this.c = a98Var;
        setOrientation(1);
        int i = wtb.d6;
        h98 h98Var = a98Var.q0;
        uub.h(i, h98Var.getResourceProvider(), this);
        bf0 bf0Var = new bf0(getContext());
        bf0Var.setImageDrawable(new l79(R.raw.utyan_draw, pl.M(120.0f), pl.M(120.0f)));
        addView(bf0Var, sye.t(es7.E1, es7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = wtb.y6;
        stbVar = ((e) h98Var).resourceProvider;
        oa6 a = t6f.a(context2, 14.0f, i2, false, stbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(qf6.M0(!a98Var.n0 ? 2131750033 : 2131750032, null));
        addView(a, sye.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = wtb.Xc;
        stbVar2 = ((e) h98Var).resourceProvider;
        oa6 a2 = t6f.a(context3, 14.0f, i3, false, stbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(pl.H2(pl.P2(qf6.M0(2131750034, null), -1, 0, new v58(this, (byte) 5), null), true, pl.M(2.6666667f), pl.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, sye.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // ptb
    public final void updateColors() {
        h98 h98Var = this.c.q0;
        setBackgroundColor(h98Var.getThemedColor(wtb.d6));
        this.a.setTextColor(h98Var.getThemedColor(wtb.y6));
        int i = wtb.Xc;
        int themedColor = h98Var.getThemedColor(i);
        oa6 oa6Var = this.b;
        oa6Var.setTextColor(themedColor);
        oa6Var.setLinkTextColor(h98Var.getThemedColor(i));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
