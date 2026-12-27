// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z6e extends e11 {
    public ImageView R1;
    public FrameLayout S1;
    public y71 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public h04 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public kce d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new r6e(this, (byte) 0), this.K0);
        this.d2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return "Translate";
    }

    @Override // e11
    public final void H0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(an.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(an.V1(0.6f, 1.0f, f2));
    }

    public final void U0(w66 w66Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = fqd.y8;
        int i2 = fqd.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(fqd.u0(i, this.K0), fqd.u0(i2, this.K0));
        c8Var.setSelectorColor(fqd.q1(0.12f, fqd.u0(i, this.K0)));
        c8Var.setOnClickListener(new p(w66Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, hyg.o(-1, -2));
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
        tL_textWithEntities.entities = c57.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        if (this.X1 != null) {
            this.T1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) oo6.M0(2131748418, null));
        spannableStringBuilder.setSpan(new xn6(null, an.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        uad uadVar = new uad();
        uadVar.to_lang = this.Z1;
        uadVar.flags |= 2;
        uadVar.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            uadVar.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(uadVar, new oc(b2), new r6e(this, b));
        this.d2.O(true);
    }

    @Override // e11, d01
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

    @Override // d01
    public final void m0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.m0();
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                p0(u0);
            }
            if (frameLayout == null || !(frameLayout.getBackground() instanceof GradientDrawable) || u0 == this.g2) {
                return;
            }
            this.g2 = u0;
            ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{fqd.q1(0.0f, u0), u0, u0});
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        y71 y71Var = this.T1;
        super.show();
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            y71Var.setText("Use This Translation");
            y71Var.setOnClickListener(new q6e(this, (byte) 3));
        }
    }
}
