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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class zh0 extends FrameLayout {
    public final bqd a;
    public final je0 b;
    public final vg0 c;
    public final xh0 d;
    public final j4b e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public zh0(Context context, bqd bqdVar) {
        super(context);
        je0 je0Var = new je0((bqd) null);
        this.b = je0Var;
        this.h = new Paint(1);
        this.a = bqdVar;
        View view = new View(context);
        this.r = view;
        addView(view, hyg.o(-1, -1));
        hrd.h(fqd.b5, bqdVar, view);
        je0Var.r = an.M(40.0f);
        vg0 vg0Var = new vg0(context);
        this.c = vg0Var;
        vg0Var.setRoundRadius(an.M(20.0f));
        addView(vg0Var);
        xh0 xh0Var = new xh0(context, (byte) 0);
        this.d = xh0Var;
        q28.i(xh0Var);
        q28.i(vg0Var);
        xh0Var.setTextSize(16);
        int i = fqd.d5;
        hrd.W(xh0Var, i, bqdVar);
        xh0Var.setGravity(oo6.a0 ? 5 : 3);
        addView(xh0Var);
        j4b j4bVar = new j4b(context);
        this.e = j4bVar;
        j4bVar.setTextSize(14);
        hrd.W(j4bVar, i, bqdVar);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        addView(j4bVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(an.M(20.0f));
        hrd.O(radioButton, fqd.d7, fqd.y5, bqdVar);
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
        this.c.setLayoutParams(hyg.d(40, 40.0f, (oo6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = oo6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (oo6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(hyg.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = oo6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (oo6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(hyg.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = oo6.a0;
        this.f.setLayoutParams(hyg.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = fqd.u0(fqd.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? q28.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (oo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - an.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(an.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        gr2 gr2Var = new gr2(2, drawable);
        drawable.setBounds(0, an.M(1.0f), an.M(11.0f), an.M(12.0f));
        spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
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
        j4b j4bVar = this.e;
        xh0 xh0Var = this.d;
        if (isEmpty) {
            xh0Var.setTranslationY(0.0f);
            j4bVar.setVisibility(8);
        } else {
            xh0Var.setTranslationY(an.M(-9.0f));
            j4bVar.setTranslationY(an.M(12.0f));
            j4bVar.l(charSequence, false);
            j4bVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (oo6.a0) {
                xh0Var.setTranslationX(an.M(40.0f));
                j4bVar.setTranslationX(an.M(40.0f));
            } else {
                xh0Var.setTranslationX(an.M(-40.0f));
                j4bVar.setTranslationX(an.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        hrd.W(this.e, i, this.a);
    }
}
