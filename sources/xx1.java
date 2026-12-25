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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xx1 extends LinearLayout {
    public final z6c a;
    public final fr b;
    public final fr c;
    public Boolean d;
    public boolean e;
    public float f;

    public xx1(jo0 jo0Var, it1 it1Var, z6c z6cVar, Context context) {
        super(context);
        fr frVar = new fr(this);
        this.b = frVar;
        fr frVar2 = new fr(this);
        this.c = frVar2;
        this.a = z6cVar;
        zx1 c = zx1.c(jo0Var, it1Var, z6cVar, context);
        frVar.a = c;
        byte b = 1;
        c.setOnClickListener(new q30(b));
        slf.b((zx1) frVar.a, 0.065f, 2.0f);
        zx1 c2 = zx1.c(jo0Var, it1Var, z6cVar, context);
        frVar2.a = c2;
        c2.setOnClickListener(new q30(b));
        slf.b((zx1) frVar2.a, 0.065f, 2.0f);
        a(frVar, uo6.M0(2131745825, null), R.drawable.input_reply, false);
        a(frVar2, uo6.M0(2131750505, null), R.drawable.input_forward, true);
        setOrientation(0);
        setClipChildren(false);
        addView((zx1) frVar.a, eff.m(1.0f, 0, 56, 1, -1, 0));
        addView((zx1) frVar2.a, eff.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(fr frVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        textView.setCompoundDrawablePadding(cn.M(6.0f));
        textView.setTypeface(cn.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        frVar.b = textView;
        frVar.c = mutate;
        b(frVar);
        ((zx1) frVar.a).addView(textView, eff.e(-2, -2, 17));
    }

    public final void b(fr frVar) {
        z6c z6cVar = this.a;
        boolean h1 = d7c.h1(z6cVar);
        int u0 = d7c.u0(h1 ? d7c.A6 : d7c.Gl, z6cVar);
        int u02 = d7c.u0(h1 ? d7c.A6 : d7c.Fl, z6cVar);
        ((TextView) frVar.b).setTextColor(u0);
        ((Drawable) frVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(fr frVar) {
        float f = this.f * ((ep0) frVar.d).e;
        float f2 = (1.0f - f) * (-cn.M(54.0f));
        float interpolation = (1.0f - wp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (frVar == this.b) {
            interpolation *= -1.0f;
        }
        ((zx1) frVar.a).setTranslationX(interpolation);
        ((zx1) frVar.a).setTranslationY(f2);
        ((zx1) frVar.a).setAlpha(f);
        ((zx1) frVar.a).setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z6c z6cVar = this.a;
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        Boolean bool = this.d;
        if (bool == null || a != bool.booleanValue() || d7c.h1(z6cVar) != this.e) {
            this.e = d7c.h1(z6cVar);
            this.d = Boolean.valueOf(a);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (zx1) this.c.a;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((zx1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((zx1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
