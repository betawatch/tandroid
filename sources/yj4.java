// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yj4 extends FrameLayout implements otb {
    public ValueAnimator E;
    public boolean F;
    public final tm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final tra a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final xj4 n;
    public boolean r;
    public final ue6 s;
    public boolean w;
    public float x;
    public eg7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        rtb rtbVar;
        this.I = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.G = new tm(this, 0L, 420L, j63.h);
        this.H = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = wtb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i, null, mode);
        imageView.setContentDescription(of6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, sye.d(48, 48.0f, (of6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, sye.d(20, 20.0f, (of6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        tra traVar = new tra(context);
        this.a = traVar;
        traVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        uub.W(traVar, wtb.G6, null);
        traVar.setTextSize(16);
        traVar.setMaxLines(1);
        traVar.setGravity((of6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        uub.x(this, drawable, i, null, mode);
        traVar.i(drawable);
        int i2 = wtb.Fi;
        rtbVar = ((e) filtersSetupActivity).resourceProvider;
        traVar.setEmojiColor(wtb.v0(i2, rtbVar));
        boolean z = of6.a0;
        addView(traVar, sye.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(of6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = of6.a0;
        addView(textView, sye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        ue6 ue6Var = new ue6();
        this.s = ue6Var;
        ue6Var.D = true;
        ue6Var.t = 2.0f;
        int i3 = wtb.i6;
        int w0 = wtb.w0(null, i3, false);
        ue6Var.g(wtb.p1(0.4f, w0), wtb.p1(1.0f, w0), wtb.p1(0.9f, w0), wtb.p1(1.7f, w0));
        int M = ol.M(1.0f);
        ue6Var.x.setStrokeWidth(M);
        ue6Var.j(40.0f);
        xj4 xj4Var = new xj4(this, context, M, (byte) 0);
        this.n = xj4Var;
        ue6Var.setCallback(xj4Var);
        xj4Var.setFocusable(false);
        xj4Var.setScaleType(scaleType);
        eg0 f0 = wtb.f0(w0, 1, -1);
        qub M2 = uub.M(i3);
        xj4Var.setBackground(f0);
        uub.j(xj4Var, f0, null, M2, null);
        uub.s(xj4Var, i, null, mode);
        xj4Var.setContentDescription(of6.M0(2131750661, null));
        xj4Var.setVisibility(8);
        xj4Var.setImageResource(R.drawable.msg_link_folder);
        uub.s(xj4Var, i, null, mode);
        boolean z3 = of6.a0;
        addView(xj4Var, sye.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        xj4Var.setOnClickListener(new kj3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        eg0 f02 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
        qub M3 = uub.M(i3);
        imageView2.setBackground(f02);
        uub.j(imageView2, f02, null, M3, null);
        uub.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(of6.M0(2131754834, null));
        addView(imageView2, sye.d(40, 40.0f, (of6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public eg7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = wtb.w0(null, wtb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(ol.M(12.0f) * d, 0.0f, ol.M(3.0f), wtb.p1(d, 301989888));
            float M = ol.M(8.0f) * d;
            float M2 = ol.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = wtb.j0.getAlpha();
            wtb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(62.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
            wtb.j0.setAlpha(alpha);
        }
        eg7 eg7Var = this.y;
        if (eg7Var != null) {
            boolean z = eg7Var.p;
            float f = this.x;
            if (z) {
                if (f != 1.0f) {
                    this.x = f + 0.10666667f;
                    invalidate();
                }
            } else if (f != 0.0f) {
                this.x = f - 0.10666667f;
                invalidate();
            }
        }
        float i = Utilities.i(this.x, 1.0f, 0.0f);
        this.x = i;
        tra traVar = this.a;
        traVar.setRightDrawableScale(i);
        traVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    public void setDragging(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override // otb
    public final void updateColors() {
        rtb rtbVar;
        try {
            tra traVar = this.a;
            if (traVar != null) {
                int i = wtb.Fi;
                rtbVar = ((e) this.I).resourceProvider;
                traVar.setEmojiColor(wtb.v0(i, rtbVar));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
