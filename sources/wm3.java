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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wm3 extends FrameLayout implements kvb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final tm c;
    public final db6 d;
    public final ImageView e;
    public final ImageView f;
    public final gf0 h;
    public final md0 n;
    public boolean r;

    public wm3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(ul.M(9.0f), ul.M(5.0f), ul.M(9.0f), ul.M(7.0f));
        md0 md0Var = new md0(context, false);
        this.n = md0Var;
        md0Var.setStepFactor(0.56790125f);
        md0Var.setVisibility(8);
        md0Var.setCount(0);
        gf0 gf0Var = new gf0(context);
        this.h = gf0Var;
        gf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(fg6.a0 ? ul.M(24.0f) : 0, 0, fg6.a0 ? 0 : ul.M(24.0f), 0);
        tm tmVar = new tm(context);
        this.c = tmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        tmVar.setEllipsize(truncateAt);
        tmVar.setTextSize(1, 14.0f);
        tmVar.setTypeface(ul.o());
        tmVar.setMaxLines(5);
        linearLayout.addView(tmVar, n0f.p(-2, -2, 0.0f, (fg6.a0 ? 5 : 3) | 48));
        db6 db6Var = new db6(context, null);
        this.d = db6Var;
        db6Var.setTextSize(1, 13.0f);
        db6Var.setEllipsize(truncateAt);
        db6Var.setMaxLines(5);
        linearLayout.addView(db6Var, n0f.p(-1, -2, 0.0f, 48));
        yt7.i(tmVar);
        yt7.i(db6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (fg6.a0) {
            linearLayout2.addView(linearLayout, n0f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(md0Var, n0f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(gf0Var, n0f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(gf0Var, n0f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(md0Var, n0f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, n0f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, n0f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, n0f.d(16, 16.0f, (fg6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(ul.M(6.0f), ul.M(6.0f), ul.M(6.0f), ul.M(6.0f));
        addView(imageView2, n0f.d(36, 36.0f, (fg6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        md0 md0Var = this.n;
        boolean z = min != md0Var.a.n;
        if (min <= 1) {
            md0Var.setAvatarsTextSize(ul.M(22.0f));
            md0Var.setSize(ul.M(36.0f));
        } else {
            md0Var.setAvatarsTextSize(ul.M(20.0f));
            md0Var.setSize(ul.M(30.0f));
        }
        md0Var.setCount(min);
        md0Var.setVisibility(min <= 0 ? 8 : 0);
        md0Var.getLayoutParams().width = min <= 1 ? ul.M(36.0f) : ul.M(iq1.j(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                md0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        md0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        tm tmVar = this.c;
        tmVar.setVisibility(i2);
        tmVar.setText(charSequence);
        tmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? ul.M(24.0f) : 0;
        if (fg6.a0) {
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
        Point point = ul.q;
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
        super.setOnClickListener(new og3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // kvb
    public final void updateColors() {
        this.c.setTextColor(svb.x0(null, this.r ? svb.q7 : svb.G6, false));
        int i = svb.y6;
        int x0 = svb.x0(null, i, false);
        db6 db6Var = this.d;
        db6Var.setTextColor(x0);
        db6Var.setLinkTextColor(svb.x0(null, svb.Xc, false));
        int x02 = svb.x0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(x02, mode);
        int x03 = svb.x0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(x03, mode);
        imageView.setBackground(jvb.c(null, jvb.b(svb.x0(null, jvb.a, false))));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
