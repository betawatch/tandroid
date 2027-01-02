// default package

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yy5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements xue {
    public final x76 a0;
    public final c8 b0;
    public final c8 c0;
    public final c8 d0;
    public final ArrayList e0;
    public final xy5 f0;
    public int g0;
    public final y61 h0;
    public vy5 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public yy5(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, R.drawable.msg_autodelete_1d, md6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, R.drawable.msg_autodelete_2d, md6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        c8 c3 = t7.c(false, false, this, R.drawable.msg_autodelete_1w, md6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, R.drawable.msg_autodelete_1m, md6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        c8 c5 = t7.c(false, false, this, R.drawable.msg_cancel, md6.M0(2131753805, null), false, null);
        c8 c6 = t7.c(false, false, this, R.drawable.msg_delete, md6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = eve.j7;
        c6.d(eve.v0(null, i, false), eve.v0(null, i, false));
        byte b = 3;
        arrayList.add(new wy5(c, 3));
        arrayList.add(new wy5(c2, 6));
        arrayList.add(new wy5(c3, 0));
        arrayList.add(new wy5(c4, 1));
        arrayList.add(new wy5(c5, 2));
        arrayList.add(new wy5(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        fwe.h(eve.B8, null, frameLayout);
        View view = new View(context);
        fwe.Z(view, context, R.drawable.greydivider, eve.V6);
        frameLayout.addView(view, f2i.c(-1.0f, -1));
        frameLayout.setTag(R.id.fit_width_tag, 1);
        a(frameLayout, f2i.o(-1, 8));
        xy5 xy5Var = new xy5(this, context);
        this.f0 = xy5Var;
        a(xy5Var, f2i.o(-1, 48));
        xy5Var.setOnClickListener(new iv5(this, eVar, b));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((wy5) this.e0.get(i2)).a.setOnClickListener(new lb(this, ((wy5) this.e0.get(i2)).b, b));
        }
        x76 x76Var = new x76(context, null);
        this.a0 = x76Var;
        x76Var.setTag(R.id.fit_width_tag, 1);
        x76Var.setPadding(pm.M(13.0f), 0, pm.M(13.0f), pm.M(8.0f));
        x76Var.setTextSize(1, 13.0f);
        fwe.X(x76Var, eve.y8, null);
        x76Var.setMovementMethod(LinkMovementMethod.getInstance());
        fwe.G(x76Var, eve.D6, null);
        x76Var.setText(md6.M0(2131748699, null));
        a(x76Var, f2i.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.j0 != null) {
            this.f0.b.setTranslationX((3 - Math.min(3, this.j0.size())) * pm.M(12.0f));
        }
    }

    public final void h(boolean z) {
        this.g0 = -1;
        this.l0.setVisibility(0);
        this.b0.setVisibility(z ? 8 : 0);
        this.a0.setVisibility(0);
        this.f0.setVisibility(8);
    }

    public void setCallback(vy5 vy5Var) {
        this.i0 = vy5Var;
    }

    @Override // xue
    public final void updateColors() {
        try {
            c8 c8Var = this.b0;
            if (c8Var != null) {
                int i = eve.j7;
                c8Var.d(eve.v0(null, i, false), eve.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
