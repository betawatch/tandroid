// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zv1 extends LinearLayout {
    public final ule a;
    public final qq b;
    public final qq c;
    public Boolean d;
    public boolean e;
    public float f;

    public zv1(kn0 kn0Var, ur1 ur1Var, ule uleVar, Context context) {
        super(context);
        qq qqVar = new qq(this);
        this.b = qqVar;
        qq qqVar2 = new qq(this);
        this.c = qqVar2;
        this.a = uleVar;
        bw1 c = bw1.c(kn0Var, ur1Var, uleVar, context);
        qqVar.a = c;
        byte b = 1;
        c.setOnClickListener(new z20(b));
        u0i.b((bw1) qqVar.a, 0.065f, 2.0f);
        bw1 c2 = bw1.c(kn0Var, ur1Var, uleVar, context);
        qqVar2.a = c2;
        c2.setOnClickListener(new z20(b));
        u0i.b((bw1) qqVar2.a, 0.065f, 2.0f);
        a(qqVar, fj6.M0(2131745792, null), R.drawable.input_reply, false);
        a(qqVar2, fj6.M0(2131750505, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((bw1) qqVar.a, euh.m(1.0f, 0, 56, 1, -1, 0));
        addView((bw1) qqVar2.a, euh.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(qq qqVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(nm.M(6.0f));
        textView.setTypeface(nm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        qqVar.b = textView;
        qqVar.c = mutate;
        b(qqVar);
        ((bw1) qqVar.a).addView(textView, euh.e(-2, -2, 17));
    }

    public final void b(qq qqVar) {
        ule uleVar = this.a;
        boolean h1 = yle.h1(uleVar);
        int u0 = yle.u0(h1 ? yle.A6 : yle.Gl, uleVar);
        int u02 = yle.u0(h1 ? yle.A6 : yle.Fl, uleVar);
        ((TextView) qqVar.b).setTextColor(u0);
        ((Drawable) qqVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(qq qqVar) {
        float f = this.f * ((fo0) qqVar.d).e;
        float f2 = (1.0f - f) * (-nm.M(54.0f));
        float interpolation = (1.0f - hp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (qqVar == this.b) {
            interpolation *= -1.0f;
        }
        ((bw1) qqVar.a).setTranslationX(interpolation);
        ((bw1) qqVar.a).setTranslationY(f2);
        ((bw1) qqVar.a).setAlpha(f);
        ((bw1) qqVar.a).setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ule uleVar = this.a;
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        Boolean bool = this.d;
        if (bool == null || a != bool.booleanValue() || yle.h1(uleVar) != this.e) {
            this.e = yle.h1(uleVar);
            this.d = Boolean.valueOf(a);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (bw1) this.c.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((bw1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((bw1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
