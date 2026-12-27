// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class y25 extends FrameLayout {
    public static int h0;
    public float H;
    public float I;
    public StaticLayout J;
    public float K;
    public float L;
    public final FrameLayout M;
    public final cb N;
    public final float O;
    public final boolean P;
    public v25 Q;
    public v25 R;
    public String S;
    public final bp4 T;
    public kv3 U;
    public String V;
    public Object W;
    public Bitmap a;
    public jn4 a0;
    public final Paint b;
    public boolean b0;
    public final Paint c;
    public boolean c0;
    public final Paint d;
    private final Path d0;
    public LinearGradient e;
    public final float[] e0;
    public final Matrix f;
    public final Paint f0;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList g0 = new ArrayList();
    public static final HashMap i0 = new HashMap();
    public static final x25 j0 = new x25(45, (byte) 0);

    public y25(Context context, ua3 ua3Var, float f, boolean z) {
        super(context);
        this.b = new Paint(3);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.f = new Matrix();
        this.h = new Matrix();
        Paint paint2 = new Paint(1);
        this.n = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.s = textPaint2;
        this.T = new bp4(this, (byte) 16);
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = new Paint(1);
        this.O = f;
        this.P = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(an.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(R.drawable.play_mini_video).mutate();
        cb cbVar = new cb(this, context, ua3Var);
        this.N = cbVar;
        if (z) {
            cbVar.setDrawBackgroundAsArc(7);
        } else {
            cbVar.setDrawBackgroundAsArc(6);
        }
        cbVar.b(ord.Q9, ord.R9, ord.P9);
        CheckBoxBase checkBoxBase = cbVar.getCheckBoxBase();
        int i = ord.A6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        frameLayout.addView(cbVar, tzg.e(26, 26, 17));
        addView(frameLayout, tzg.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        cbVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = i0;
            Integer num = (Integer) hashMap.get(str);
            if (num != null) {
                int intValue = num.intValue() - 1;
                Integer valueOf = Integer.valueOf(intValue);
                if (intValue <= 0) {
                    hashMap.remove(str);
                } else {
                    hashMap.put(str, valueOf);
                }
            }
        }
    }

    public final kv3 a() {
        kv3 kv3Var = this.U;
        if (kv3Var != null) {
            return kv3Var;
        }
        ArrayList arrayList = g0;
        if (arrayList.size() < 4) {
            kv3 kv3Var2 = new kv3("gallery_load_" + arrayList.size(), true);
            this.U = kv3Var2;
            arrayList.add(kv3Var2);
        } else {
            int i = h0 + 1;
            h0 = i;
            if (i >= arrayList.size()) {
                h0 = 0;
            }
            this.U = (kv3) arrayList.get(h0);
        }
        return this.U;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.V);
            this.V = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof t17;
        if (z) {
            t17 t17Var = (t17) obj;
            str = t17Var.c;
            if (str == null) {
                str = (!t17Var.b || t17Var.d()) ? t17Var.I : String.valueOf(t17Var.C);
            }
        } else if (obj instanceof urb) {
            str = "d" + ((urb) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.V)) {
            return;
        }
        String str2 = this.V;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.V = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            t17 t17Var2 = (t17) obj;
            if (t17Var2.T != 0 && t17Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{t17Var2.T, t17Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) j0.get(str);
            if (bitmap != null) {
                HashMap hashMap = i0;
                Integer num = (Integer) hashMap.get(str);
                hashMap.put(str, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        this.a = bitmap;
        if (bitmap != null) {
            invalidate();
            return;
        }
        if (this.a0 != null) {
            a().cancelRunnable(this.a0);
            this.a0 = null;
        }
        kv3 a = a();
        jn4 jn4Var = new jn4((Object) this, obj, (Object) str, (byte) 6);
        this.a0 = jn4Var;
        a.postRunnable(jn4Var);
    }

    public final Bitmap c(t17 t17Var, BitmapFactory.Options options) {
        if (t17Var == null) {
            return null;
        }
        int i = t17Var.C;
        String str = t17Var.c;
        return str != null ? BitmapFactory.decodeFile(str, options) : (!t17Var.b || t17Var.d()) ? MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options) : MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        boolean z2 = true;
        if (this.b0 || this.c0) {
            canvas.save();
            this.d0.rewind();
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float M = this.b0 ? an.M(6.0f) : 0.0f;
            float[] fArr = this.e0;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = this.c0 ? an.M(6.0f) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            this.d0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.d0);
            z = true;
        } else {
            z = false;
        }
        float progress = this.N.getProgress() * an.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.f0;
            paint.setColor(218103807);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            canvas.scale(width, width, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas.clipRect(0, 0, getWidth(), getHeight());
        } else {
            z2 = z;
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.c);
        if (this.e != null) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        } else {
            canvas2 = canvas;
        }
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas2.drawBitmap(this.a, this.f, this.b);
        }
        StaticLayout staticLayout = this.J;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = an.P;
            rectF2.set(an.M(4.0f), an.M(4.0f), an.M(10.0f) + this.K + an.M(6.0f), an.M(2.0f) + this.J.getHeight() + an.M(5.0f));
            canvas2.drawRoundRect(rectF2, an.M(10.0f), an.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + an.M(6.0f)) - this.L, rectF2.top + an.M(1.33f));
            this.J.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = an.P;
            rectF3.set(an.M(4.0f), ((getHeight() - an.M(4.0f)) - this.y.getHeight()) - an.M(2.0f), an.M(4.0f) + (this.x ? an.M(16.0f) : an.M(4.0f)) + this.H + an.M(5.0f), getHeight() - an.M(4.0f));
            canvas2.drawRoundRect(rectF3, an.M(10.0f), an.M(10.0f), paint2);
            if (this.x) {
                int M3 = (int) (rectF3.left + an.M(6.0f));
                int centerY = (int) (rectF3.centerY() - (an.M(8.0f) / 2));
                int M4 = (int) (rectF3.left + an.M(13.0f));
                int centerY2 = (int) (rectF3.centerY() + (an.M(8.0f) / 2));
                Drawable drawable = this.w;
                drawable.setBounds(M3, centerY, M4, centerY2);
                drawable.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate((rectF3.left + (this.x ? an.M(16.0f) : an.M(5.0f))) - this.I, rectF3.top + an.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, urb urbVar) {
        this.W = urbVar;
        if (i > 0) {
            this.J = null;
            g(qo6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.S = qo6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (urbVar != null && urbVar.c) {
                StaticLayout staticLayout = new StaticLayout(qo6.N0("StoryDraft"), this.s, getMeasuredWidth() > 0 ? getMeasuredWidth() : an.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.J = staticLayout;
                this.K = staticLayout.getLineCount() > 0 ? this.J.getLineWidth(0) : 0.0f;
                this.L = this.J.getLineCount() > 0 ? this.J.getLineLeft(0) : 0.0f;
            } else {
                this.J = null;
            }
            g((urbVar == null || !urbVar.K) ? null : an.h0((int) Math.max(0.0f, ((urbVar.a0 - urbVar.Z) * urbVar.h0) / 1000.0f), false, false));
            if (urbVar == null || !urbVar.K) {
                this.S = qo6.M0(2131744132, null);
            } else {
                this.S = qo6.M0(2131744132, null) + ", " + qo6.z((int) Math.max(0.0f, ((urbVar.a0 - urbVar.Z) * urbVar.h0) / 1000.0f));
            }
        }
        b(urbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        if (this.P) {
            z = true;
        }
        cb cbVar = this.N;
        FrameLayout frameLayout = this.M;
        if (z2) {
            frameLayout.setVisibility(0);
            g19.u(cbVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).withEndAction(new lfe((byte) 21, this, z)), d93.h, 320L);
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
        }
        if (i < 0) {
            cbVar.a(false, z2);
        } else {
            cbVar.a(true, z2);
            cbVar.setNum(i);
        }
    }

    public final void g(String str) {
        if (TextUtils.isEmpty(str)) {
            this.y = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(str, this.r, getMeasuredWidth() > 0 ? getMeasuredWidth() : an.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            this.H = staticLayout.getLineCount() > 0 ? this.y.getLineWidth(0) : 0.0f;
            this.I = this.y.getLineCount() > 0 ? this.y.getLineLeft(0) : 0.0f;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            float max = ((float) bitmap.getHeight()) / ((float) this.a.getWidth()) > this.O - 0.1f ? Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight()) : getMeasuredWidth() / this.a.getWidth();
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(max, max);
            matrix.postTranslate(w50.c(max, this.a.getWidth(), getMeasuredWidth(), 2.0f), w50.c(max, this.a.getHeight(), getMeasuredHeight(), 2.0f));
        }
        if (getMeasuredHeight() > 0) {
            Matrix matrix2 = this.h;
            matrix2.reset();
            matrix2.postScale(1.0f, getMeasuredHeight());
            LinearGradient linearGradient = this.e;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(matrix2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an.r(this.T);
        Object obj = this.W;
        if (obj != null) {
            b(obj);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        an.i3(this.T, 250L);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.M;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        } else {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            cb cbVar = this.N;
            accessibilityNodeInfo.setChecked(cbVar != null && cbVar.a.q);
        }
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(16);
        if (this.R != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.S;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * this.O), TLObject.FLAG_30));
        h();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        v25 v25Var;
        v25 v25Var2;
        if (i == 16 && (v25Var2 = this.Q) != null) {
            v25Var2.run();
            return true;
        }
        if (i != 32 || (v25Var = this.R) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        v25Var.run();
        return true;
    }
}
