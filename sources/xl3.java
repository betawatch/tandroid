// default package

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class xl3 extends FrameLayout implements xsb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final fm c;
    public final t96 d;
    public final ImageView e;
    public final ImageView f;
    public final ne0 h;
    public final tc0 n;
    public boolean r;

    public xl3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(gl.M(9.0f), gl.M(5.0f), gl.M(9.0f), gl.M(7.0f));
        tc0 tc0Var = new tc0(context, false);
        this.n = tc0Var;
        tc0Var.setStepFactor(0.56790125f);
        tc0Var.setVisibility(8);
        tc0Var.setCount(0);
        ne0 ne0Var = new ne0(context);
        this.h = ne0Var;
        ne0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ue6.a0 ? gl.M(24.0f) : 0, 0, ue6.a0 ? 0 : gl.M(24.0f), 0);
        fm fmVar = new fm(context);
        this.c = fmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fmVar.setEllipsize(truncateAt);
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        fmVar.setMaxLines(5);
        linearLayout.addView(fmVar, vxe.p(-2, -2, 0.0f, (ue6.a0 ? 5 : 3) | 48));
        t96 t96Var = new t96(context, null);
        this.d = t96Var;
        t96Var.setTextSize(1, 13.0f);
        t96Var.setEllipsize(truncateAt);
        t96Var.setMaxLines(5);
        linearLayout.addView(t96Var, vxe.p(-1, -2, 0.0f, 48));
        or7.i(fmVar);
        or7.i(t96Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (ue6.a0) {
            linearLayout2.addView(linearLayout, vxe.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(tc0Var, vxe.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(ne0Var, vxe.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(ne0Var, vxe.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(tc0Var, vxe.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, vxe.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, vxe.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, vxe.d(16, 16.0f, (ue6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(gl.M(6.0f), gl.M(6.0f), gl.M(6.0f), gl.M(6.0f));
        addView(imageView2, vxe.d(36, 36.0f, (ue6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        tc0 tc0Var = this.n;
        boolean z = min != tc0Var.a.n;
        if (min <= 1) {
            tc0Var.setAvatarsTextSize(gl.M(22.0f));
            tc0Var.setSize(gl.M(36.0f));
        } else {
            tc0Var.setAvatarsTextSize(gl.M(20.0f));
            tc0Var.setSize(gl.M(30.0f));
        }
        tc0Var.setCount(min);
        tc0Var.setVisibility(min <= 0 ? 8 : 0);
        tc0Var.getLayoutParams().width = min <= 1 ? gl.M(36.0f) : gl.M(pp1.h(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                tc0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        tc0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        fm fmVar = this.c;
        fmVar.setVisibility(i2);
        fmVar.setText(charSequence);
        fmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? gl.M(24.0f) : 0;
        if (ue6.a0) {
            i = M;
            M = 0;
        } else {
            i = 0;
        }
        this.b.setPadding(i, 0, M, 0);
        updateColors();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Point point = gl.q;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
        LinearLayout linearLayout = this.b;
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(linearLayout.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(point.y, TLObject.FLAG_31));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight(), TLObject.FLAG_30));
        this.f.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.n.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.h.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
        this.e.setTranslationY((getPaddingBottom() - getPaddingTop()) / 2.0f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(new pf3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // xsb
    public final void updateColors() {
        this.c.setTextColor(etb.w0(null, this.r ? etb.q7 : etb.G6, false));
        int i = etb.y6;
        int w0 = etb.w0(null, i, false);
        t96 t96Var = this.d;
        t96Var.setTextColor(w0);
        t96Var.setLinkTextColor(etb.w0(null, etb.Xc, false));
        int w02 = etb.w0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(w02, mode);
        int w03 = etb.w0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(w03, mode);
        imageView.setBackground(wsb.c(null, wsb.b(etb.w0(null, wsb.a, false))));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
