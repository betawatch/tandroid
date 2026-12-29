// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yba extends d01 {
    public bxb R1;
    public final k2d S1;
    public final xe T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final wc W1;
    public final sn8 X1;
    public final xba Y1;
    public final xba Z1;
    public final xba a2;
    public final w61 b2;
    public f8f c2;
    public Context d2;

    public yba(Activity activity, bxb bxbVar, k2d k2dVar, xe xeVar, ule uleVar) {
        super(2, uleVar, (Context) activity, true);
        this.D1 = nm.M(12.0f);
        this.R0 = true;
        this.R1 = bxbVar;
        this.S1 = k2dVar;
        this.U1 = k2dVar;
        this.T1 = xeVar;
        t9f.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = nm.M(20.0f);
        int i = yle.I5;
        ShapeDrawable Z = yle.Z(M, yle.u0(i, this.K0));
        wme M2 = ane.M(i);
        frameLayout2.setBackground(Z);
        ane.j(frameLayout2, Z, M2, null, uleVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = yle.J5;
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, euh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        wc wcVar = new wc((Context) activity, (byte) 7);
        this.W1 = wcVar;
        ane.X(wcVar, yle.L5, uleVar);
        ane.D(wcVar, i2, uleVar);
        wcVar.setTextSize(1, 15.0f);
        wcVar.setSingleLine(true);
        wcVar.setBackground(null);
        wcVar.setCursorWidth(1.5f);
        wcVar.setGravity(ex7.w1);
        wcVar.setClipToPadding(true);
        wcVar.setPadding(nm.M(46.0f), 0, nm.M(16.0f), 0);
        wcVar.setTranslationY(-nm.M(0.66f));
        wcVar.setInputType(wcVar.getInputType() | TLObject.FLAG_19);
        wcVar.setImeOptions(33554435);
        wcVar.setTextIsSelectable(false);
        wcVar.setOnEditorActionListener(new s6(this, (byte) 25));
        wcVar.addTextChangedListener(new q00(this));
        wcVar.setHint(fj6.M0(2131745286, null));
        frameLayout2.addView(wcVar, euh.e(-1, -1, ex7.D1));
        frameLayout.addView(frameLayout2, euh.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / nm.p;
        viewGroup.addView(frameLayout, max, euh.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        sn8 sn8Var = new sn8(activity, (byte) 11);
        this.X1 = sn8Var;
        cg0 cg0Var = new cg0(activity);
        cg0Var.setImageDrawable(new ic9(R.raw.utyan_empty, nm.M(130.0f), nm.M(130.0f)));
        sn8Var.addView(cg0Var, euh.e(ex7.N1, ex7.N1, 17));
        xba xbaVar = new xba(this.a, bxbVar.id, new wwb((byte) 0));
        xbaVar.e.add(new l8a(this, (byte) 4));
        this.Y1 = xbaVar;
        xba xbaVar2 = new xba(this.a, bxbVar.id, new wwb((byte) 3));
        xbaVar2.e.add(new l8a(this, (byte) 4));
        this.Z1 = xbaVar2;
        xba xbaVar3 = new xba(this.a, bxbVar.id, new axb());
        xbaVar3.e.add(new l8a(this, (byte) 4));
        this.a2 = xbaVar3;
        ch9 ch9Var = this.m1;
        int i3 = this.v0;
        ch9Var.setPadding(i3, 0, i3, nm.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new c99(this, (byte) 6));
        wba wbaVar = new wba(this);
        wbaVar.m = false;
        wbaVar.C = false;
        wbaVar.o(i63.h);
        wbaVar.n(350L);
        this.m1.setItemAnimator(wbaVar);
        this.m1.addOnLayoutChangeListener(new zx0(this, (byte) 3));
        this.m1.l(new xd7(this, (byte) 22));
        this.b.addView(new fb7(this, getContext()), euh.e(-1, 68, 87));
        w61 w61Var = new w61(uleVar, getContext(), true);
        w61Var.setRoundRadius(24);
        this.b2 = w61Var;
        w61Var.setColor(yle.u0(yle.l7, this.K0));
        V0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / nm.p) + 10.0f;
        viewGroup2.addView(w61Var, euh.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        w61Var.setOnClickListener(new xs8(this, (byte) 27));
        f8f f8fVar = this.c2;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
        xbaVar.b();
        xbaVar2.b();
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, false, new ps8(this, (byte) 18), this.K0);
        this.c2 = f8fVar;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131754163, null);
    }

    public final void U0(k2d k2dVar, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (p5cVar != null && !qe2.T(this.R1)) {
                e T = LaunchActivity.T();
                if (T == null) {
                    return;
                }
                mk7.w1(this.a).R(this.d2, this.R1.id, T, new yu((Object) this, (Object) k2dVar, (Object) p5cVar, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            htd htdVar = new htd();
            if (qe2.T(this.R1)) {
                z4c z4cVar = new z4c();
                htdVar.channel = z4cVar;
                bxb bxbVar = this.R1;
                z4cVar.channel_id = bxbVar.id;
                z4cVar.access_hash = bxbVar.access_hash;
            } else {
                htdVar.channel = new a5c();
            }
            htdVar.password = p5cVar != null ? p5cVar : new o5c();
            htdVar.user_id = mk7.w1(this.a).u1(k2dVar);
            ConnectionsManager.getInstance(this.a).sendRequest(htdVar, new hp0((Object) this, (Object) p5cVar, (Object) k2dVar, (Object) twoStepVerificationActivity, (Object) htdVar, (byte) 15));
        }
    }

    public final void V0(boolean z) {
        int i = qe2.V(this.R1) ? 2131748639 : 2131748630;
        float M = nm.M(32.0f);
        w61 w61Var = this.b2;
        float max = Math.max(M, ((w61Var.getWidth() > 0 ? w61Var.getWidth() : nm.q.x - nm.M(20.0f)) - nm.M(16.0f)) - w61Var.getTextPaint().measureText(fj6.M0(i, null)));
        TLObject tLObject = this.U1;
        w61Var.i(fj6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof k2d ? faf.l((k2d) tLObject) : tLObject instanceof bxb ? ((bxb) tLObject).title : "", w61Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void W0() {
        float f = -nm.M(64.0f);
        int i = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            w61 w61Var = this.b2;
            if (w61Var != null) {
                w61Var.setColor(yle.u0(yle.l7, this.K0));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
