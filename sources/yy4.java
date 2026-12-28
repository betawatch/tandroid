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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yy4 extends FrameLayout {
    public static int h0;
    public float H;
    public float I;
    public StaticLayout J;
    public float K;
    public float L;
    public final FrameLayout M;
    public final ab N;
    public final float O;
    public final boolean P;
    public vy4 Q;
    public vy4 R;
    public String S;
    public final zk4 T;
    public js3 U;
    public String V;
    public Object W;
    public Bitmap a;
    public rj4 a0;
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
    public static final xy4 j0 = new xy4(45, (byte) 0);

    public yy4(Context context, x73 x73Var, float f, boolean z) {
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
        this.T = new zk4(this, (byte) 18);
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = new Paint(1);
        this.O = f;
        this.P = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(nm.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(R.drawable.play_mini_video).mutate();
        ab abVar = new ab(this, context, x73Var);
        this.N = abVar;
        if (z) {
            abVar.setDrawBackgroundAsArc(7);
        } else {
            abVar.setDrawBackgroundAsArc(6);
        }
        abVar.b(aje.Q9, aje.R9, aje.P9);
        CheckBoxBase checkBoxBase = abVar.getCheckBoxBase();
        int i = aje.A6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        frameLayout.addView(abVar, nqh.e(26, 26, 17));
        addView(frameLayout, nqh.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        abVar.setImportantForAccessibility(2);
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

    public final js3 a() {
        js3 js3Var = this.U;
        if (js3Var != null) {
            return js3Var;
        }
        ArrayList arrayList = g0;
        if (arrayList.size() < 4) {
            js3 js3Var2 = new js3("gallery_load_" + arrayList.size(), true);
            this.U = js3Var2;
            arrayList.add(js3Var2);
        } else {
            int i = h0 + 1;
            h0 = i;
            if (i >= arrayList.size()) {
                h0 = 0;
            }
            this.U = (js3) arrayList.get(h0);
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
        boolean z = obj instanceof uu6;
        if (z) {
            uu6 uu6Var = (uu6) obj;
            str = uu6Var.c;
            if (str == null) {
                str = (!uu6Var.b || uu6Var.d()) ? uu6Var.I : String.valueOf(uu6Var.C);
            }
        } else if (obj instanceof kgb) {
            str = "d" + ((kgb) obj).b;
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
            uu6 uu6Var2 = (uu6) obj;
            if (uu6Var2.T != 0 && uu6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{uu6Var2.T, uu6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
        js3 a = a();
        rj4 rj4Var = new rj4((Object) this, obj, (Object) str, (byte) 6);
        this.a0 = rj4Var;
        a.postRunnable(rj4Var);
    }

    public final Bitmap c(uu6 uu6Var, BitmapFactory.Options options) {
        if (uu6Var == null) {
            return null;
        }
        int i = uu6Var.C;
        String str = uu6Var.c;
        return str != null ? BitmapFactory.decodeFile(str, options) : (!uu6Var.b || uu6Var.d()) ? MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options) : MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        boolean z2 = true;
        if (this.b0 || this.c0) {
            canvas.save();
            this.d0.rewind();
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float M = this.b0 ? nm.M(6.0f) : 0.0f;
            float[] fArr = this.e0;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = this.c0 ? nm.M(6.0f) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            this.d0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.d0);
            z = true;
        } else {
            z = false;
        }
        float progress = this.N.getProgress() * nm.M(12.66f);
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
            RectF rectF2 = nm.P;
            rectF2.set(nm.M(4.0f), nm.M(4.0f), nm.M(10.0f) + this.K + nm.M(6.0f), nm.M(2.0f) + this.J.getHeight() + nm.M(5.0f));
            canvas2.drawRoundRect(rectF2, nm.M(10.0f), nm.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + nm.M(6.0f)) - this.L, rectF2.top + nm.M(1.33f));
            this.J.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = nm.P;
            rectF3.set(nm.M(4.0f), ((getHeight() - nm.M(4.0f)) - this.y.getHeight()) - nm.M(2.0f), nm.M(4.0f) + (this.x ? nm.M(16.0f) : nm.M(4.0f)) + this.H + nm.M(5.0f), getHeight() - nm.M(4.0f));
            canvas2.drawRoundRect(rectF3, nm.M(10.0f), nm.M(10.0f), paint2);
            if (this.x) {
                int M3 = (int) (rectF3.left + nm.M(6.0f));
                int centerY = (int) (rectF3.centerY() - (nm.M(8.0f) / 2));
                int M4 = (int) (rectF3.left + nm.M(13.0f));
                int centerY2 = (int) (rectF3.centerY() + (nm.M(8.0f) / 2));
                Drawable drawable = this.w;
                drawable.setBounds(M3, centerY, M4, centerY2);
                drawable.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate((rectF3.left + (this.x ? nm.M(16.0f) : nm.M(5.0f))) - this.I, rectF3.top + nm.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, kgb kgbVar) {
        this.W = kgbVar;
        if (i > 0) {
            this.J = null;
            g(ki6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.S = ki6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (kgbVar != null && kgbVar.c) {
                StaticLayout staticLayout = new StaticLayout(ki6.N0("StoryDraft"), this.s, getMeasuredWidth() > 0 ? getMeasuredWidth() : nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.J = staticLayout;
                this.K = staticLayout.getLineCount() > 0 ? this.J.getLineWidth(0) : 0.0f;
                this.L = this.J.getLineCount() > 0 ? this.J.getLineLeft(0) : 0.0f;
            } else {
                this.J = null;
            }
            g((kgbVar == null || !kgbVar.K) ? null : nm.h0((int) Math.max(0.0f, ((kgbVar.a0 - kgbVar.Z) * kgbVar.h0) / 1000.0f), false, false));
            if (kgbVar == null || !kgbVar.K) {
                this.S = ki6.M0(2131744132, null);
            } else {
                this.S = ki6.M0(2131744132, null) + ", " + ki6.z((int) Math.max(0.0f, ((kgbVar.a0 - kgbVar.Z) * kgbVar.h0) / 1000.0f));
            }
        }
        b(kgbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        if (this.P) {
            z = true;
        }
        ab abVar = this.N;
        FrameLayout frameLayout = this.M;
        if (z2) {
            frameLayout.setVisibility(0);
            vs8.u(abVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).withEndAction(new a6f(this, z, (byte) 21)), h63.h, 320L);
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
        }
        if (i < 0) {
            abVar.a(false, z2);
        } else {
            abVar.a(true, z2);
            abVar.setNum(i);
        }
    }

    public final void g(String str) {
        if (TextUtils.isEmpty(str)) {
            this.y = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(str, this.r, getMeasuredWidth() > 0 ? getMeasuredWidth() : nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            matrix.postTranslate(h50.c(max, this.a.getWidth(), getMeasuredWidth(), 2.0f), h50.c(max, this.a.getHeight(), getMeasuredHeight(), 2.0f));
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
        nm.r(this.T);
        Object obj = this.W;
        if (obj != null) {
            b(obj);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nm.i3(this.T, 250L);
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
            ab abVar = this.N;
            accessibilityNodeInfo.setChecked(abVar != null && abVar.a.q);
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
        vy4 vy4Var;
        vy4 vy4Var2;
        if (i == 16 && (vy4Var2 = this.Q) != null) {
            vy4Var2.run();
            return true;
        }
        if (i != 32 || (vy4Var = this.R) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        vy4Var.run();
        return true;
    }
}
