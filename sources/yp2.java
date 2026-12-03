// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class yp2 extends e implements sa4 {
    public final cn0 a;
    public long b;
    public FrameLayout c;
    public pfc d;
    public k02 e;
    public LinearLayout f;
    public a61 h;
    public a61 n;
    public s8b r;
    public TLRPC.ChatFull s;
    public vq2 w;
    public int x;

    public yp2(Bundle bundle) {
        super(bundle);
        this.a = new cn0(0, this, j63.h, 320L, false);
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        this.f.setVisibility(f3 > 0.0f ? 0 : 8);
        this.r.setAlpha(f);
        this.r.setVisibility(f > 0.0f ? 0 : 8);
    }

    public final void Z(int i) {
        this.d.setPadding(0, 0, 0, ol.M(60.0f) + i);
        this.f.setPadding(ol.M(7.0f), 0, ol.M(7.0f), ol.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(ol.M(72.0f) + i);
    }

    public final void a0(bec becVar) {
        Object obj = becVar.H;
        if (obj instanceof tp2) {
            tp2 tp2Var = (tp2) obj;
            long j = tp2Var.a;
            TLRPC.Chat M0 = yg7.s1(this.currentAccount).M0(Long.valueOf(-j));
            TLRPC.User X1 = yg7.s1(this.currentAccount).X1(Long.valueOf(j));
            if (X1 != null) {
                presentFragment(bw1.ga(X1.id));
            } else if (ne2.t0(M0) || ne2.j0(M0)) {
                presentFragment(bw1.ga(-M0.id));
            } else {
                new op2(getParentActivity(), M0, new xb2(this, tp2Var, (byte) 20)).show();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        boolean z = true;
        z = true;
        setHasOwnBackground(true);
        vq2 vq2Var = new vq2(getParentActivity(), this.resourceProvider, b41.b0(this), this.currentAccount, this.b);
        this.w = vq2Var;
        vq2Var.h = new hf9(this, (byte) 20);
        vq2Var.d();
        this.w.e();
        final byte b = 0;
        this.actionBar.setBackButtonDrawable(new de0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 2));
        this.actionBar.setTitle(of6.M0(2131751852, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = wtb.a7;
        uub.h(i, null, frameLayout);
        pfc pfcVar = new pfc(this, new ba2(this, (byte) 9), new wp2(this), new k32(this, (byte) 28));
        this.d = pfcVar;
        pfcVar.setClipToPadding(false);
        pfc pfcVar2 = this.d;
        pfcVar2.g3.r = false;
        pfcVar2.y1();
        this.d.j(new y(this, (byte) 29));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, sye.c(-1.0f, -1));
        k02 k02Var = new k02(context);
        this.e = k02Var;
        k02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(ol.M(72.0f));
        this.e.setFadeHeightBottom(ol.M(24.0f));
        this.c.addView(this.e, sye.g());
        this.c.addView(this.actionBar, sye.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(ol.M(7.0f), 0, ol.M(7.0f), ol.M(12.0f));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        this.n = a61Var;
        a61Var.e();
        a61 a61Var2 = this.n;
        int f = lo2.f(0.125f, getThemedColor(wtb.d6), getThemedColor(wtb.G6));
        this.x = f;
        a61Var2.setColor(f);
        this.n.setText(of6.M0(2131751857, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: xp2
            public final /* synthetic */ yp2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                yp2 yp2Var = this.b;
                switch (b2) {
                    case 0:
                        yp2Var.w.f(false, true);
                        break;
                    default:
                        yp2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.n, sye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        a61 a61Var3 = new a61(this.resourceProvider, context, true);
        this.h = a61Var3;
        a61Var3.setText(of6.M0(2131751859, null));
        this.h.f();
        a61 a61Var4 = this.h;
        final byte b2 = z ? (byte) 1 : (byte) 0;
        a61Var4.setOnClickListener(new View.OnClickListener(this) { // from class: xp2
            public final /* synthetic */ yp2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                yp2 yp2Var = this.b;
                switch (b22) {
                    case 0:
                        yp2Var.w.f(false, true);
                        break;
                    default:
                        yp2Var.w.f(true, true);
                        break;
                }
            }
        });
        this.f.addView(this.h, sye.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, sye.e(-1, -2, 80));
        s8b s8bVar = new s8b(getParentActivity(), null, 16, this.resourceProvider);
        this.r = s8bVar;
        s8bVar.d.setText(of6.M0(2131747943, null));
        this.r.e.setText(of6.M0(2131747942, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, sye.e(-2, -2, 17));
        TLRPC.ChatFull chatFull = this.s;
        if (chatFull != null && chatFull.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        Z(0);
        FrameLayout frameLayout2 = this.c;
        wp2 wp2Var = new wp2(this);
        WeakHashMap weakHashMap = jnc.a;
        bnc.i(frameLayout2, wp2Var);
        setBulletinDelegate(new nz((byte) 6));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().M0(Long.valueOf(this.b));
        this.s = getMessagesController().N0(this.b);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vq2 vq2Var = this.w;
        tq2 tq2Var = vq2Var.i;
        if (tq2Var != null) {
            tq2Var.run();
        }
        vq2Var.i = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = lo2.f(0.125f, getThemedColor(wtb.d6), getThemedColor(wtb.G6));
            a61 a61Var = this.n;
            if (a61Var == null || f == this.x) {
                return;
            }
            this.x = f;
            a61Var.setColor(f);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
