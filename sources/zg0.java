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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class zg0 extends FrameLayout {
    public final ave a;
    public final md0 b;
    public final vf0 c;
    public final xg0 d;
    public final nka e;
    public final RadioButton f;
    public final Paint h;
    public boolean n;
    public final View r;

    public zg0(Context context, ave aveVar) {
        super(context);
        md0 md0Var = new md0((ave) null);
        this.b = md0Var;
        this.h = new Paint(1);
        this.a = aveVar;
        View view = new View(context);
        this.r = view;
        addView(view, f2i.o(-1, -1));
        fwe.h(eve.b5, aveVar, view);
        md0Var.r = pm.M(40.0f);
        vf0 vf0Var = new vf0(context);
        this.c = vf0Var;
        vf0Var.setRoundRadius(pm.M(20.0f));
        addView(vf0Var);
        xg0 xg0Var = new xg0(context, (byte) 0);
        this.d = xg0Var;
        jq7.i(xg0Var);
        jq7.i(vf0Var);
        xg0Var.setTextSize(16);
        int i = eve.d5;
        fwe.W(xg0Var, i, aveVar);
        xg0Var.setGravity(md6.a0 ? 5 : 3);
        addView(xg0Var);
        nka nkaVar = new nka(context);
        this.e = nkaVar;
        nkaVar.setTextSize(14);
        fwe.W(nkaVar, i, aveVar);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        addView(nkaVar);
        RadioButton radioButton = new RadioButton(context);
        this.f = radioButton;
        radioButton.setSize(pm.M(20.0f));
        fwe.O(radioButton, eve.d7, eve.y5, aveVar);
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
        this.c.setLayoutParams(f2i.d(40, 40.0f, (md6.a0 ? 5 : 3) | 16, b() ? 53.0f : 16.0f, 0.0f, b() ? 53.0f : 16.0f, 0.0f));
        boolean z = md6.a0;
        int i = (z ? 5 : 3) | 16;
        if (z) {
            f = 20.0f;
        } else {
            f = b() ? 105 : 70;
        }
        if (md6.a0) {
            f2 = b() ? 105 : 70;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(f2i.d(-1, -2.0f, i, f, 0.0f, f2, 0.0f));
        boolean z2 = md6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        if (z2) {
            f3 = 20.0f;
        } else {
            f3 = b() ? 105 : 70;
        }
        if (md6.a0) {
            f4 = b() ? 105 : 70;
        } else {
            f4 = 20.0f;
        }
        this.e.setLayoutParams(f2i.d(-1, -2.0f, i2, f3, 0.0f, f4, 0.0f));
        boolean z3 = md6.a0;
        this.f.setLayoutParams(f2i.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 15.0f : 20.0f, 0.0f, z3 ? 20.0f : 15.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.n) {
            int u0 = eve.u0(eve.X6, this.a);
            Paint paint = this.h;
            paint.setColor(u0);
            int i = b() ? jq7.p1 : 70;
            if (this.c.getVisibility() == 8) {
                i -= 40;
            }
            int a = a() + i;
            if (md6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(a), getHeight(), paint);
            } else {
                canvas.drawRect(pm.M(a), getHeight() - 1, getWidth(), getHeight(), paint);
            }
        }
    }

    public final SpannableStringBuilder e(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        jm2 jm2Var = new jm2(2, drawable);
        drawable.setBounds(0, pm.M(1.0f), pm.M(11.0f), pm.M(12.0f));
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    public int getFullHeight() {
        return 56;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(getFullHeight()), TLObject.FLAG_30));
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
        nka nkaVar = this.e;
        xg0 xg0Var = this.d;
        if (isEmpty) {
            xg0Var.setTranslationY(0.0f);
            nkaVar.setVisibility(8);
        } else {
            xg0Var.setTranslationY(pm.M(-9.0f));
            nkaVar.setTranslationY(pm.M(12.0f));
            nkaVar.l(charSequence, false);
            nkaVar.setVisibility(0);
        }
        if (this.c.getVisibility() == 8) {
            if (md6.a0) {
                xg0Var.setTranslationX(pm.M(40.0f));
                nkaVar.setTranslationX(pm.M(40.0f));
            } else {
                xg0Var.setTranslationX(pm.M(-40.0f));
                nkaVar.setTranslationX(pm.M(-40.0f));
            }
        }
    }

    public void setSubtitleColorKey(int i) {
        fwe.W(this.e, i, this.a);
    }
}
