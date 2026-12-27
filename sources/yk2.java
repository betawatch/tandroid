// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.q;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yk2 extends LinearLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public View d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(Context context, bqd bqdVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 7:
                super(context);
                setOrientation(1);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                xjd xjdVar = new xjd(context, 70, 0);
                frameLayout.addView(xjdVar, hyg.c(-1.0f, -1));
                gxe gxeVar = new gxe(q28.z2, context, false);
                this.b = gxeVar;
                gxeVar.setStarParticlesView(xjdVar);
                frameLayout.addView(gxeVar, hyg.d(q28.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                gxeVar.setPaused(false);
                addView(frameLayout, hyg.c(180.0f, -1));
                TextView textView = new TextView(context);
                this.c = textView;
                rw2.t(textView, 1, 20.0f);
                int i = fqd.d5;
                hrd.X(textView, i, bqdVar);
                textView.setGravity(17);
                addView(textView, hyg.t(-2, -2, 1, 0, 2, 0, 0));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                hrd.X(textView2, i, bqdVar);
                textView2.setGravity(17);
                addView(textView2, hyg.t(-2, -2, 1, 0, 9, 0, 18));
                break;
            default:
                setOrientation(1);
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.setClipChildren(false);
                frameLayout2.setClipToPadding(false);
                frameLayout2.addView(new dhb(context, 70, 0), hyg.c(-1.0f, -1));
                vg0 vg0Var = new vg0(context);
                this.b = vg0Var;
                vg0Var.setRoundRadius(an.M(50.0f));
                frameLayout2.addView(vg0Var, hyg.d(100, 100.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
                addView(frameLayout2, hyg.c(150.0f, -1));
                TextView textView3 = new TextView(context);
                this.c = textView3;
                rw2.t(textView3, 1, 20.0f);
                int i2 = fqd.d5;
                hrd.X(textView3, i2, bqdVar);
                textView3.setGravity(17);
                addView(textView3, hyg.t(-2, -2, 1, 0, 2, 0, 0));
                nj6 nj6Var = new nj6(context, bqdVar);
                this.d = nj6Var;
                hrd.G(nj6Var, fqd.Rc, bqdVar);
                nj6Var.setTextSize(1, 14.0f);
                hrd.X(nj6Var, i2, bqdVar);
                nj6Var.setGravity(17);
                addView(nj6Var, hyg.t(-2, -2, 1, 0, 9, 0, 18));
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        switch (this.a) {
            case 1:
                RectF rectF = (RectF) this.b;
                Paint paint = (Paint) this.c;
                q qVar = (q) this.d;
                paint.setColor(fqd.u0(fqd.c5, qVar.h0));
                int left = qVar.I[0].getLeft() - an.M(13.0f);
                float M = an.M(91.0f);
                e7 e7Var = qVar.J;
                if (e7Var.getVisibility() == 0) {
                    f = e7Var.getAlpha() * an.M(25.0f);
                } else {
                    f = 0.0f;
                }
                rectF.set(left, an.M(5.0f), left + ((int) (M + f)), an.M(37.0f));
                canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), paint);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
                break;
            case 4:
                TextView textView = (TextView) this.c;
                TextView textView2 = (TextView) this.b;
                ti9 ti9Var = (ti9) this.d;
                int size = View.MeasureSpec.getSize(i2);
                if (View.MeasureSpec.getMode(i2) != 0) {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), TLObject.FLAG_31);
                    textView2.measure(makeMeasureSpec, 0);
                    textView.measure(makeMeasureSpec, 0);
                    int z = w50.z(24.0f, (((size - getPaddingTop()) - getPaddingBottom()) - textView2.getMeasuredHeight()) - textView.getMeasuredHeight(), an.M(130.0f));
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ti9Var.getLayoutParams();
                    int i3 = z < an.M(56.0f) ? 8 : 0;
                    if (ti9Var.getVisibility() != i3) {
                        ti9Var.setVisibility(i3);
                    }
                    int max = Math.max(0, z);
                    layoutParams.height = max;
                    layoutParams.width = max;
                }
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        switch (this.a) {
            case 5:
                ((ImageView) this.b).setOnClickListener(onClickListener);
                break;
            default:
                super.setOnClickListener(onClickListener);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(q qVar, Context context) {
        super(context);
        this.a = (byte) 1;
        this.d = qVar;
        this.b = new RectF();
        this.c = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(zk2 zk2Var, Context context, int i) {
        super(context);
        this.a = (byte) 0;
        int i2 = fqd.A6;
        bqd bqdVar = zk2Var.b;
        fqd.u0(i2, bqdVar);
        if (i != 0) {
            ImageView imageView = new ImageView(context);
            this.b = imageView;
            hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
            imageView.setImageResource(i);
        }
        ip ipVar = new ip(context, false, true, false);
        this.c = ipVar;
        ipVar.setTextSize(an.M(13.0f));
        hrd.U(ipVar, i2, bqdVar);
        ipVar.setIncludeFontPadding(false);
        ipVar.setTypeface(an.o());
        View view = new View(context);
        this.d = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        hrd.x(this, mutate, i2, bqdVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        if (oo6.a0) {
            addView(view, hyg.t(16, 16, 16, 11, 0, 3, 0));
            addView(ipVar, hyg.t(-2, 16, 16, 0, 0, ((ImageView) this.b) != null ? 3 : 11, 0));
            View view2 = (ImageView) this.b;
            if (view2 != null) {
                addView(view2, hyg.t(16, 16, 16, 0, 0, 11, 0));
            }
        } else {
            View view3 = (ImageView) this.b;
            if (view3 != null) {
                addView(view3, hyg.t(16, 16, 16, 11, 0, 3, 0));
            }
            addView(ipVar, hyg.t(-2, 16, 16, ((ImageView) this.b) == null ? 11 : 0, 0, 3, 0));
            addView(view, hyg.t(16, 16, 16, 0, 0, 11, 0));
        }
        int i3 = fqd.c6;
        Drawable W = fqd.W(fqd.u0(i3, bqdVar), 16, 16);
        drd M = hrd.M(i3);
        setBackground(W);
        hrd.j(this, W, null, M, bqdVar);
        setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(Context context, TextView textView, TextView textView2, ti9 ti9Var) {
        super(context);
        this.a = (byte) 4;
        this.b = textView;
        this.c = textView2;
        this.d = ti9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(LaunchActivity launchActivity, int i, r7a r7aVar, jo0 jo0Var, String str) {
        super(launchActivity);
        this.a = (byte) 5;
        setOrientation(1);
        setGravity(1);
        ImageView imageView = new ImageView(launchActivity);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setPadding(an.M(17.0f), an.M(17.0f), an.M(17.0f), an.M(17.0f));
        eo0 c = r7aVar.c(imageView, jo0Var, false);
        g09.s(c, an.M(26.0f), 3.0f);
        this.c = c;
        imageView.setBackground(c);
        imageView.setForeground(new InsetDrawable((Drawable) fqd.g0(an.M(52.0f), 0, fr2.p(-1, 51)), an.M(3.0f)));
        imageView.setColorFilter(-1);
        addView(imageView, hyg.t(58, 58, 1, 0, 3, 0, 0));
        TextView textView = new TextView(launchActivity);
        this.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine(true);
        textView.setGravity(1);
        addView(textView, hyg.t(-2, -2, 1, 0, 6, 0, 0));
        imageView.setImageResource(i);
        textView.setText(str);
        setContentDescription(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk2(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                super(context);
                setOrientation(1);
                vg0 vg0Var = new vg0(context);
                this.b = vg0Var;
                vg0Var.setRoundRadius(an.M(35.0f));
                addView(vg0Var, hyg.r(70, 70, 1));
                TextView textView = new TextView(context);
                this.c = textView;
                textView.setTypeface(an.o());
                textView.setTextSize(1, 20.0f);
                textView.setGravity(17);
                addView(textView, hyg.s(-1, -2, 0, 0.0f, 11.33f, 0.0f, 7.0f));
                TextView textView2 = new TextView(context);
                this.d = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setGravity(17);
                addView(textView2, hyg.o(-1, -2));
                break;
            default:
                break;
        }
    }
}
