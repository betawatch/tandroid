// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class vp2 extends yp2 {
    public final ne0 h;
    public final bc0 n;
    public final /* synthetic */ aq2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp2(aq2 aq2Var, Context context) {
        super(aq2Var, context);
        this.r = aq2Var;
        byte b = 4;
        vec vecVar = new vec(context, aq2Var.a, 0, false, new op2(aq2Var, b), new pp2(aq2Var, (byte) 3), new pp2(aq2Var, b), aq2Var.H0);
        this.d = vecVar;
        vecVar.x1();
        vec vecVar2 = this.d;
        vecVar2.g3.r = false;
        vecVar2.setClipToPadding(false);
        this.d.setPadding(0, 0, 0, gl.M(60.0f) + gl.n);
        gl.C2(this.b);
        this.c.addView(aq2Var.v1, vxe.g());
        this.c.addView(this.d, vxe.g());
        this.c.addView(aq2Var.x1, vxe.g());
        a aVar = new a(context, aq2Var.H0);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        cub.l(this.a, 5, etb.G6, aq2Var.H0);
        cub.l(this.a, 3, etb.z8, aq2Var.H0);
        this.a.setBackButtonImage(R.drawable.ic_ab_back);
        cub.l(this.a, 1, etb.y8, aq2Var.H0);
        this.a.setTitle(bh3.l(aq2Var.l1));
        this.a.getTitleTextView().setTranslationX(-gl.M(18.0f));
        this.a.setActionBarMenuOnItemClick(new ro2(this, b));
        bc0 bc0Var = new bc0(aq2Var.l1);
        this.n = bc0Var;
        ne0 ne0Var = new ne0(getContext());
        this.h = ne0Var;
        ne0Var.setRoundRadius(gl.M(9.0f));
        ne0Var.g(aq2Var.l1, bc0Var);
        this.a.addView(ne0Var, vxe.b(27.33f, 27.33f, 83, 14.33f, 0.0f, 0.0f, 14.33f));
        this.c.addView(this.a, vxe.e(-1, 56, 48));
        this.c.addView(aq2Var.t1, vxe.d(-1, 40.0f, 48, 11.0f, 0.0f, 11.0f, 0.0f));
        r6 x = this.a.x();
        x.setGlassMode(true);
        x.setTranslationX(-gl.M(7.0f));
        x.a(3, R.drawable.outline_header_search);
        if (ae2.N(aq2Var.l1)) {
            x.a(2, R.drawable.msg_download_settings);
        }
        o51 o51Var = new o51(aq2Var.H0, getContext(), true);
        o51Var.f();
        if (ae2.w(27, aq2Var.l1)) {
            zn2 zn2Var = new zn2(R.drawable.filled_add_album, 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) ue6.M0(2131751946, null));
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
            o51Var.setText(spannableStringBuilder);
        } else {
            o51Var.setText(ue6.M0(2131747548, null));
        }
        aq2Var.n1 = o51Var;
        o51Var.setOnClickListener(new f91(this, (byte) 20));
        this.c.addView(o51Var, vxe.f(48.0f, -1, 80, gl.M(12.0f), 0, gl.M(12.0f), gl.M(12.0f) + gl.n));
        a();
    }

    @Override // yp2
    public final float b() {
        return wqe.a(this.r.h1.e) * super.b();
    }

    @Override // yp2
    public final void c() {
        super.c();
        this.r.t1.setTranslationY(Math.max(gl.M(8.0f) + gl.m, b() + gl.M(4.0f)));
    }
}
