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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yq3 extends FrameLayout implements hrd {
    public final LinearLayout a;
    public final LinearLayout b;
    public final zn c;
    public final pj6 d;
    public final ImageView e;
    public final ImageView f;
    public final vg0 h;
    public final bf0 n;
    public boolean r;

    public yq3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(an.M(9.0f), an.M(5.0f), an.M(9.0f), an.M(7.0f));
        bf0 bf0Var = new bf0(context, false);
        this.n = bf0Var;
        bf0Var.setStepFactor(0.56790125f);
        bf0Var.setVisibility(8);
        bf0Var.setCount(0);
        vg0 vg0Var = new vg0(context);
        this.h = vg0Var;
        vg0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(qo6.a0 ? an.M(24.0f) : 0, 0, qo6.a0 ? 0 : an.M(24.0f), 0);
        zn znVar = new zn(context);
        this.c = znVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        znVar.setEllipsize(truncateAt);
        znVar.setTextSize(1, 14.0f);
        znVar.setTypeface(an.o());
        znVar.setMaxLines(5);
        linearLayout.addView(znVar, tzg.p(-2, -2, 0.0f, (qo6.a0 ? 5 : 3) | 48));
        pj6 pj6Var = new pj6(context, null);
        this.d = pj6Var;
        pj6Var.setTextSize(1, 13.0f);
        pj6Var.setEllipsize(truncateAt);
        pj6Var.setMaxLines(5);
        linearLayout.addView(pj6Var, tzg.p(-1, -2, 0.0f, 48));
        e38.i(znVar);
        e38.i(pj6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (qo6.a0) {
            linearLayout2.addView(linearLayout, tzg.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(bf0Var, tzg.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(vg0Var, tzg.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(vg0Var, tzg.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(bf0Var, tzg.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, tzg.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, tzg.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, tzg.d(16, 16.0f, (qo6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(an.M(6.0f), an.M(6.0f), an.M(6.0f), an.M(6.0f));
        addView(imageView2, tzg.d(36, 36.0f, (qo6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        bf0 bf0Var = this.n;
        boolean z = min != bf0Var.a.n;
        if (min <= 1) {
            bf0Var.setAvatarsTextSize(an.M(22.0f));
            bf0Var.setSize(an.M(36.0f));
        } else {
            bf0Var.setAvatarsTextSize(an.M(20.0f));
            bf0Var.setSize(an.M(30.0f));
        }
        bf0Var.setCount(min);
        bf0Var.setVisibility(min <= 0 ? 8 : 0);
        bf0Var.getLayoutParams().width = min <= 1 ? an.M(36.0f) : an.M(xr1.i(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                bf0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        bf0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        zn znVar = this.c;
        znVar.setVisibility(i2);
        znVar.setText(charSequence);
        znVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? an.M(24.0f) : 0;
        if (qo6.a0) {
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
        Point point = an.q;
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
        super.setOnClickListener(new qk3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // hrd
    public final void updateColors() {
        this.c.setTextColor(ord.v0(null, this.r ? ord.k7 : ord.A6, false));
        int i = ord.s6;
        int v0 = ord.v0(null, i, false);
        pj6 pj6Var = this.d;
        pj6Var.setTextColor(v0);
        pj6Var.setLinkTextColor(ord.v0(null, ord.Rc, false));
        int v02 = ord.v0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(v02, mode);
        int v03 = ord.v0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(v03, mode);
        imageView.setBackground(grd.c(null, grd.b(ord.v0(null, grd.a, false))));
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
