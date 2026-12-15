// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vz5 extends FrameLayout implements oxb {
    public final mf0 a;
    public final sva b;
    public final sva c;
    public final ad0 d;
    public final yi2 e;
    public yx2 f;
    public CharSequence h;
    public int n;

    public vz5(Context context, boolean z) {
        super(context);
        this.d = new ad0((rxb) null);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(23.0f));
        addView(mf0Var, x2f.d(46, 46.0f, (fi6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = fi6.a0;
        addView(linearLayout, x2f.d(-1, -1.0f, ov7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, x2f.l(1.0f, 0, 58));
        sva svaVar = new sva(context);
        this.b = svaVar;
        xyb.W(svaVar, vxb.A6, null);
        svaVar.setTypeface(bm.o());
        svaVar.setTextSize(15);
        svaVar.setGravity((fi6.a0 ? 5 : 3) | 48);
        frameLayout.addView(svaVar, x2f.d(-1, 20.0f, (fi6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        sva svaVar2 = new sva(context);
        this.c = svaVar2;
        svaVar2.setTextSize(13);
        svaVar2.setGravity((fi6.a0 ? 5 : 3) | 48);
        frameLayout.addView(svaVar2, x2f.d(-1, 20.0f, (fi6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            yi2 yi2Var = new yi2(21, null, context);
            this.e = yi2Var;
            yi2Var.b(-1, vxb.X5, vxb.e7);
            yi2Var.setDrawUnchecked(false);
            yi2Var.setDrawBackgroundAsArc(3);
            boolean z3 = fi6.a0;
            addView(yi2Var, x2f.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        w49 w49Var = new w49(context);
        w49Var.setText(fi6.M0(2131748895, null));
        w49Var.setTextSize(1, 14.0f);
        xyb.X(w49Var, vxb.Bi, null);
        w49Var.setProgressColor(vxb.v0(null, vxb.wi, false));
        int i = vxb.Ql;
        tv9 e = nxb.e(vxb.v0(null, i, false), 16.0f);
        tyb M = xyb.M(i);
        tyb e2 = xyb.e(i);
        w49Var.setBackground(e);
        xyb.j(w49Var, e, M, e2, null);
        w49Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        linearLayout.addView(w49Var, x2f.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        w49Var.setOnClickListener(new og5(this, (byte) 14));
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
        sva svaVar = this.b;
        if (charSequence2 != null) {
            svaVar.l(charSequence2, true);
        } else {
            yx2 yx2Var2 = this.f;
            svaVar.l(by2.m(0, yx2Var2.i, yx2Var2.j), false);
        }
        int i = vxb.s6;
        Integer valueOf = Integer.valueOf(i);
        sva svaVar2 = this.c;
        svaVar2.setTag(valueOf);
        xyb.W(svaVar2, i, null);
        yx2 yx2Var3 = this.f;
        int i2 = yx2Var3.l;
        if (i2 > 0) {
            svaVar2.l(fi6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            svaVar2.l((CharSequence) yx2Var3.e.get(0), false);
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

    @Override // oxb
    public final void updateColors() {
        try {
            int v0 = (((((((((((((vxb.v0(null, vxb.D7, false) * 31) + vxb.v0(null, vxb.I7, false)) * 31) + vxb.v0(null, vxb.J7, false)) * 31) + vxb.v0(null, vxb.K7, false)) * 31) + vxb.v0(null, vxb.L7, false)) * 31) + vxb.v0(null, vxb.M7, false)) * 31) + vxb.v0(null, vxb.N7, false)) * 31) + vxb.v0(null, vxb.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                mf0 mf0Var = this.a;
                if (mf0Var != null) {
                    mf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
