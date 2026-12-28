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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yn3 extends FrameLayout implements tie {
    public final LinearLayout a;
    public final LinearLayout b;
    public final mn c;
    public final kd6 d;
    public final ImageView e;
    public final ImageView f;
    public final cg0 h;
    public final ie0 n;
    public boolean r;

    public yn3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(nm.M(9.0f), nm.M(5.0f), nm.M(9.0f), nm.M(7.0f));
        ie0 ie0Var = new ie0(context, false);
        this.n = ie0Var;
        ie0Var.setStepFactor(0.56790125f);
        ie0Var.setVisibility(8);
        ie0Var.setCount(0);
        cg0 cg0Var = new cg0(context);
        this.h = cg0Var;
        cg0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ki6.a0 ? nm.M(24.0f) : 0, 0, ki6.a0 ? 0 : nm.M(24.0f), 0);
        mn mnVar = new mn(context);
        this.c = mnVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        mnVar.setEllipsize(truncateAt);
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        mnVar.setMaxLines(5);
        linearLayout.addView(mnVar, nqh.p(-2, -2, 0.0f, (ki6.a0 ? 5 : 3) | 48));
        kd6 kd6Var = new kd6(context, null);
        this.d = kd6Var;
        kd6Var.setTextSize(1, 13.0f);
        kd6Var.setEllipsize(truncateAt);
        kd6Var.setMaxLines(5);
        linearLayout.addView(kd6Var, nqh.p(-1, -2, 0.0f, 48));
        yv7.i(mnVar);
        yv7.i(kd6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (ki6.a0) {
            linearLayout2.addView(linearLayout, nqh.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(ie0Var, nqh.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(cg0Var, nqh.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(cg0Var, nqh.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(ie0Var, nqh.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, nqh.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, nqh.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, nqh.d(16, 16.0f, (ki6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(nm.M(6.0f), nm.M(6.0f), nm.M(6.0f), nm.M(6.0f));
        addView(imageView2, nqh.d(36, 36.0f, (ki6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        ie0 ie0Var = this.n;
        boolean z = min != ie0Var.a.n;
        if (min <= 1) {
            ie0Var.setAvatarsTextSize(nm.M(22.0f));
            ie0Var.setSize(nm.M(36.0f));
        } else {
            ie0Var.setAvatarsTextSize(nm.M(20.0f));
            ie0Var.setSize(nm.M(30.0f));
        }
        ie0Var.setCount(min);
        ie0Var.setVisibility(min <= 0 ? 8 : 0);
        ie0Var.getLayoutParams().width = min <= 1 ? nm.M(36.0f) : nm.M(mq1.i(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                ie0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        ie0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        mn mnVar = this.c;
        mnVar.setVisibility(i2);
        mnVar.setText(charSequence);
        mnVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? nm.M(24.0f) : 0;
        if (ki6.a0) {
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
        Point point = nm.q;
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
        super.setOnClickListener(new uh3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // tie
    public final void updateColors() {
        this.c.setTextColor(aje.v0(null, this.r ? aje.k7 : aje.A6, false));
        int i = aje.s6;
        int v0 = aje.v0(null, i, false);
        kd6 kd6Var = this.d;
        kd6Var.setTextColor(v0);
        kd6Var.setLinkTextColor(aje.v0(null, aje.Rc, false));
        int v02 = aje.v0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = aje.v0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(sie.c(null, sie.b(aje.v0(null, sie.a, false))));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
