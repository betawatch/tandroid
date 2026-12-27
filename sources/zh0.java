// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class zh0 extends FrameLayout {
    public final krd a;
    public final je0 b;
    public final vg0 c;
    public final xh0 d;
    public final i5b e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public zh0(Context context, krd krdVar) {
        super(context);
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        this.h = new Paint(1);
        this.a = krdVar;
        View view = new View(context);
        this.r = view;
        addView(view, tzg.o(-1, -1));
        qsd.h(ord.b5, krdVar, view);
        je0Var.r = an.M(40.0f);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var);
        xh0 xh0Var = new xh0(context, (byte) 0);
        this.d = xh0Var;
        e38.i(xh0Var);
        e38.i(vg0Var);
        xh0Var.setTextSize(16);
        int i = ord.d5;
        qsd.W(xh0Var, i, krdVar);
        xh0Var.setGravity(qo6.a0 ? 5 : 3);
        addView(xh0Var);
        i5b i5bVar = new i5b(context);
        this.e = i5bVar;
        i5bVar.setTextSize(14);
        qsd.W(i5bVar, i, krdVar);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        addView(i5bVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(an.M(20.0f));
        qsd.O(radioButton, ord.d7, ord.y5, krdVar);
        addView(radioButton);
        d();
        if (b()) {
            return;
        }
        radioButton.setVisibility(8);
    }

    public int a() {
        return 0;
    }

    public boolean b() {
        return false;
    }

    public void c(boolean z, boolean z2) {
        RadioButton radioButton = this.f;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, true);
        }
    }

    public void d() {
        float f;
        float f2;
        float f3;
        float f4;
        this.c.setLayoutParams(tzg.d(40, 40.0f, (qo6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = qo6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (qo6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(tzg.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = qo6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (qo6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(tzg.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = qo6.a0;
        this.f.setLayoutParams(tzg.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = ord.u0(ord.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? e38.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (qo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(an.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        hr2 hr2Var = new hr2(2, drawable);
        drawable.setBounds(0, an.M(1.0f), an.M(11.0f), an.M(12.0f));
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(getFullHeight()), TLObject.FLAG_30));
    }

    public void setCellBackgroundVisible(boolean z) {
        this.r.setVisibility(z ? 0 : 8);
    }

    public void setDivider(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        i5b i5bVar = this.e;
        xh0 xh0Var = this.d;
        if (isEmpty) {
            xh0Var.setTranslationY(0.0f);
            i5bVar.setVisibility(8);
        } else {
            xh0Var.setTranslationY(an.M(-9.0f));
            i5bVar.setTranslationY(an.M(12.0f));
            i5bVar.l(charSequence, false);
            i5bVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (qo6.a0) {
                xh0Var.setTranslationX(an.M(40.0f));
                i5bVar.setTranslationX(an.M(40.0f));
            } else {
                xh0Var.setTranslationX(an.M(-40.0f));
                i5bVar.setTranslationX(an.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        qsd.W(this.e, i, this.a);
    }
}
