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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zl4 extends FrameLayout implements tie {
    public ValueAnimator H;
    public boolean I;
    public final sn J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final hua a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final yl4 n;
    public boolean r;
    public final qh6 s;
    public boolean w;
    public float x;
    public ni7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        wie wieVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new sn(this, 0L, 420L, h63.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = aje.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.s(imageView, i, null, mode);
        imageView.setContentDescription(ki6.M0(2131750628, null));
        imageView.setClickable(true);
        addView(imageView, nqh.d(48, 48.0f, (ki6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, nqh.d(20, 20.0f, (ki6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        hua huaVar = new hua(context);
        this.a = huaVar;
        huaVar.setPadding(0, nm.M(4.0f), 0, nm.M(4.0f));
        cke.W(huaVar, aje.A6, null);
        huaVar.setTextSize(16);
        huaVar.setMaxLines(1);
        huaVar.setGravity((ki6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        cke.x(this, drawable, i, null, mode);
        huaVar.i(drawable);
        int i2 = aje.xi;
        wieVar = ((e) filtersSetupActivity).resourceProvider;
        huaVar.setEmojiColor(aje.u0(i2, wieVar));
        boolean z = ki6.a0;
        addView(huaVar, nqh.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, aje.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(ki6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = ki6.a0;
        addView(textView, nqh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        qh6 qh6Var = new qh6();
        this.s = qh6Var;
        qh6Var.D = true;
        qh6Var.t = 2.0f;
        int i3 = aje.c6;
        int v0 = aje.v0(null, i3, false);
        qh6Var.h(aje.q1(0.4f, v0), aje.q1(1.0f, v0), aje.q1(0.9f, v0), aje.q1(1.7f, v0));
        int M = nm.M(1.0f);
        qh6Var.x.setStrokeWidth(M);
        qh6Var.k(40.0f);
        yl4 yl4Var = new yl4(this, context, M, (byte) 0);
        this.n = yl4Var;
        qh6Var.setCallback(yl4Var);
        yl4Var.setFocusable(false);
        yl4Var.setScaleType(scaleType);
        wu9 d0 = aje.d0(v0, 1, -1);
        yje M2 = cke.M(i3);
        yl4Var.setBackground(d0);
        cke.j(yl4Var, d0, null, M2, null);
        cke.s(yl4Var, i, null, mode);
        yl4Var.setContentDescription(ki6.M0(2131750627, null));
        yl4Var.setVisibility(8);
        yl4Var.setImageResource(R.drawable.msg_link_folder);
        cke.s(yl4Var, i, null, mode);
        boolean z3 = ki6.a0;
        addView(yl4Var, nqh.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        yl4Var.setOnClickListener(new th3(this, (byte) 18));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        wu9 d02 = aje.d0(aje.v0(null, i3, false), 1, -1);
        yje M3 = cke.M(i3);
        imageView2.setBackground(d02);
        cke.j(imageView2, d02, null, M3, null);
        cke.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(ki6.M0(2131754834, null));
        addView(imageView2, nqh.d(40, 40.0f, (ki6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ni7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float e = this.J.e(this.I);
        if (e > 0.0f) {
            int v0 = aje.v0(null, aje.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * e));
            paint.setShadowLayer(nm.M(12.0f) * e, 0.0f, nm.M(3.0f), aje.q1(e, 301989888));
            float M = nm.M(8.0f) * e;
            float M2 = nm.M(12.0f) * e;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && e < 1.0f) {
            int alpha = aje.h0.getAlpha();
            aje.h0.setAlpha((int) ((1.0f - e) * alpha));
            canvas.drawLine(ki6.a0 ? 0.0f : nm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? nm.M(62.0f) : 0), getMeasuredHeight() - 1, aje.h0);
            aje.h0.setAlpha(alpha);
        }
        ni7 ni7Var = this.y;
        if (ni7Var != null) {
            boolean z = ni7Var.p;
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
        hua huaVar = this.a;
        huaVar.setRightDrawableScale(i);
        huaVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    public void setDragging(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        invalidate();
    }

    public void setOnOptionsClick(View.OnClickListener onClickListener) {
        this.h.setOnClickListener(onClickListener);
    }

    public void setOnReorderButtonTouchListener(View.OnTouchListener onTouchListener) {
        this.c.setOnTouchListener(onTouchListener);
    }

    @Override // tie
    public final void updateColors() {
        wie wieVar;
        try {
            hua huaVar = this.a;
            if (huaVar != null) {
                int i = aje.xi;
                wieVar = ((e) this.L).resourceProvider;
                huaVar.setEmojiColor(aje.u0(i, wieVar));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
