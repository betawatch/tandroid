// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vta extends sec {
    public sta e;
    public uta f;
    public uta[] h = new uta[0];
    public String[] n = new String[0];
    public final rta r = new rta(this, 0);
    public boolean s;
    public LinearLayout w;

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
        LinearLayout linearLayout = this.w;
        byte b = 1;
        if (linearLayout == null) {
            linearLayout = new LinearLayout(getParentActivity());
            linearLayout.setOrientation(1);
            linearLayout.setPadding(gl.M(21.0f), gl.M(16.0f), gl.M(21.0f), gl.M(13.0f));
            FrameLayout d0 = d0(R.drawable.speech_row_lock, ue6.M0(2131744964, null), ue6.M0(2131744965, null));
            LinearLayout linearLayout2 = (LinearLayout) d0.getChildAt(1);
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            int i = etb.q6;
            int v0 = etb.v0(i, getResourceProvider());
            textView.setTextColor(v0);
            SpannableStringBuilder append = new SpannableStringBuilder(ue6.M0(2131744958, null)).append((CharSequence) " >");
            zn2 zn2Var = new zn2(R.drawable.msg_arrowright, 0);
            zn2Var.a(i);
            zn2Var.c(gl.M(16.0f));
            zn2Var.F = gl.M(10.0f);
            zn2Var.r = -gl.M(4.5f);
            zn2Var.s = gl.M(1.0f);
            append.setSpan(zn2Var, append.length() - 1, append.length(), 33);
            textView.setText(append);
            textView.setPadding(gl.M(6.75f), gl.M(3.0f), gl.M(5.0f), gl.M(3.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(gl.M(8.0f));
            textView.setBackground(new RippleDrawable(ColorStateList.valueOf(etb.p1(0.14f, v0)), null, gradientDrawable));
            textView.setOnClickListener(new tta(this, b));
            linearLayout2.addView(textView, vxe.s(-2, -2, 3, -6.75f, -1.0f, 0.0f, 0.0f));
            linearLayout.addView(d0(R.drawable.speech_row_mic, ue6.M0(2131744947, null), ue6.M0(2131744966, null)));
            linearLayout.addView(d0(R.drawable.speech_row_captions, ue6.M0(2131744979, null), ue6.M0(2131744967, null)), vxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.addView(d0, vxe.k(0.0f, 16.0f, 0.0f, 0.0f, -1, -2));
            linearLayout.setBackgroundColor(etb.v0(etb.d6, getResourceProvider()));
            this.w = linearLayout;
        }
        arrayList.add(hdc.j(12, linearLayout));
        arrayList.add(hdc.D(null));
        hdc i2 = hdc.i(6, ue6.M0(2131744953, null));
        i2.M(fg7.e1().getBoolean("asr_live_text", true));
        arrayList.add(i2);
        arrayList.add(hdc.D(ue6.M0(2131744952, null)));
        qecVar.V();
        pp1.o(2131744961, null, arrayList);
        uta utaVar = this.f;
        if (utaVar != null) {
            arrayList.add(hdc.j(1, utaVar));
        }
        int i3 = 0;
        while (true) {
            uta[] utaVarArr = this.h;
            if (i3 >= utaVarArr.length) {
                break;
            }
            uta utaVar2 = utaVarArr[i3];
            if (utaVar2 != null) {
                arrayList.add(hdc.j(i3 + 100, utaVar2));
            }
            i3++;
        }
        boolean l = DictationAsr.l();
        this.s = l;
        uta[] utaVarArr2 = this.h;
        if (utaVarArr2.length > 0 && utaVarArr2[utaVarArr2.length - 1] != null) {
            uta utaVar3 = utaVarArr2[utaVarArr2.length - 1];
            if (utaVar3.f != l) {
                utaVar3.f = l;
                utaVar3.requestLayout();
                utaVar3.invalidate();
            }
        }
        if (this.s) {
            hdc e = hdc.e(4, ue6.M0(2131744978, null));
            e.s = true;
            arrayList.add(e);
        }
        qecVar.U();
        arrayList.add(hdc.D(null));
        boolean C = DictationAsr.C(this.currentAccount);
        qecVar.V();
        arrayList.add(hdc.v(ue6.M0(2131744925, null)));
        hdc y = hdc.y(10, ue6.M0(2131744923, null));
        y.M(C);
        arrayList.add(y);
        SpannableStringBuilder append2 = new SpannableStringBuilder(ue6.M0(2131744927, null)).append((CharSequence) "  *");
        qp8 qp8Var = sp8.d().f;
        if (qp8Var != null) {
            ul ulVar = new ul(gl.M(18.0f), gl.M(18.0f), qp8Var);
            ulVar.setBounds(0, 0, gl.M(18.0f), gl.M(18.0f));
            append2.setSpan(new ImageSpan(ulVar, 2), append2.length() - 1, append2.length(), 33);
        }
        hdc y2 = hdc.y(11, append2);
        y2.M(!C);
        arrayList.add(y2);
        qecVar.U();
        arrayList.add(hdc.D(ue6.M0(2131744924, null)));
        boolean z = r11.a;
        hdc i4 = hdc.i(8, "Show Detected Languages");
        i4.M(DictationAsr.E());
        arrayList.add(i4);
        arrayList.add(hdc.D(null));
        g0();
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131744948, null);
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
        boolean z;
        int i = hdcVar.d;
        byte b = 1;
        if (i != 4) {
            byte b2 = 6;
            if (i == 5) {
                int i2 = 0;
                while (i2 < 4) {
                    if (dgc.h(i2).o()) {
                        boolean z2 = i2 == this.currentAccount;
                        vi7 a0 = vi7.a0(i2);
                        a0.a.c(new dc7(a0, new ra(b2, this, z2), (byte) 16));
                    }
                    i2++;
                }
                return;
            }
            if (i == 6) {
                fg7.e1().edit().putBoolean("asr_live_text", !fg7.e1().getBoolean("asr_live_text", true)).apply();
            } else if (i != 8) {
                if (i == 10) {
                    z = true;
                } else if (i != 11) {
                    return;
                } else {
                    z = false;
                }
                if (!z && !dgc.h(this.currentAccount).p()) {
                    h31 J = p31.b0(this).J(R.raw.star_premium_2, gl.T2(ue6.M0(2131744926, null)), ue6.M0(2131743205, null), 2750, false, new rta(this, b));
                    l21 l21Var = J.e;
                    if (l21Var instanceof o21) {
                        ((o21) l21Var).b.setMaxLines(5);
                    }
                    J.j();
                    return;
                }
                if (z == DictationAsr.C(this.currentAccount)) {
                    return;
                }
                if (dgc.h(this.currentAccount).p()) {
                    fg7.e1().edit().putBoolean("asr_local_premium", z).apply();
                }
                for (int i3 = 0; i3 < 4; i3++) {
                    if (dgc.h(i3).o()) {
                        or7.f(i3).k(or7.E1, new Object[0]);
                    }
                }
            } else {
                fg7.e1().edit().putBoolean("asr_show_detected", !DictationAsr.E()).apply();
            }
        } else {
            DictationAsr.q();
        }
        this.a.g3.O(true);
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        uta utaVar = new uta(context, null, ue6.M0(2131744980, null), false, true);
        this.f = utaVar;
        utaVar.setOnClickListener(new tta(this, (byte) 0));
        e0(context);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        DictationAsr.i(this.r);
        wo3.j();
        return this.fragmentView;
    }

    public final FrameLayout d0(int i, String str, String str2) {
        Activity parentActivity = getParentActivity();
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        imageView.setImageResource(i);
        int i2 = etb.G6;
        imageView.setColorFilter(new PorterDuffColorFilter(etb.v0(i2, getResourceProvider()), PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, vxe.d(26, 26.0f, 51, -1.0f, 5.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(parentActivity);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 15.0f);
        textView.setTextColor(etb.v0(i2, getResourceProvider()));
        textView.setText(str);
        linearLayout.addView(textView);
        t96 t96Var = new t96(parentActivity, getResourceProvider());
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTextColor(etb.v0(etb.B6, getResourceProvider()));
        t96Var.setLineSpacing(gl.M(1.5f), 1.0f);
        t96Var.setText(str2);
        linearLayout.addView(t96Var, vxe.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        frameLayout.addView(linearLayout, vxe.d(-1, -2.0f, 48, 41.0f, 0.0f, 0.0f, 0.0f));
        return frameLayout;
    }

    public final void e0(Context context) {
        String[] I = DictationAsr.I();
        this.n = I;
        this.h = new uta[I.length];
        int i = 0;
        while (i < I.length) {
            boolean z = i == 0 || DictationAsr.N(I[i + (-1)]) != DictationAsr.N(I[i]);
            boolean z2 = i < I.length - 1;
            String t = ho3.t(I[i]);
            uta[] utaVarArr = this.h;
            String str = I[i];
            Context context2 = context;
            uta utaVar = new uta(context2, str, t != null ? t : str, z, z2);
            utaVarArr[i] = utaVar;
            byte b = 14;
            utaVar.i0 = new vba(this, utaVar, b);
            utaVar.setOnClickListener(new f29(this, utaVar, b));
            i++;
            context = context2;
        }
    }

    public final boolean f0() {
        return gl.B(etb.v0(etb.d6, super.getResourceProvider())) < 0.5f;
    }

    public final void g0() {
        uta utaVar = this.f;
        if (utaVar != null) {
            utaVar.e();
        }
        for (uta utaVar2 : this.h) {
            if (utaVar2 != null) {
                utaVar2.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [atb, sta] */
    @Override // org.telegram.ui.ActionBar.e
    public final atb getResourceProvider() {
        sta staVar = this.e;
        if (staVar != null) {
            return staVar;
        }
        final atb resourceProvider = super.getResourceProvider();
        ?? r1 = new atb() { // from class: sta
            @Override // atb
            public final boolean b() {
                return etb.I.o();
            }

            @Override // atb
            public final void c(float f, float f2, int i, int i2) {
                etb.q(f, f2, i, i2);
            }

            @Override // atb
            public final ColorFilter d() {
                return etb.v3;
            }

            @Override // atb
            public final Paint e(String str) {
                return etb.T0(str);
            }

            @Override // atb
            public final boolean f() {
                return wja.D0;
            }

            @Override // atb
            public final int g(int i) {
                return i(i);
            }

            @Override // atb
            public final Drawable getDrawable(String str) {
                return null;
            }

            @Override // atb
            public final boolean h() {
                return false;
            }

            @Override // atb
            public final int i(int i) {
                vta vtaVar = vta.this;
                boolean f0 = vtaVar.f0();
                atb atbVar = resourceProvider;
                return (f0 && i == etb.N6) ? etb.v0(etb.Fi, atbVar) : (vtaVar.f0() && i == etb.L6) ? yn2.f(0.28f, etb.v0(etb.Fi, atbVar), -1) : etb.v0(i, atbVar);
            }

            @Override // atb
            public final int k(int i) {
                return i(i);
            }

            @Override // atb
            public final void j(int i, int i2) {
            }
        };
        this.e = r1;
        return r1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        DictationAsr.W(this.r);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
