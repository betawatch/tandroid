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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zj4 extends FrameLayout implements ptb {
    public ValueAnimator E;
    public boolean F;
    public final tm G;
    public final Paint H;
    public final /* synthetic */ FiltersSetupActivity I;
    public final ura a;
    public final TextView b;
    public final ImageView c;
    public int d;
    public int e;
    public final View f;
    public final ImageView h;
    public final yj4 n;
    public boolean r;
    public final ve6 s;
    public boolean w;
    public float x;
    public fg7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        super(context);
        stb stbVar;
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
        int i = xtb.Li;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        vub.s(imageView, i, null, mode);
        imageView.setContentDescription(pf6.M0(2131750662, null));
        imageView.setClickable(true);
        byte b = 16;
        addView(imageView, tye.d(48, 48.0f, (pf6.a0 ? 5 : 3) | 16, 7.0f, 0.0f, 6.0f, 0.0f));
        View view = new View(context);
        this.f = view;
        addView(view, tye.d(20, 20.0f, (pf6.a0 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        ura uraVar = new ura(context);
        this.a = uraVar;
        uraVar.setPadding(0, ol.M(4.0f), 0, ol.M(4.0f));
        vub.W(uraVar, xtb.G6, null);
        uraVar.setTextSize(16);
        uraVar.setMaxLines(1);
        uraVar.setGravity((pf6.a0 ? 5 : 3) | 16);
        Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
        vub.x(this, drawable, i, null, mode);
        uraVar.i(drawable);
        int i2 = xtb.Fi;
        stbVar = ((e) filtersSetupActivity).resourceProvider;
        uraVar.setEmojiColor(xtb.v0(i2, stbVar));
        boolean z = pf6.a0;
        addView(uraVar, tye.d(-1, -2.0f, (z ? 5 : 3) | 48, z ? 80.0f : 64.0f, 10.0f, z ? 64.0f : 80.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vub.X(textView, xtb.z6, null);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(pf6.a0 ? 5 : 3);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setPadding(0, 0, 0, 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z2 = pf6.a0;
        addView(textView, tye.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 80.0f : 64.0f, 35.0f, z2 ? 64.0f : 80.0f, 0.0f));
        textView.setVisibility(8);
        ve6 ve6Var = new ve6();
        this.s = ve6Var;
        ve6Var.D = true;
        ve6Var.t = 2.0f;
        int i3 = xtb.i6;
        int w0 = xtb.w0(null, i3, false);
        ve6Var.g(xtb.p1(0.4f, w0), xtb.p1(1.0f, w0), xtb.p1(0.9f, w0), xtb.p1(1.7f, w0));
        int M = ol.M(1.0f);
        ve6Var.x.setStrokeWidth(M);
        ve6Var.j(40.0f);
        yj4 yj4Var = new yj4(this, context, M, (byte) 0);
        this.n = yj4Var;
        ve6Var.setCallback(yj4Var);
        yj4Var.setFocusable(false);
        yj4Var.setScaleType(scaleType);
        eg0 f0 = xtb.f0(w0, 1, -1);
        rub M2 = vub.M(i3);
        yj4Var.setBackground(f0);
        vub.j(yj4Var, f0, null, M2, null);
        vub.s(yj4Var, i, null, mode);
        yj4Var.setContentDescription(pf6.M0(2131750661, null));
        yj4Var.setVisibility(8);
        yj4Var.setImageResource(R.drawable.msg_link_folder);
        vub.s(yj4Var, i, null, mode);
        boolean z3 = pf6.a0;
        addView(yj4Var, tye.d(40, 40.0f, (z3 ? 3 : 5) | 16, z3 ? 52.0f : 6.0f, 0.0f, z3 ? 6.0f : 52.0f, 0.0f));
        yj4Var.setOnClickListener(new kj3(this, b));
        ImageView imageView2 = new ImageView(context);
        this.h = imageView2;
        imageView2.setFocusable(false);
        imageView2.setScaleType(scaleType);
        eg0 f02 = xtb.f0(xtb.w0(null, i3, false), 1, -1);
        rub M3 = vub.M(i3);
        imageView2.setBackground(f02);
        vub.j(imageView2, f02, null, M3, null);
        vub.s(imageView2, i, null, mode);
        imageView2.setImageResource(R.drawable.msg_actions);
        imageView2.setContentDescription(pf6.M0(2131754834, null));
        addView(imageView2, tye.d(40, 40.0f, (pf6.a0 ? 3 : 5) | 16, 6.0f, 0.0f, 6.0f, 0.0f));
    }

    public fg7 getCurrentFilter() {
        return this.y;
    }

    public float getDraggingProgress() {
        return this.G.c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.G.d(this.F);
        if (d > 0.0f) {
            int w0 = xtb.w0(null, xtb.d6, false);
            Paint paint = this.H;
            paint.setColor(w0);
            paint.setAlpha((int) (255.0f * d));
            paint.setShadowLayer(ol.M(12.0f) * d, 0.0f, ol.M(3.0f), xtb.p1(d, 301989888));
            float M = ol.M(8.0f) * d;
            float M2 = ol.M(12.0f) * d;
            canvas.drawRoundRect(M, 0.0f, getWidth() - M, getHeight(), M2, M2, paint);
        }
        if (this.w && d < 1.0f) {
            int alpha = xtb.j0.getAlpha();
            xtb.j0.setAlpha((int) ((1.0f - d) * alpha));
            canvas.drawLine(pf6.a0 ? 0.0f : ol.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (pf6.a0 ? ol.M(62.0f) : 0), getMeasuredHeight() - 1, xtb.j0);
            xtb.j0.setAlpha(alpha);
        }
        fg7 fg7Var = this.y;
        if (fg7Var != null) {
            boolean z = fg7Var.p;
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
        ura uraVar = this.a;
        uraVar.setRightDrawableScale(i);
        uraVar.invalidate();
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

    @Override // ptb
    public final void updateColors() {
        stb stbVar;
        try {
            ura uraVar = this.a;
            if (uraVar != null) {
                int i = xtb.Fi;
                stbVar = ((e) this.I).resourceProvider;
                uraVar.setEmojiColor(xtb.v0(i, stbVar));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
