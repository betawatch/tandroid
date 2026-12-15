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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wx4 extends FrameLayout {
    public static int e0;
    public float E;
    public float F;
    public StaticLayout G;
    public float H;
    public float I;
    public final FrameLayout J;
    public final cb K;
    public final float L;
    public final boolean M;
    public sx4 N;
    public sx4 O;
    public String P;
    public final kl4 Q;
    public tr3 R;
    public String S;
    public Object T;
    public oj4 U;
    public boolean V;
    public boolean W;
    public Bitmap a;
    private final Path a0;
    public final Paint b;
    public final float[] b0;
    public final Paint c;
    public final Paint c0;
    public final Paint d;
    public LinearGradient e;
    public final Matrix f;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList d0 = new ArrayList();
    public static final HashMap f0 = new HashMap();
    public static final vx4 g0 = new vx4(45, (byte) 0);

    public wx4(Context context, s83 s83Var, float f, boolean z) {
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
        this.Q = new kl4(this, (byte) 11);
        this.a0 = new Path();
        this.b0 = new float[8];
        this.c0 = new Paint(1);
        this.L = f;
        this.M = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(bm.o());
        textPaint.setTextSize(bm.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(bm.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(R.drawable.play_mini_video).mutate();
        cb cbVar = new cb(this, context, s83Var);
        this.K = cbVar;
        if (z) {
            cbVar.setDrawBackgroundAsArc(7);
        } else {
            cbVar.setDrawBackgroundAsArc(6);
        }
        cbVar.b(cyb.Q9, cyb.R9, cyb.P9);
        CheckBoxBase checkBoxBase = cbVar.getCheckBoxBase();
        int i = cyb.A6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        frameLayout.addView(cbVar, h3f.e(26, 26, 17));
        addView(frameLayout, h3f.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        cbVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = f0;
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

    public final tr3 a() {
        tr3 tr3Var = this.R;
        if (tr3Var != null) {
            return tr3Var;
        }
        ArrayList arrayList = d0;
        if (arrayList.size() < 4) {
            tr3 tr3Var2 = new tr3("gallery_load_" + arrayList.size(), true);
            this.R = tr3Var2;
            arrayList.add(tr3Var2);
        } else {
            int i = e0 + 1;
            e0 = i;
            if (i >= arrayList.size()) {
                e0 = 0;
            }
            this.R = (tr3) arrayList.get(e0);
        }
        return this.R;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.S);
            this.S = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof tu6;
        if (z) {
            tu6 tu6Var = (tu6) obj;
            str = tu6Var.c;
            if (str == null) {
                str = (!tu6Var.b || tu6Var.d()) ? tu6Var.I : String.valueOf(tu6Var.C);
            }
        } else if (obj instanceof dib) {
            str = "d" + ((dib) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.S)) {
            return;
        }
        String str2 = this.S;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.S = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            tu6 tu6Var2 = (tu6) obj;
            if (tu6Var2.T != 0 && tu6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{tu6Var2.T, tu6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) g0.get(str);
            if (bitmap != null) {
                HashMap hashMap = f0;
                Integer num = (Integer) hashMap.get(str);
                hashMap.put(str, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        this.a = bitmap;
        if (bitmap != null) {
            invalidate();
            return;
        }
        if (this.U != null) {
            a().cancelRunnable(this.U);
            this.U = null;
        }
        tr3 a = a();
        oj4 oj4Var = new oj4((Object) this, obj, (Object) str, (byte) 4);
        this.U = oj4Var;
        a.postRunnable(oj4Var);
    }

    public final Bitmap c(tu6 tu6Var, BitmapFactory.Options options) {
        if (tu6Var == null) {
            return null;
        }
        int i = tu6Var.C;
        String str = tu6Var.c;
        return str != null ? BitmapFactory.decodeFile(str, options) : (!tu6Var.b || tu6Var.d()) ? MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options) : MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        boolean z2 = true;
        if (this.V || this.W) {
            canvas.save();
            this.a0.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float M = this.V ? bm.M(6.0f) : 0.0f;
            float[] fArr = this.b0;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = this.W ? bm.M(6.0f) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            this.a0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.a0);
            z = true;
        } else {
            z = false;
        }
        float progress = this.K.getProgress() * bm.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.c0;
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
        StaticLayout staticLayout = this.G;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = bm.P;
            rectF2.set(bm.M(4.0f), bm.M(4.0f), bm.M(10.0f) + this.H + bm.M(6.0f), bm.M(2.0f) + this.G.getHeight() + bm.M(5.0f));
            canvas2.drawRoundRect(rectF2, bm.M(10.0f), bm.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + bm.M(6.0f)) - this.I, rectF2.top + bm.M(1.33f));
            this.G.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = bm.P;
            rectF3.set(bm.M(4.0f), ((getHeight() - bm.M(4.0f)) - this.y.getHeight()) - bm.M(2.0f), bm.M(4.0f) + (this.x ? bm.M(16.0f) : bm.M(4.0f)) + this.E + bm.M(5.0f), getHeight() - bm.M(4.0f));
            canvas2.drawRoundRect(rectF3, bm.M(10.0f), bm.M(10.0f), paint2);
            if (this.x) {
                int M3 = (int) (rectF3.left + bm.M(6.0f));
                int centerY = (int) (rectF3.centerY() - (bm.M(8.0f) / 2));
                int M4 = (int) (rectF3.left + bm.M(13.0f));
                int centerY2 = (int) (rectF3.centerY() + (bm.M(8.0f) / 2));
                Drawable drawable = this.w;
                drawable.setBounds(M3, centerY, M4, centerY2);
                drawable.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate((rectF3.left + (this.x ? bm.M(16.0f) : bm.M(5.0f))) - this.F, rectF3.top + bm.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, dib dibVar) {
        this.T = dibVar;
        if (i > 0) {
            this.G = null;
            g(hi6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.P = hi6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (dibVar != null && dibVar.c) {
                StaticLayout staticLayout = new StaticLayout(hi6.N0("StoryDraft"), this.s, getMeasuredWidth() > 0 ? getMeasuredWidth() : bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.G = staticLayout;
                this.H = staticLayout.getLineCount() > 0 ? this.G.getLineWidth(0) : 0.0f;
                this.I = this.G.getLineCount() > 0 ? this.G.getLineLeft(0) : 0.0f;
            } else {
                this.G = null;
            }
            g((dibVar == null || !dibVar.K) ? null : bm.h0((int) Math.max(0.0f, ((dibVar.a0 - dibVar.Z) * dibVar.h0) / 1000.0f), false, false));
            if (dibVar == null || !dibVar.K) {
                this.P = hi6.M0(2131744239, null);
            } else {
                this.P = hi6.M0(2131744239, null) + ", " + hi6.z((int) Math.max(0.0f, ((dibVar.a0 - dibVar.Z) * dibVar.h0) / 1000.0f));
            }
        }
        b(dibVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        if (this.M) {
            z = true;
        }
        cb cbVar = this.K;
        FrameLayout frameLayout = this.J;
        if (z2) {
            frameLayout.setVisibility(0);
            ct8.u(cbVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).withEndAction(new clc((byte) 21, this, z)), f73.h, 320L);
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
            StaticLayout staticLayout = new StaticLayout(str, this.r, getMeasuredWidth() > 0 ? getMeasuredWidth() : bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            this.E = staticLayout.getLineCount() > 0 ? this.y.getLineWidth(0) : 0.0f;
            this.F = this.y.getLineCount() > 0 ? this.y.getLineLeft(0) : 0.0f;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            float max = ((float) bitmap.getHeight()) / ((float) this.a.getWidth()) > this.L - 0.1f ? Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight()) : getMeasuredWidth() / this.a.getWidth();
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(max, max);
            matrix.postTranslate(o40.c(max, this.a.getWidth(), getMeasuredWidth(), 2.0f), o40.c(max, this.a.getHeight(), getMeasuredHeight(), 2.0f));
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
        bm.r(this.Q);
        Object obj = this.T;
        if (obj != null) {
            b(obj);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.g3(this.Q, 250L);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.J;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        } else {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            cb cbVar = this.K;
            accessibilityNodeInfo.setChecked(cbVar != null && cbVar.a.q);
        }
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(16);
        if (this.O != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.P;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * this.L), TLObject.FLAG_30));
        h();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        sx4 sx4Var;
        sx4 sx4Var2;
        if (i == 16 && (sx4Var2 = this.N) != null) {
            sx4Var2.run();
            return true;
        }
        if (i != 32 || (sx4Var = this.O) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        sx4Var.run();
        return true;
    }
}
