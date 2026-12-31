// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zaf extends sz0 {
    public ImageView R1;
    public FrameLayout S1;
    public k61 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public rv3 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public kgf d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new saf(this, (byte) 0), this.K0);
        this.d2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return "Translate";
    }

    @Override // sz0
    public final void H0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(pm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(pm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(wx5 wx5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = ave.y8;
        int i2 = ave.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(ave.u0(i, this.K0), ave.u0(i2, this.K0));
        c8Var.setSelectorColor(ave.q1(0.12f, ave.u0(i, this.K0)));
        c8Var.setOnClickListener(new o(wx5Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, g2i.o(-1, -2));
    }

    public final void V0() {
        if (this.f2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            this.f2 = -1;
        }
    }

    public final void W0() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        byte b = 1;
        byte b2 = 0;
        CharSequence[] charSequenceArr = {this.U1};
        tL_textWithEntities.entities = cw6.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        if (this.X1 != null) {
            this.T1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) rf6.M0(2131748415, null));
        spannableStringBuilder.setSpan(new je6(null, pm.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        age ageVar = new age();
        ageVar.to_lang = this.Z1;
        ageVar.flags |= 2;
        ageVar.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            ageVar.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(ageVar, new mc(b2), new saf(this, b));
        this.d2.O(true);
    }

    @Override // sz0, sy0
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.Q0;
        FrameLayout frameLayout = this.S1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override // sy0
    public final void l0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.l0();
            int u0 = ave.u0(ave.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                o0(u0);
            }
            if (frameLayout == null || !(frameLayout.getBackground() instanceof GradientDrawable) || u0 == this.g2) {
                return;
            }
            this.g2 = u0;
            ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{ave.q1(0.0f, u0), u0, u0});
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        k61 k61Var = this.T1;
        super.show();
        pz0 pz0Var = this.n1;
        if (pz0Var != null) {
            pz0Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            k61Var.setText("Use This Translation");
            k61Var.setOnClickListener(new raf(this, (byte) 3));
        }
    }
}
