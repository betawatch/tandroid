// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class w34 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public u24 e;
    public final /* synthetic */ y34 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w34(y34 y34Var, Context context) {
        super(context);
        this.f = y34Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(an.r1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(an.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (y34Var.A0(4)) {
            t34 t34Var = new t34(this, 4, R.drawable.msg_limit_links, qo6.M0(2131743892, null));
            int i = y34.B1;
            if (!mfe.h(y34Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                t34Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(ord.q1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                t34Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(t34Var);
        }
        if (y34Var.A0(0)) {
            arrayList.add(new t34(this, 0, R.drawable.map_pin3, qo6.M0(2131743891, null)));
        }
        if (y34Var.A0(5)) {
            a4f a4fVar = b4f.b;
            t34[] t34VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(a4fVar == null ? "🌤" : a4fVar.c);
            sb.append(" ");
            sb.append(a4fVar == null ? b4f.a() ? "24°C" : "72°F" : a4fVar.a());
            CharSequence m = p24.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (kq7.w1(y34Var.a).r4.M2.f) {
                charSequence = m;
                charSequence = m;
                if (o3h.d("android.permission.ACCESS_COARSE_LOCATION") && a4fVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new zn6(an.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    t34VarArr[0] = new t34(this, spannableStringBuilder);
                    o3h.c(R.raw.permission_request_location, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new pw1(this, t34VarArr, (byte) 18), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            t34 t34Var2 = t34VarArr[0];
            arrayList.add(t34Var2 == null ? new t34(this, charSequence) : t34Var2);
        }
        if (y34Var.A0(6)) {
            arrayList.add(new t34(this, 6, R.drawable.filled_widget_captions, qo6.M0(2131743893, null)));
        }
        if (y34Var.A0(1)) {
            arrayList.add(new t34(this, 1, R.drawable.filled_widget_music, qo6.M0(2131743894, null)));
        }
        if (y34Var.A0(2)) {
            arrayList.add(new t34(this, 2, R.drawable.filled_premium_camera, qo6.M0(2131743890, null)));
        }
        if (y34Var.A0(3)) {
            arrayList.add(new v34(this));
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                float[] fArr = this.d;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = 0.0f;
                i2++;
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            s34 s34Var = (s34) obj;
            int i4 = s34Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + an.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + s34Var.h.f(false, s34Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            s34 s34Var2 = (s34) obj2;
            s34Var2.a(canvas, xr1.x((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[s34Var2.e - 1], 2.0f, getPaddingLeft()) + s34Var2.d, de9.x(48.0f, s34Var2.e - 1, an.M(12.0f)));
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s34) obj).b(true);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s34) obj).b(false);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        ArrayList arrayList = this.c;
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 1;
        float f = 0.0f;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            s34 s34Var = (s34) obj;
            s34Var.d = f;
            float M = s34Var.b + an.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                s34Var.d = 0.0f;
                f = s34Var.b + an.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            s34Var.e = i4;
        }
        float[] fArr = this.d;
        if (fArr == null || fArr.length != i4) {
            this.d = new float[i4];
        } else {
            Arrays.fill(fArr, 0.0f);
        }
        int size3 = arrayList.size();
        while (i3 < size3) {
            Object obj2 = arrayList.get(i3);
            i3++;
            s34 s34Var2 = (s34) obj2;
            int i6 = s34Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + an.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + s34Var2.b;
        }
        setMeasuredDimension(size, de9.x(12.0f, i4 - 1, de9.x(36.0f, i4, an.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s34 s34Var;
        u24 u24Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                s34Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            s34Var = (s34) obj;
            if (s34Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            s34 s34Var2 = (s34) obj2;
            if (s34Var2 != s34Var) {
                s34Var2.g.c(false);
            }
        }
        if (s34Var != null) {
            s34Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && s34Var != null && (u24Var = this.e) != null) {
            byte b = s34Var.a;
            y34 y34Var = u24Var.b;
            int i3 = y34.B1;
            y34Var.D0(b);
        }
        return s34Var != null;
    }
}
