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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zz3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final ArrayList c;
    public float[] d;
    public xy3 e;
    public final /* synthetic */ b04 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(b04 b04Var, Context context) {
        super(context);
        this.f = b04Var;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        paint.setColor(436207615);
        textPaint.setTypeface(bm.q1("fonts/rcondensedbold.ttf"));
        textPaint.setTextSize(bm.O(21.3f));
        textPaint.setColor(-1);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        boolean z = false;
        setPadding(0, 0, 0, 0);
        if (b04Var.z0(4)) {
            wz3 wz3Var = new wz3(this, 4, R.drawable.msg_limit_links, ki6.M0(2131743999, null));
            int i = b04.y1;
            if (!ilc.h(b04Var.a).p()) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock3).mutate();
                wz3Var.j = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(gyb.p1(0.6f, -1), PorterDuff.Mode.SRC_IN));
                Paint paint2 = new Paint(1);
                wz3Var.n = paint2;
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            arrayList.add(wz3Var);
        }
        if (b04Var.z0(0)) {
            arrayList.add(new wz3(this, 0, R.drawable.map_pin3, ki6.M0(2131743998, null)));
        }
        if (b04Var.z0(5)) {
            y7d y7dVar = z7d.b;
            wz3[] wz3VarArr = {null};
            StringBuilder sb = new StringBuilder();
            sb.append(y7dVar == null ? "🌤" : y7dVar.c);
            sb.append(" ");
            sb.append(y7dVar == null ? z7d.a() ? "24°C" : "72°F" : y7dVar.a());
            CharSequence m = ry3.m(sb.toString(), textPaint.getFontMetricsInt(), false, null, 0);
            CharSequence charSequence = m;
            if (oj7.s1(b04Var.a).n4.E2.f) {
                charSequence = m;
                charSequence = m;
                if (b7f.d("android.permission.ACCESS_COARSE_LOCATION") && y7dVar == null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("___");
                    spannableStringBuilder.setSpan(new th6(bm.M(68.0f), this), 0, spannableStringBuilder.length(), 33);
                    wz3VarArr[0] = new wz3(this, spannableStringBuilder);
                    b7f.c(R.raw.permission_request_location, 2131746944, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new ux1((Object) this, (Object) wz3VarArr, (byte) 16), z), z));
                    charSequence = spannableStringBuilder;
                }
            }
            wz3 wz3Var2 = wz3VarArr[0];
            arrayList.add(wz3Var2 == null ? new wz3(this, charSequence) : wz3Var2);
        }
        if (b04Var.z0(6)) {
            arrayList.add(new wz3(this, 6, R.drawable.filled_widget_captions, ki6.M0(2131744000, null)));
        }
        if (b04Var.z0(1)) {
            arrayList.add(new wz3(this, 1, R.drawable.filled_widget_music, ki6.M0(2131744001, null)));
        }
        if (b04Var.z0(2)) {
            arrayList.add(new wz3(this, 2, R.drawable.filled_premium_camera, ki6.M0(2131743997, null)));
        }
        if (b04Var.z0(3)) {
            arrayList.add(new yz3(this));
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
                cg4.g(e, true);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vz3 vz3Var = (vz3) obj;
            int i4 = vz3Var.e - 1;
            float[] fArr2 = this.d;
            float f = fArr2[i4];
            if (f > 0.0f) {
                fArr2[i4] = f + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i4] = fArr3[i4] + vz3Var.h.e(false, vz3Var.b);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            vz3 vz3Var2 = (vz3) obj2;
            vz3Var2.a(canvas, ds1.y((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), this.d[vz3Var2.e - 1], 2.0f, getPaddingLeft()) + vz3Var2.d, ss9.x(48.0f, vz3Var2.e - 1, bm.M(12.0f)));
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
            ((vz3) obj).b(true);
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
            ((vz3) obj).b(false);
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
            vz3 vz3Var = (vz3) obj;
            vz3Var.d = f;
            float M = vz3Var.b + bm.M(10.0f) + f;
            if (M > paddingLeft) {
                i4++;
                vz3Var.d = 0.0f;
                f = vz3Var.b + bm.M(10.0f) + 0.0f;
            } else {
                f = M;
            }
            vz3Var.e = i4;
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
            vz3 vz3Var2 = (vz3) obj2;
            int i6 = vz3Var2.e - 1;
            float[] fArr2 = this.d;
            float f2 = fArr2[i6];
            if (f2 > 0.0f) {
                fArr2[i6] = f2 + bm.M(10.0f);
            }
            float[] fArr3 = this.d;
            fArr3[i6] = fArr3[i6] + vz3Var2.b;
        }
        setMeasuredDimension(size, ss9.x(12.0f, i4 - 1, ss9.x(36.0f, i4, bm.M(24.0f))));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vz3 vz3Var;
        xy3 xy3Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                vz3Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            vz3Var = (vz3) obj;
            if (vz3Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            vz3 vz3Var2 = (vz3) obj2;
            if (vz3Var2 != vz3Var) {
                vz3Var2.g.c(false);
            }
        }
        if (vz3Var != null) {
            vz3Var.g.c((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) ? false : true);
        }
        if (motionEvent.getAction() == 1 && vz3Var != null && (xy3Var = this.e) != null) {
            byte b = vz3Var.a;
            b04 b04Var = xy3Var.b;
            int i3 = b04.y1;
            b04Var.C0(b);
        }
        return vz3Var != null;
    }
}
