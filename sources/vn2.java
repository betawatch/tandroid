// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class vn2 extends e implements s84 {
    public final wn0 a;
    public long b;
    public FrameLayout c;
    public ogf d;
    public xy1 e;
    public LinearLayout f;
    public e61 h;
    public e61 n;
    public r0b r;
    public nlb s;
    public ro2 w;
    public int x;

    public vn2(Bundle bundle) {
        super(bundle);
        this.a = new wn0(0, this, q33.h, 320L, false);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        ro2 ro2Var = new ro2(getParentActivity(), this.resourceProvider, d41.b0(this), this.currentAccount, this.b);
        this.w = ro2Var;
        ro2Var.h = new mm9(this, (byte) 25);
        ro2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new ye0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 3));
        this.actionBar.setTitle(md6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = eve.U6;
        fwe.h(i, null, frameLayout);
        ogf ogfVar = new ogf(this, new i82(this, (byte) 9), new sn2(this), new an2(this, (byte) 1));
        this.d = ogfVar;
        ogfVar.setClipToPadding(false);
        ogf ogfVar2 = this.d;
        ogfVar2.j3.r = false;
        ogfVar2.z1();
        this.d.l(new un2(this, b));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, f2i.c(-1.0f, -1));
        xy1 xy1Var = new xy1(context);
        this.e = xy1Var;
        xy1Var.setupColorKey(i);
        this.e.setFadeZoneBottom(pm.M(72.0f));
        this.e.setFadeHeightBottom(pm.M(24.0f));
        this.c.addView(this.e, f2i.g());
        this.c.addView(this.actionBar, f2i.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(pm.M(7.0f), 0, pm.M(7.0f), pm.M(12.0f));
        e61 e61Var = new e61(this.resourceProvider, context, true);
        this.n = e61Var;
        e61Var.e();
        e61 e61Var2 = this.n;
        int f = im2.f(0.125f, getThemedColor(eve.X5), getThemedColor(eve.A6));
        this.x = f;
        e61Var2.setColor(f);
        this.n.setText(md6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: tn2
            public final /* synthetic */ vn2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                vn2 vn2Var = this.b;
                switch (b2) {
                    case 0:
                        vn2Var.w.f(false, true);
                        break;
                    default:
                        vn2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, f2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        e61 e61Var3 = new e61(this.resourceProvider, context, true);
        this.h = e61Var3;
        e61Var3.setText(md6.M0(2131751825, null));
        this.h.f();
        e61 e61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        e61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: tn2
            public final /* synthetic */ vn2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                vn2 vn2Var = this.b;
                switch (b22) {
                    case 0:
                        vn2Var.w.f(false, true);
                        break;
                    default:
                        vn2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, f2i.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, f2i.e(-1, -2, 80));
        r0b r0bVar = new r0b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = r0bVar;
        r0bVar.d.setText(md6.M0(2131747761, null));
        this.r.e.setText(md6.M0(2131747760, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, f2i.e(-2, -2, 17));
        nlb nlbVar = this.s;
        if (nlbVar != null && nlbVar.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        e0(0);
        FrameLayout frameLayout2 = this.c;
        sn2 sn2Var = new sn2(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(frameLayout2, sn2Var);
        setBulletinDelegate(new j00((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(int i) {
        this.d.setPadding(0, 0, 0, pm.M(60.0f) + i);
        this.f.setPadding(pm.M(7.0f), 0, pm.M(7.0f), pm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(pm.M(72.0f) + i);
    }

    public final void g0(zef zefVar) {
        Object obj = zefVar.H;
        if (obj instanceof pn2) {
            pn2 pn2Var = (pn2) obj;
            long j = pn2Var.a;
            jlb O0 = rd7.w1(this.currentAccount).O0(Long.valueOf(-j));
            w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(ku1.ra(b2.id));
            } else if (lc2.t0(O0) || lc2.j0(O0)) {
                presentFragment(ku1.ra(-O0.id));
            } else {
                new ln2(getParentActivity(), O0, new x92(this, pn2Var, (byte) 21)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().O0(Long.valueOf(this.b));
        this.s = getMessagesController().P0(this.b);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ro2 ro2Var = this.w;
        po2 po2Var = ro2Var.i;
        if (po2Var != null) {
            po2Var.run();
        }
        ro2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = im2.f(0.125f, getThemedColor(eve.X5), getThemedColor(eve.A6));
            e61 e61Var = this.n;
            if (e61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            e61Var.setColor(f);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
