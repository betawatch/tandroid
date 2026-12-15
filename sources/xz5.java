// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xz5 extends FrameLayout implements vxb {
    public final mf0 a;
    public final vva b;
    public final vva c;
    public final ad0 d;
    public final yi2 e;
    public yx2 f;
    public CharSequence h;
    public int n;

    public xz5(Context context, boolean z) {
        super(context);
        this.d = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, h3f.d(46, 46.0f, (hi6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = hi6.a0;
        addView(linearLayout, h3f.d(-1, -1.0f, rv7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, h3f.l(1.0f, 0, 58));
        vva vvaVar = new vva(context);
        this.b = vvaVar;
        ezb.W(vvaVar, cyb.A6, null);
        vvaVar.setTypeface(bm.o());
        vvaVar.setTextSize(15);
        vvaVar.setGravity((hi6.a0 ? 5 : 3) | 48);
        frameLayout.addView(vvaVar, h3f.d(-1, 20.0f, (hi6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        vva vvaVar2 = new vva(context);
        this.c = vvaVar2;
        vvaVar2.setTextSize(13);
        vvaVar2.setGravity((hi6.a0 ? 5 : 3) | 48);
        frameLayout.addView(vvaVar2, h3f.d(-1, 20.0f, (hi6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.e = yi2Var;
            yi2Var.b(-1, cyb.X5, cyb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = hi6.a0;
            addView(yi2Var, h3f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        z49 z49Var = new z49(context);
        z49Var.setText(hi6.M0(2131748895, null));
        z49Var.setTextSize(1, 14.0f);
        ezb.X(z49Var, cyb.Bi, null);
        z49Var.setProgressColor(cyb.v0(null, cyb.wi, false));
        int i = cyb.Ql;
        wv9 e = uxb.e(cyb.v0(null, i, false), 16.0f);
        azb M = ezb.M(i);
        azb e2 = ezb.e(i);
        z49Var.setBackground(e);
        ezb.j(z49Var, e, M, e2, null);
        z49Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        linearLayout.addView(z49Var, h3f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        z49Var.setOnClickListener(new qg5(this, (byte) 14));
    }

    public final void a(yx2 yx2Var, CharSequence charSequence) {
        this.f = yx2Var;
        this.h = charSequence;
        if (yx2Var == null) {
            return;
        }
        long j = yx2Var.a;
        String str = yx2Var.i;
        String str2 = yx2Var.j;
        ad0 ad0Var = this.d;
        ad0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        vva vvaVar = this.b;
        if (charSequence2 != null) {
            vvaVar.l(charSequence2, true);
        } else {
            yx2 yx2Var2 = this.f;
            vvaVar.l(by2.m(0, yx2Var2.i, yx2Var2.j), false);
        }
        int i = cyb.s6;
        Integer valueOf = Integer.valueOf(i);
        vva vvaVar2 = this.c;
        vvaVar2.setTag(valueOf);
        ezb.W(vvaVar2, i, null);
        yx2 yx2Var3 = this.f;
        int i2 = yx2Var3.l;
        if (i2 > 0) {
            vvaVar2.l(hi6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            vvaVar2.l((CharSequence) yx2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(ad0Var);
    }

    public yx2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // vxb
    public final void updateColors() {
        try {
            int v0 = (((((((((((((cyb.v0(null, cyb.D7, false) * 31) + cyb.v0(null, cyb.I7, false)) * 31) + cyb.v0(null, cyb.J7, false)) * 31) + cyb.v0(null, cyb.K7, false)) * 31) + cyb.v0(null, cyb.L7, false)) * 31) + cyb.v0(null, cyb.M7, false)) * 31) + cyb.v0(null, cyb.N7, false)) * 31) + cyb.v0(null, cyb.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                mf0 mf0Var = this.a;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
