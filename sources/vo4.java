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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vo4 extends FrameLayout implements c6c {
    public ValueAnimator H;
    public boolean I;
    public final hn J;
    public final Paint K;
    public final /* synthetic */ FiltersSetupActivity L;
    public final t3b a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final uo4 n;
    public boolean r;
    public final um6 s;
    public boolean w;
    public float x;
    public ko7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        f6c f6cVar;
        this.L = filtersSetupActivity;
        this.d = -2;
        this.e = -1;
        this.r = false;
        this.J = new hn(this, 0L, 420L, i83.h);
        this.K = new Paint(1);
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.list_reorder);
        int i = j6c.Di;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i, null, mode);
        imageView.setContentDescription(on6.M0(2131750664, null));
        imageView.setClickable(true);
        addView(imageView, zdf.d(48, 48.0f, (on6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, zdf.d(20, 20.0f, (on6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(16);
        t3bVar.setMaxLines(1);
        t3bVar.setGravity((on6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        m7c.x(this, drawable, i, null, mode);
        t3bVar.i(drawable);
        int i2 = j6c.xi;
        f6cVar = ((e) filtersSetupActivity).resourceProvider;
        t3bVar.setEmojiColor(j6c.u0(i2, f6cVar));
        boolean z = on6.a0;
        addView(t3bVar, zdf.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        m7c.X(textView, j6c.t6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(on6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = on6.a0;
        addView(textView, zdf.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        um6 um6Var = new um6();
        this.s = um6Var;
        um6Var.D = true;
        um6Var.t = 2.0f;
        int i3 = j6c.c6;
        int v0 = j6c.v0(null, i3, false);
        um6Var.h(j6c.p1(0.4f, v0), j6c.p1(1.0f, v0), j6c.p1(0.9f, v0), j6c.p1(1.7f, v0));
        int M = cm.M(1.0f);
        um6Var.x.setStrokeWidth(M);
        um6Var.k(40.0f);
        uo4 uo4Var = new uo4(this, context, M, (byte) 0);
        this.n = uo4Var;
        um6Var.setCallback(uo4Var);
        uo4Var.setFocusable(false);
        uo4Var.setScaleType(scaleType);
        w2a c0 = j6c.c0(v0, 1, -1);
        i7c M2 = m7c.M(i3);
        uo4Var.setBackground(c0);
        m7c.j(uo4Var, c0, null, M2, null);
        m7c.s(uo4Var, i, null, mode);
        uo4Var.setContentDescription(on6.M0(2131750663, null));
        uo4Var.setVisibility(8);
        uo4Var.setImageResource(R.drawable.msg_link_folder);
        m7c.s(uo4Var, i, null, mode);
        boolean z3 = on6.a0;
        addView(uo4Var, zdf.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        uo4Var.setOnClickListener(new kk3(this, (byte) 17));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        w2a c02 = j6c.c0(j6c.v0(null, i3, false), 1, -1);
        i7c M3 = m7c.M(i3);
        imageView2.setBackground(c02);
        m7c.j(imageView2, c02, null, M3, null);
        m7c.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(on6.M0(2131754834, null));
        addView(imageView2, zdf.d(40, 40.0f, (on6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public ko7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.J.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.J.d(this.I);
        if (d > 0.0f) {
            int v0 = j6c.v0(null, j6c.X5, false);
            Paint paint = this.K;
            paint.setColor(v0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(cm.M(12.0f) * d, 0.0f, cm.M(3.0f), j6c.p1(d, 301989888));
            float M = cm.M(8.0f) * d;
            float M2 = cm.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = j6c.h0.getAlpha();
            j6c.h0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(62.0f) : 0), getMeasuredHeight() - 1, j6c.h0);
            j6c.h0.setAlpha(alpha);
        }
        ko7 ko7Var = this.y;
        if (ko7Var != null) {
            boolean z = ko7Var.p;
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
        t3b t3bVar = this.a;
        t3bVar.setRightDrawableScale(i);
        t3bVar.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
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

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar;
        try {
            t3b t3bVar = this.a;
            if (t3bVar != null) {
                int i = j6c.xi;
                f6cVar = ((e) this.L).resourceProvider;
                t3bVar.setEmojiColor(j6c.u0(i, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
