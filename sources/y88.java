// default package

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class y88 extends LinearLayout implements ptb {
    public final na6 a;
    public final na6 b;
    public final /* synthetic */ a98 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y88(a98 a98Var, Context context) {
        super(context);
        stb stbVar;
        stb stbVar2;
        this.c = a98Var;
        setOrientation(1);
        int i = xtb.d6;
        h98 h98Var = a98Var.q0;
        vub.h(i, h98Var.getResourceProvider(), this);
        af0 af0Var = new af0(getContext());
        af0Var.setImageDrawable(new l79(R.raw.utyan_draw, ol.M(120.0f), ol.M(120.0f)));
        addView(af0Var, tye.t(es7.E1, es7.E1, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i2 = xtb.y6;
        stbVar = ((e) h98Var).resourceProvider;
        na6 a = u6f.a(context2, 14.0f, i2, false, stbVar);
        this.a = a;
        a.setGravity(17);
        a.setText(pf6.M0(!a98Var.n0 ? 2131750033 : 2131750032, null));
        addView(a, tye.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i3 = xtb.Xc;
        stbVar2 = ((e) h98Var).resourceProvider;
        na6 a2 = u6f.a(context3, 14.0f, i3, false, stbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(ol.G2(ol.O2(pf6.M0(2131750034, null), -1, 0, new v58(this, (byte) 5), null), true, ol.M(2.6666667f), ol.M(1.33f), 1.0f, R.drawable.msg_mini_forumarrow));
        addView(a2, tye.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override // ptb
    public final void updateColors() {
        h98 h98Var = this.c.q0;
        setBackgroundColor(h98Var.getThemedColor(xtb.d6));
        this.a.setTextColor(h98Var.getThemedColor(xtb.y6));
        int i = xtb.Xc;
        int themedColor = h98Var.getThemedColor(i);
        na6 na6Var = this.b;
        na6Var.setTextColor(themedColor);
        na6Var.setLinkTextColor(h98Var.getThemedColor(i));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
