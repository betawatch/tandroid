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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zm3 extends FrameLayout implements bwb {
    public final LinearLayout a;
    public final LinearLayout b;
    public final zm c;
    public final hc6 d;
    public final ImageView e;
    public final ImageView f;
    public final lf0 h;
    public final rd0 n;
    public boolean r;

    public zm3(Context context) {
        super(context);
        setWillNotDraw(false);
        setPadding(am.M(9.0f), am.M(5.0f), am.M(9.0f), am.M(7.0f));
        rd0 rd0Var = new rd0(context, false);
        this.n = rd0Var;
        rd0Var.setStepFactor(0.56790125f);
        rd0Var.setVisibility(8);
        rd0Var.setCount(0);
        lf0 lf0Var = new lf0(context);
        this.h = lf0Var;
        lf0Var.setVisibility(8);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(jh6.a0 ? am.M(24.0f) : 0, 0, jh6.a0 ? 0 : am.M(24.0f), 0);
        zm zmVar = new zm(context);
        this.c = zmVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        zmVar.setEllipsize(truncateAt);
        zmVar.setTextSize(1, 14.0f);
        zmVar.setTypeface(am.o());
        zmVar.setMaxLines(5);
        linearLayout.addView(zmVar, b1f.p(-2, -2, 0.0f, (jh6.a0 ? 5 : 3) | 48));
        hc6 hc6Var = new hc6(context, null);
        this.d = hc6Var;
        hc6Var.setTextSize(1, 13.0f);
        hc6Var.setEllipsize(truncateAt);
        hc6Var.setMaxLines(5);
        linearLayout.addView(hc6Var, b1f.p(-1, -2, 0.0f, 48));
        ru7.i(zmVar);
        ru7.i(hc6Var);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a = linearLayout2;
        linearLayout2.setOrientation(0);
        if (jh6.a0) {
            linearLayout2.addView(linearLayout, b1f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
            linearLayout2.addView(rd0Var, b1f.d(0, -1.0f, 16, 0.0f, 0.0f, -2.0f, 0.0f));
            linearLayout2.addView(lf0Var, b1f.d(36, 36.0f, 21, 0.0f, 0.0f, -2.0f, 0.0f));
        } else {
            linearLayout2.addView(lf0Var, b1f.d(36, 36.0f, 19, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(rd0Var, b1f.d(0, -1.0f, 16, -2.0f, 0.0f, 0.0f, 0.0f));
            linearLayout2.addView(linearLayout, b1f.d(-1, -1.0f, 16, 7.0f, 0.0f, 7.0f, 0.0f));
        }
        addView(linearLayout2, b1f.c(-1.0f, -1));
        linearLayout2.setClipChildren(false);
        linearLayout2.setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setImageResource(R.drawable.arrow_newchat);
        addView(imageView, b1f.d(16, 16.0f, (jh6.a0 ? 3 : 5) | 16, 4.0f, 0.0f, 4.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.f = imageView2;
        imageView2.setImageResource(R.drawable.msg_close);
        imageView2.setPadding(am.M(6.0f), am.M(6.0f), am.M(6.0f), am.M(6.0f));
        addView(imageView2, b1f.d(36, 36.0f, (jh6.a0 ? 3 : 5) | 16, -4.0f, 0.0f, -4.0f, 0.0f));
        imageView2.setVisibility(8);
        setClipToPadding(false);
        setClipChildren(false);
        updateColors();
    }

    public final void a(int i, ArrayList arrayList) {
        int min = Math.min(3, arrayList == null ? 0 : arrayList.size());
        rd0 rd0Var = this.n;
        boolean z = min != rd0Var.a.n;
        if (min <= 1) {
            rd0Var.setAvatarsTextSize(am.M(22.0f));
            rd0Var.setSize(am.M(36.0f));
        } else {
            rd0Var.setAvatarsTextSize(am.M(20.0f));
            rd0Var.setSize(am.M(30.0f));
        }
        rd0Var.setCount(min);
        rd0Var.setVisibility(min <= 0 ? 8 : 0);
        rd0Var.getLayoutParams().width = min <= 1 ? am.M(36.0f) : am.M(kq1.j(min, 1, 18, 30));
        if (z) {
            this.a.requestLayout();
        }
        if (arrayList != null) {
            int i2 = 0;
            while (i2 < 3) {
                rd0Var.b(i2, i, i2 >= arrayList.size() ? null : (TLObject) arrayList.get(i2));
                i2++;
            }
        }
        rd0Var.a(false);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2) {
        c(charSequence, charSequence2, true, false);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        int i;
        this.r = z2;
        int i2 = TextUtils.isEmpty(charSequence) ? 8 : 0;
        zm zmVar = this.c;
        zmVar.setVisibility(i2);
        zmVar.setText(charSequence);
        zmVar.setCompoundDrawables(null, null, null, null);
        this.d.setText(charSequence2);
        this.e.setVisibility(z ? 0 : 8);
        this.f.setVisibility(8);
        int M = z ? am.M(24.0f) : 0;
        if (jh6.a0) {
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
        Point point = am.q;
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
        super.setOnClickListener(new sg3(this, onClickListener, (byte) 7));
    }

    public void setOnCloseListener(View.OnClickListener onClickListener) {
        this.e.setVisibility(4);
        ImageView imageView = this.f;
        imageView.setVisibility(0);
        imageView.setOnClickListener(onClickListener);
    }

    @Override // bwb
    public final void updateColors() {
        this.c.setTextColor(jwb.x0(null, this.r ? jwb.q7 : jwb.G6, false));
        int i = jwb.y6;
        int x0 = jwb.x0(null, i, false);
        hc6 hc6Var = this.d;
        hc6Var.setTextColor(x0);
        hc6Var.setLinkTextColor(jwb.x0(null, jwb.Xc, false));
        int x02 = jwb.x0(null, i, false);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.e.setColorFilter(x02, mode);
        int x03 = jwb.x0(null, i, false);
        ImageView imageView = this.f;
        imageView.setColorFilter(x03, mode);
        imageView.setBackground(awb.c(null, awb.b(jwb.x0(null, awb.a, false))));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCompact(boolean z) {
    }
}
