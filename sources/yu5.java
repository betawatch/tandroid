// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yu5 extends FrameLayout implements xue {
    public final vf0 a;
    public final nka b;
    public final nka c;
    public final md0 d;
    public final cg2 e;
    public tu2 f;
    public CharSequence h;
    public int n;

    public yu5(Context context, boolean z) {
        super(context);
        this.d = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(23.0f));
        addView(vf0Var, f2i.d(46, 46.0f, (md6.a0 ? 5 : 3) | 48, 13.0f, 6.0f, 13.0f, 6.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        boolean z2 = md6.a0;
        addView(linearLayout, f2i.d(-1, -1.0f, jq7.D1, z2 ? 0 : 72, 0.0f, z2 ? 72 : 0, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        linearLayout.addView(frameLayout, f2i.l(1.0f, 0, 58));
        nka nkaVar = new nka(context);
        this.b = nkaVar;
        fwe.W(nkaVar, eve.A6, null);
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(15);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        frameLayout.addView(nkaVar, f2i.d(-1, 20.0f, (md6.a0 ? 5 : 3) | 48, 0.0f, 9.0f, 0.0f, 0.0f));
        nka nkaVar2 = new nka(context);
        this.c = nkaVar2;
        nkaVar2.setTextSize(13);
        nkaVar2.setGravity((md6.a0 ? 5 : 3) | 48);
        frameLayout.addView(nkaVar2, f2i.d(-1, 20.0f, (md6.a0 ? 5 : 3) | 48, 0.0f, 33.0f, 0.0f, 0.0f));
        if (z) {
            cg2 cg2Var = new cg2(21, null, context);
            this.e = cg2Var;
            cg2Var.b(-1, eve.X5, eve.e7);
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(3);
            boolean z3 = md6.a0;
            addView(cg2Var, f2i.d(24, 24.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 40.0f, 32.0f, z3 ? 39.0f : 0.0f, 0.0f));
            return;
        }
        this.e = null;
        nx8 nx8Var = new nx8(context);
        nx8Var.setText(md6.M0(2131748816, null));
        nx8Var.setTextSize(1, 14.0f);
        fwe.X(nx8Var, eve.Bi, null);
        nx8Var.setProgressColor(eve.v0(null, eve.wi, false));
        int i = eve.Ql;
        km9 e = wue.e(eve.v0(null, i, false), 16.0f);
        bwe M = fwe.M(i);
        bwe e2 = fwe.e(i);
        nx8Var.setBackground(e);
        fwe.j(nx8Var, e, M, e2, null);
        nx8Var.setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        linearLayout.addView(nx8Var, f2i.q(-2, 28, 0.0f, 16, 18, 0, 18, 0));
        nx8Var.setOnClickListener(new gz4(this, (byte) 17));
    }

    public final void a(tu2 tu2Var, CharSequence charSequence) {
        this.f = tu2Var;
        this.h = charSequence;
        if (tu2Var == null) {
            return;
        }
        long j = tu2Var.a;
        String str = tu2Var.i;
        String str2 = tu2Var.j;
        md0 md0Var = this.d;
        md0Var.j(j, str, str2, null);
        CharSequence charSequence2 = this.h;
        nka nkaVar = this.b;
        if (charSequence2 != null) {
            nkaVar.l(charSequence2, true);
        } else {
            tu2 tu2Var2 = this.f;
            nkaVar.l(wu2.m(0, tu2Var2.i, tu2Var2.j), false);
        }
        int i = eve.s6;
        Integer valueOf = Integer.valueOf(i);
        nka nkaVar2 = this.c;
        nkaVar2.setTag(valueOf);
        fwe.W(nkaVar2, i, null);
        tu2 tu2Var3 = this.f;
        int i2 = tu2Var3.l;
        if (i2 > 0) {
            nkaVar2.l(md6.G(i2, "TelegramContacts", new Object[0]), false);
        } else {
            nkaVar2.l((CharSequence) tu2Var3.e.get(0), false);
        }
        this.a.setImageDrawable(md0Var);
    }

    public tu2 getContact() {
        return this.f;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = (((((((((((((eve.v0(null, eve.D7, false) * 31) + eve.v0(null, eve.I7, false)) * 31) + eve.v0(null, eve.J7, false)) * 31) + eve.v0(null, eve.K7, false)) * 31) + eve.v0(null, eve.L7, false)) * 31) + eve.v0(null, eve.M7, false)) * 31) + eve.v0(null, eve.N7, false)) * 31) + eve.v0(null, eve.O7, false);
            if (v0 != this.n) {
                this.n = v0;
                vf0 vf0Var = this.a;
                if (vf0Var != null) {
                    vf0Var.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
