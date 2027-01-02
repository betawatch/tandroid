// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xb8 extends FrameLayout {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb8(zb8 zb8Var, Context context) {
        super(context);
        this.f = zb8Var;
        View vf0Var = new vf0(context);
        this.b = vf0Var;
        addView(vf0Var, f2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(R.drawable.album_shadow);
        addView(linearLayout, f2i.e(-1, 60, 83));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        textView.setTextColor(-1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setGravity(80);
        TextView i = dja.i(linearLayout, textView, f2i.m(1.0f, 0, -1, 8, 0, 5), context);
        this.d = i;
        i.setTextSize(1, 13.0f);
        i.setTextColor(-1);
        i.setSingleLine(true);
        i.setEllipsize(truncateAt);
        i.setMaxLines(1);
        i.setGravity(80);
        linearLayout.addView(i, f2i.k(4.0f, 0.0f, 7.0f, 5.0f, -2, -1));
        View view = new View(context);
        this.e = view;
        view.setBackgroundDrawable(eve.L0(false));
        addView(view, f2i.c(-1.0f, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                Paint paint = (Paint) this.e;
                Paint paint2 = (Paint) this.d;
                RectF rectF = pm.P;
                rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
                float M = pm.M(8.0f);
                Paint paint3 = (Paint) this.c;
                paint3.setColor(0);
                float O = pm.O(1.0f);
                float O2 = pm.O(0.33f);
                oxe oxeVar = (oxe) this.f;
                paint3.setShadowLayer(O, 0.0f, O2, im2.p(-16777216, (int) (oxeVar.W1.getAlpha() * 27.0f)));
                canvas.drawRoundRect(rectF, M, M, paint3);
                ixe ixeVar = oxeVar.C0;
                d8a d8aVar = (d8a) this.b;
                eve.H1(this, ixeVar, d8aVar);
                canvas.drawRoundRect(rectF, M, M, d8aVar.b(oxeVar.W1.getAlpha(), 1));
                if (oxeVar.R1) {
                    float f = oxeVar.s1;
                    if (f > 0.0f) {
                        paint.setColor(im2.p(-16777216, (int) (f * 255.0f * oxeVar.t1)));
                        canvas.drawRoundRect(rectF, M, M, paint);
                    }
                }
                paint2.setColor(520093695);
                paint2.setAlpha((int) (oxeVar.W1.getAlpha() * 30.0f));
                canvas.drawRoundRect(rectF, M, M, paint2);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                Paint paint = ((zb8) this.f).e;
                vf0 vf0Var = (vf0) this.b;
                if (!vf0Var.getImageReceiver().D() || vf0Var.getImageReceiver().l1 != 1.0f) {
                    paint.setColor(eve.v0(null, eve.R9, false));
                    canvas.drawRect(0.0f, 0.0f, vf0Var.getMeasuredWidth(), vf0Var.getMeasuredHeight(), paint);
                    break;
                }
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                ((View) this.e).drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
                return super.onTouchEvent(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb8(oxe oxeVar, Activity activity) {
        super(activity);
        this.f = oxeVar;
        this.b = new d8a(oxeVar.a);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
    }
}
