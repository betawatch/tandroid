// default package

import android.app.Activity;
import android.content.ContentUris;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class zp8 extends FrameLayout {
    public static final /* synthetic */ int C0 = 0;
    public final HashSet A0;
    public w33 B0;
    public jjc E;
    public ul2 F;
    public hwb G;
    public final tl0 H;
    public final n00 I;
    public long J;
    public long K;
    public final yp8 L;
    public final yp8 M;
    public final yp8 N;
    public zdb O;
    public boolean P;
    public final mm Q;
    public final Paint R;
    public Drawable S;
    public Drawable T;
    public final Paint U;
    public int V;
    public int W;
    public Bitmap a;
    public final Matrix a0;
    public final Rect b;
    public final float[] b0;
    public final Rect c;
    public float c0;
    public zbb d;
    public float d0;
    public jjc e;
    public float e0;
    public int f;
    public boolean f0;
    public final mm g0;
    public int h;
    public boolean h0;
    public final Matrix i0;
    public final Matrix j0;
    public final Matrix k0;
    public boolean l0;
    public final PointF m0;
    public jic n;
    public final PointF n0;
    public float o0;
    public double p0;
    public boolean q0;
    public TextureView r;
    public boolean r0;
    public hc8 s;
    public boolean s0;
    public final Matrix t0;
    public final Matrix u0;
    public float v0;
    public zdb w;
    public boolean w0;
    public gt9 x;
    public boolean x0;
    public jjc y;
    public long y0;
    public Runnable z0;

    public zp8(Activity activity, tl0 tl0Var, n00 n00Var) {
        super(activity);
        this.b = new Rect();
        this.c = new Rect();
        Paint paint = new Paint(1);
        new yp8(this, (byte) 1);
        this.L = new yp8(this, (byte) 2);
        this.M = new yp8(this, (byte) 3);
        this.N = new yp8(this, (byte) 4);
        this.Q = new mm(this, 0L, 350L, v43.h);
        this.R = new Paint(7);
        this.U = new Paint(1);
        this.a0 = new Matrix();
        this.b0 = new float[2];
        this.f0 = true;
        this.g0 = new mm(this, 0L, 320L, v43.g);
        this.h0 = false;
        this.i0 = new Matrix();
        this.j0 = new Matrix();
        this.k0 = new Matrix();
        this.l0 = true;
        this.m0 = new PointF();
        this.n0 = new PointF();
        this.t0 = new Matrix();
        this.u0 = new Matrix();
        this.A0 = new HashSet();
        this.H = tl0Var;
        this.I = n00Var;
        paint.setStrokeWidth(hl.M(1.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setShadowLayer(hl.M(3.0f), 0.0f, hl.M(1.0f), TLObject.FLAG_30);
    }

    public static Drawable d(Drawable drawable, int i, long j, boolean z) {
        TLRPC.WallPaper wallPaper = null;
        if (j == Long.MIN_VALUE) {
            return null;
        }
        if (j >= 0) {
            TLRPC.UserFull Y1 = ef7.s1(i).Y1(j);
            if (Y1 != null) {
                wallPaper = Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = ef7.s1(i).N0(-j);
            if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
        }
        return e(drawable, i, wallPaper, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Drawable e(Drawable drawable, int i, TLRPC.WallPaper wallPaper, boolean z) {
        qz3 qz3Var;
        int[] iArr;
        vrb i2;
        if (wallPaper != null) {
            if (TextUtils.isEmpty(kf2.h(wallPaper))) {
                return n82.d(drawable, wallPaper, z);
            }
            if (wallPaper.settings != null) {
                qz3Var = kf2.e(i).g(atb.d(wallPaper.settings.emoticon));
                if (qz3Var == null) {
                    return f(i, qz3Var, z);
                }
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String str = "Blue";
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (xrb.O0(string) == null || xrb.O0(string).o()) {
                    string = "Blue";
                }
                String str2 = "Dark Blue";
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (xrb.O0(string2) == null || !xrb.O0(string2).o()) {
                    string2 = "Dark Blue";
                }
                wrb wrbVar = xrb.I;
                if (!string.equals(string2)) {
                    str2 = string2;
                } else if (wrbVar.o() || string.equals("Dark Blue") || string.equals("Night")) {
                    str2 = string2;
                    wrb O0 = !z ? xrb.O0(str2) : xrb.O0(str);
                    SparseIntArray sparseIntArray = new SparseIntArray();
                    String[] strArr = new String[1];
                    String str3 = O0.d;
                    SparseIntArray R0 = str3 == null ? xrb.R0(null, str3, strArr) : xrb.R0(new File(O0.b), null, strArr);
                    iArr = xrb.hm;
                    if (iArr != null) {
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            sparseIntArray.put(i3, iArr[i3]);
                        }
                    }
                    i2 = O0.i(false);
                    if (i2 == null) {
                        i2.d(R0, sparseIntArray);
                    } else {
                        for (int i4 = 0; i4 < R0.size(); i4++) {
                            sparseIntArray.put(R0.keyAt(i4), R0.valueAt(i4));
                        }
                    }
                    km2 I = xrb.I(O0, sparseIntArray, strArr[0], 0, true);
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) I.c;
                    return bitmapDrawable == null ? bitmapDrawable : (Drawable) I.b;
                }
                str = string;
                if (!z) {
                }
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                String[] strArr2 = new String[1];
                String str32 = O0.d;
                if (str32 == null) {
                }
                iArr = xrb.hm;
                if (iArr != null) {
                }
                i2 = O0.i(false);
                if (i2 == null) {
                }
                km2 I2 = xrb.I(O0, sparseIntArray2, strArr2[0], 0, true);
                BitmapDrawable bitmapDrawable2 = (BitmapDrawable) I2.c;
                if (bitmapDrawable2 == null) {
                }
            }
        }
        qz3Var = null;
        if (qz3Var == null) {
        }
    }

    public static Drawable f(int i, final qz3 qz3Var, final boolean z) {
        if (qz3Var.l()) {
            xrb.I(qz3.d(z), qz3Var.g(i, z ? 1 : 0), ((pz3) qz3Var.f.get(z ? 1 : 0)).g, 0, false);
            return new ColorDrawable(-16777216);
        }
        SparseIntArray g = qz3Var.g(i, z ? 1 : 0);
        int i2 = xrb.Ee;
        int i3 = g.get(i2, xrb.w0(null, i2, false));
        int i4 = xrb.Fe;
        int i5 = g.get(i4, xrb.w0(null, i4, false));
        int i6 = xrb.Ge;
        int i7 = g.get(i6, xrb.w0(null, i6, false));
        int i8 = xrb.He;
        int i9 = g.get(i8, xrb.w0(null, i8, false));
        final sj7 sj7Var = new sj7();
        sj7Var.g = false;
        sj7Var.r(qz3Var.j(z ? 1 : 0).settings.intensity, sj7Var.u);
        sj7Var.n(true, i3, i5, i7, i9);
        sj7Var.t(0);
        final int f = sj7Var.f();
        qz3Var.n(z ? 1 : 0, new ResultCallback() { // from class: xp8
            @Override // org.telegram.tgnet.ResultCallback
            public final void onComplete(Object obj) {
                Pair pair = (Pair) obj;
                if (pair != null) {
                    long longValue = ((Long) pair.first).longValue();
                    Bitmap bitmap = ((nzc) pair.second).a;
                    qz3 qz3Var2 = qz3.this;
                    if (longValue != qz3Var2.h(z ? 1 : 0) || bitmap == null) {
                        return;
                    }
                    int i10 = qz3Var2.j(z ? 1 : 0).settings.intensity;
                    sj7 sj7Var2 = sj7Var;
                    sj7Var2.r(i10, bitmap);
                    sj7Var2.s(f);
                    sj7Var2.q(1.0f);
                }
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(TLRPC.TL_error tL_error) {
            }

            @Override // org.telegram.tgnet.ResultCallback
            public final void onError(Throwable th) {
            }
        });
        return sj7Var;
    }

    private void setupCollage(zbb zbbVar) {
        hwb hwbVar = this.G;
        if (hwbVar != null) {
            hwbVar.setCollage(zbbVar != null ? zbbVar.T : null);
        }
    }

    private void setupImage(zbb zbbVar) {
        Utilities.g.c(new i58(this, zbbVar, (byte) 25));
    }

    public abstract void a();

    public final void b() {
        float f;
        float f2;
        jjc jjcVar = this.e;
        float f3 = 0.0f;
        if (jjcVar != null) {
            if (!this.P) {
                zbb zbbVar = this.d;
                if (zbbVar == null) {
                    f2 = 1.0f;
                } else if (!zbbVar.Y) {
                    f2 = zbbVar.P;
                }
                jjcVar.A0(f2);
            }
            f2 = 0.0f;
            jjcVar.A0(f2);
        }
        jjc jjcVar2 = this.y;
        if (jjcVar2 != null) {
            if (this.P) {
                f = 0.0f;
            } else {
                zbb zbbVar2 = this.d;
                f = zbbVar2 != null ? zbbVar2.u0 : 1.0f;
            }
            jjcVar2.A0(f);
        }
        jjc jjcVar3 = this.E;
        if (jjcVar3 != null) {
            if (!this.P) {
                zbb zbbVar3 = this.d;
                f3 = zbbVar3 != null ? zbbVar3.G : 1.0f;
            }
            jjcVar3.A0(f3);
        }
        ul2 ul2Var = this.F;
        if (ul2Var != null) {
            ul2Var.setMuted(this.P);
        }
    }

    public final void c(Matrix matrix) {
        if (this.d == null) {
            return;
        }
        float[] fArr = this.b0;
        fArr[0] = r0.k0 / 2.0f;
        fArr[1] = r0.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.c0 = fArr[0];
        this.d0 = fArr[1];
        zbb zbbVar = this.d;
        fArr[0] = zbbVar.k0;
        fArr[1] = zbbVar.l0 / 2.0f;
        matrix.mapPoints(fArr);
        this.e0 = (float) Math.toDegrees(Math.atan2(fArr[1] - this.d0, fArr[0] - this.c0));
        float f = fArr[0];
        float f2 = fArr[1];
        zbb zbbVar2 = this.d;
        fArr[0] = zbbVar2.k0 / 2.0f;
        fArr[1] = zbbVar2.l0;
        matrix.mapPoints(fArr);
        float f3 = fArr[0];
        float f4 = fArr[1];
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.T != null) {
            if (this.h0) {
                Path path = new Path();
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, getWidth(), getHeight());
                path.addRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), Path.Direction.CW);
                canvas.save();
                canvas.clipPath(path);
            }
            Drawable drawable = this.T;
            float e = ((drawable instanceof sj7) && ((sj7) drawable).u == null) ? 0.0f : this.Q.e(false, 1.0f);
            Drawable drawable2 = this.S;
            if (drawable2 != null && e < 1.0f) {
                drawable2.setAlpha((int) ((1.0f - e) * 255.0f));
                zbb.j(canvas, this.S, getWidth(), getHeight());
            }
            this.T.setAlpha((int) (e * 255.0f));
            zbb.j(canvas, this.T, getWidth(), getHeight());
            if (this.h0) {
                canvas.restore();
            }
            canvas2 = canvas;
        } else {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.U);
        }
        w33 w33Var = this.B0;
        if (w33Var != null) {
            w33Var.d.b(canvas2, true);
        } else if (this.f0 && this.d != null && !i()) {
            float d = this.g0.d(this.a == null);
            if (this.a != null) {
                canvas2.save();
                canvas2.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                canvas2.concat(this.d.n0);
                if (this.d.m0 != null) {
                    canvas2.translate(r5.k0 / 2.0f, r5.l0 / 2.0f);
                    canvas2.rotate(-this.d.Q);
                    zbb zbbVar = this.d;
                    int i = zbbVar.k0;
                    int i2 = zbbVar.l0;
                    int i3 = zbbVar.Q;
                    mq6 mq6Var = zbbVar.m0;
                    if (((i3 + mq6Var.k) / 90) % 2 == 1) {
                        i2 = i;
                        i = i2;
                    }
                    float f = mq6Var.e;
                    float f2 = mq6Var.f;
                    float f3 = i;
                    float f4 = i2;
                    canvas2.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (f * f3) / 2.0f, (f2 * f4) / 2.0f);
                    float f5 = this.d.m0.c;
                    canvas2.scale(f5, f5);
                    mq6 mq6Var2 = this.d.m0;
                    canvas2.translate(mq6Var2.a * f3, mq6Var2.b * f4);
                    canvas2.rotate(this.d.m0.d + r0.k);
                    if (this.d.m0.l) {
                        canvas2.scale(-1.0f, 1.0f);
                    }
                    canvas2.rotate(this.d.Q);
                    zbb zbbVar2 = this.d;
                    canvas2.translate((-zbbVar2.k0) / 2.0f, (-zbbVar2.l0) / 2.0f);
                }
                Paint paint = this.R;
                paint.setAlpha((int) ((1.0f - d) * 255.0f));
                int width = this.a.getWidth();
                int height = this.a.getHeight();
                Rect rect = this.b;
                rect.set(0, 0, width, height);
                zbb zbbVar3 = this.d;
                int i4 = zbbVar3.k0;
                int i5 = zbbVar3.l0;
                Rect rect2 = this.c;
                rect2.set(0, 0, i4, i5);
                canvas2.drawBitmap(this.a, rect, rect2, paint);
                canvas2.restore();
            }
        }
        super.dispatchDraw(canvas2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0171, code lost:
    
        if (r1 != false) goto L70;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        boolean v = v(motionEvent);
        qfb qfbVar = ((ffb) this).D0;
        gfb gfbVar = qfbVar.d1;
        boolean z = false;
        if (gfbVar == null || !gfbVar.O1) {
            gc8 gc8Var = qfbVar.D1;
            a68 a68Var = gc8Var.J;
            if (gc8Var.w && motionEvent.getPointerCount() == 1) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    gc8Var.E = false;
                    gc8Var.F = System.currentTimeMillis();
                    gc8Var.G = motionEvent.getX();
                    gc8Var.H = motionEvent.getY();
                    hc8 hc8Var = gc8Var.x;
                    if (hc8Var != null) {
                        gc8Var.I = hc8Var.getEnhanceValue();
                    }
                    z = true;
                    if (motionEvent.getAction() == 0) {
                        this.y0 = System.currentTimeMillis();
                    } else if (motionEvent.getAction() == 1) {
                        if (System.currentTimeMillis() - this.y0 <= ViewConfiguration.getTapTimeout() && (runnable = this.z0) != null) {
                            runnable.run();
                        }
                        this.y0 = 0L;
                    } else if (motionEvent.getAction() == 3) {
                        this.y0 = 0L;
                    }
                    if (!z) {
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    if (motionEvent.getPointerCount() <= 1) {
                        super.dispatchTouchEvent(motionEvent);
                    }
                    return true;
                }
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (!gc8Var.E && System.currentTimeMillis() - gc8Var.F <= ViewConfiguration.getLongPressTimeout() && Math.abs(gc8Var.H - y) < Math.abs(gc8Var.G - x) && Math.abs(gc8Var.G - x) > hl.e) {
                        gc8Var.E = true;
                        hl.r(a68Var);
                        gc8Var.r = true;
                        gc8Var.invalidate();
                    }
                    if (gc8Var.E) {
                        float f = x - gc8Var.G;
                        if (gc8Var.x == null) {
                            gc8Var.y.run();
                        }
                        hc8 hc8Var2 = gc8Var.x;
                        if (hc8Var2 == null) {
                            gc8Var.E = false;
                        } else {
                            float enhanceValue = hc8Var2.getEnhanceValue();
                            float i = Utilities.i((f / (hl.q.x * 0.8f)) + enhanceValue, 1.0f, 0.0f);
                            int round = Math.round(i * 100.0f);
                            int round2 = Math.round(enhanceValue * 100.0f);
                            int round3 = Math.round(gc8Var.I * 100.0f);
                            if (round == round2 || !(round == 100 || round == 0)) {
                                if (Math.abs(round - round3) > (qia.o() == 2 ? 5 : 10)) {
                                    hl.X3(gc8Var);
                                    gc8Var.I = i;
                                }
                            } else {
                                try {
                                    gc8Var.performHapticFeedback(3, 1);
                                } catch (Exception unused) {
                                }
                                gc8Var.I = i;
                            }
                            gc8Var.x.setEnhanceValue(i);
                            hc8 hc8Var3 = gc8Var.x;
                            StaticLayout staticLayout = new StaticLayout(String.valueOf(Math.round((hc8Var3 == null ? 0.0f : hc8Var3.getEnhanceValue()) * 100.0f)), gc8Var.b, gc8Var.getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                            gc8Var.f = staticLayout;
                            gc8Var.h = staticLayout.getLineCount() > 0 ? gc8Var.f.getLineWidth(0) : 0.0f;
                            gc8Var.n = gc8Var.f.getLineCount() > 0 ? gc8Var.f.getLineLeft(0) : 0.0f;
                            gc8Var.invalidate();
                        }
                    }
                    gc8Var.G = x;
                    gc8Var.H = y;
                } else if (action == 1 || action == 3) {
                    gc8Var.E = false;
                    gc8Var.F = -1L;
                    hc8 hc8Var4 = gc8Var.x;
                    if (hc8Var4 != null) {
                        gc8Var.I = hc8Var4.getEnhanceValue();
                    }
                    hl.e3(a68Var, 600L);
                }
            } else if (gc8Var.r) {
                gc8Var.r = false;
                gc8Var.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zbb zbbVar;
        zbb zbbVar2;
        jic jicVar = this.n;
        if (view == jicVar && (zbbVar2 = this.d) != null && zbbVar2.u) {
            return false;
        }
        if ((view != jicVar && view != this.r) || (zbbVar = this.d) == null || zbbVar.m0 == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.scale(getWidth() / this.d.i0, getHeight() / this.d.j0);
        canvas.concat(this.d.n0);
        if (this.d.m0 != null) {
            canvas.translate(r0.k0 / 2.0f, r0.l0 / 2.0f);
            canvas.rotate(-this.d.Q);
            zbb zbbVar3 = this.d;
            int i = zbbVar3.k0;
            int i2 = zbbVar3.l0;
            int i3 = zbbVar3.Q;
            mq6 mq6Var = zbbVar3.m0;
            if (((i3 + mq6Var.k) / 90) % 2 == 1) {
                i2 = i;
                i = i2;
            }
            float f = mq6Var.e;
            float f2 = mq6Var.f;
            canvas.clipRect(((-i) * f) / 2.0f, ((-i2) * f2) / 2.0f, (i * f) / 2.0f, (i2 * f2) / 2.0f);
            canvas.rotate(this.d.Q);
            zbb zbbVar4 = this.d;
            canvas.translate((-zbbVar4.k0) / 2.0f, (-zbbVar4.l0) / 2.0f);
        }
        canvas.concat(this.i0);
        canvas.scale(1.0f / (getWidth() / this.d.i0), 1.0f / (getHeight() / this.d.j0));
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.graphics.Bitmap[], java.io.Serializable] */
    public final void g(ngc ngcVar, View... viewArr) {
        jic jicVar;
        int M = (int) (hl.M(26.0f) * hl.p);
        int M2 = (int) (hl.M(30.33f) * hl.p);
        int M3 = (int) (hl.M(4.0f) * hl.p);
        ?? r5 = new Bitmap[viewArr.length];
        for (int i = 0; i < viewArr.length; i++) {
            View view = viewArr[i];
            if (view != null && view.getWidth() >= 0 && viewArr[i].getHeight() > 0) {
                View view2 = viewArr[i];
                if (view2 == this && (jicVar = this.n) != null) {
                    r5[i] = jicVar.getBitmap();
                } else if (view2 instanceof TextureView) {
                    r5[i] = ((TextureView) view2).getBitmap();
                } else if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0) {
                    r5[i] = Bitmap.createBitmap(M, M2, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(r5[i]);
                    canvas.save();
                    float max = Math.max(M / viewArr[i].getWidth(), M2 / viewArr[i].getHeight());
                    canvas.scale(max, max);
                    viewArr[i].draw(canvas);
                    canvas.restore();
                }
            }
        }
        Utilities.e.c(new rt2(M, M2, M3, r5, ngcVar, (byte) 1));
    }

    public int getContentHeight() {
        zbb zbbVar = this.d;
        if (zbbVar == null) {
            return 1;
        }
        return zbbVar.l0;
    }

    public int getContentWidth() {
        zbb zbbVar = this.d;
        if (zbbVar == null) {
            return 1;
        }
        return zbbVar.k0;
    }

    public long getCurrentPosition() {
        jjc jjcVar = this.e;
        if (jjcVar != null) {
            return jjcVar.S();
        }
        jjc jjcVar2 = this.y;
        if (jjcVar2 != null) {
            return jjcVar2.S();
        }
        jjc jjcVar3 = this.E;
        if (jjcVar3 != null) {
            return jjcVar3.S();
        }
        return 0L;
    }

    public long getDuration() {
        zbb zbbVar = this.d;
        if (zbbVar != null) {
            double d = zbbVar.i;
            if (d >= 0.0d) {
                return (long) (d * 1000.0d);
            }
        }
        jjc jjcVar = this.e;
        if (jjcVar == null || jjcVar.U() == -9223372036854775807L) {
            return 1L;
        }
        return this.e.U();
    }

    public int getOrientation() {
        zbb zbbVar = this.d;
        if (zbbVar == null) {
            return 0;
        }
        return zbbVar.Q;
    }

    public Pair<Integer, Integer> getPaintSize() {
        return this.d == null ? new Pair<>(1080, 1920) : new Pair<>(Integer.valueOf(this.d.i0), Integer.valueOf(this.d.j0));
    }

    public Bitmap getPhotoBitmap() {
        return this.a;
    }

    public jic getTextureView() {
        return this.n;
    }

    public abstract void h();

    public final boolean i() {
        zbb zbbVar;
        return (this.F == null || (zbbVar = this.d) == null || !zbbVar.v()) ? false : true;
    }

    public final boolean j() {
        return !this.A0.contains(-9982);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(zbb zbbVar) {
        long j;
        long j2;
        String str;
        Bitmap[] bitmapArr = new Bitmap[1];
        boolean[] zArr = {true};
        if (zbbVar != null) {
            int measuredWidth = getMeasuredWidth() <= 0 ? hl.q.x : getMeasuredWidth();
            int i = (int) ((measuredWidth << 4) / 9.0f);
            if (zbbVar.K) {
                Bitmap bitmap = zbbVar.M0;
                if (bitmap != null) {
                    bitmapArr[0] = bitmap;
                }
                if (bitmapArr[0] == null && (str = zbbVar.N) != null && str.startsWith("vthumb://")) {
                    j = Long.parseLong(zbbVar.N.substring(9));
                    if (bitmapArr[0] == null && Build.VERSION.SDK_INT >= 29) {
                        try {
                            bitmapArr[0] = getContext().getContentResolver().loadThumbnail(zbbVar.K ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j), new Size(measuredWidth, i), null);
                        } catch (Exception unused) {
                        }
                    }
                    j2 = j;
                    if (j2 >= 0 && zbbVar.K && zbbVar.N == null) {
                        invalidate();
                        return;
                    }
                    if (bitmapArr[0] == null) {
                        File file = zbbVar.Z0;
                        if (file == null) {
                            file = zbbVar.L;
                        }
                        if (file == null) {
                            return;
                        }
                        ln1 ln1Var = new ln1((Object) this, (Object) zbbVar, j2, (Object) file.getPath(), (byte) 7);
                        boolean z = zbbVar.K;
                        bitmapArr[0] = zbb.q(ln1Var, measuredWidth, i, !z ? zbbVar.Q : 0, !z);
                        zArr[0] = false;
                    }
                }
            }
            j = -1;
            j2 = j;
            if (j2 >= 0) {
            }
            if (bitmapArr[0] == null) {
            }
        }
        hl.d3(new t07(this, bitmapArr, zbbVar, zArr, (byte) 25));
    }

    public final void l(zbb zbbVar) {
        this.d = zbbVar;
        if (zbbVar == null) {
            setupImage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zbbVar.K) {
            setupImage(zbbVar);
            if (zbbVar.A0 == 0 && zbbVar.B0 == 0) {
                zbbVar.y(new yp8(this, (byte) 5));
            } else {
                r();
            }
        } else {
            setupImage(zbbVar);
            r();
        }
        a();
        u(zbbVar);
        q(zbbVar, false);
        s(zbbVar, null, false);
    }

    public final void m(long j) {
        jjc jjcVar = this.e;
        if (jjcVar != null) {
            jjcVar.p0(j, false);
        } else if (i()) {
            this.F.m(j, false);
        } else {
            jjc jjcVar2 = this.y;
            if (jjcVar2 != null) {
                jjcVar2.p0(j, false);
            } else {
                jjc jjcVar3 = this.E;
                if (jjcVar3 != null) {
                    jjcVar3.p0(j, false);
                }
            }
        }
        w(true);
        y(true);
    }

    public final void n(zbb zbbVar, pcb pcbVar, long j) {
        this.d = zbbVar;
        byte b = 0;
        if (zbbVar == null) {
            t(null, pcbVar, j);
            setupImage(null);
            setupCollage(null);
            u(null);
            this.U.setShader(null);
            q(null, false);
            s(null, null, false);
            return;
        }
        if (zbbVar.v()) {
            setupImage(null);
            t(null, pcbVar, j);
            setupCollage(zbbVar);
        } else if (zbbVar.K) {
            setupImage(zbbVar);
            setupCollage(null);
            t(zbbVar, pcbVar, j);
            if (zbbVar.A0 == 0 && zbbVar.B0 == 0) {
                zbbVar.y(new yp8(this, b));
            } else {
                r();
            }
        } else {
            setupCollage(null);
            t(null, pcbVar, 0L);
            setupImage(zbbVar);
            r();
        }
        a();
        u(zbbVar);
        q(zbbVar, false);
        s(zbbVar, null, false);
    }

    public final void o(TextureView textureView, hc8 hc8Var) {
        TextureView textureView2 = this.r;
        if (textureView2 != null) {
            removeView(textureView2);
            this.r = null;
        }
        this.s = hc8Var;
        this.r = textureView;
        if (hc8Var != null) {
            int i = this.V;
            int i2 = this.W;
            ug4 ug4Var = hc8Var.m0;
            if (ug4Var != null) {
                ug4Var.f(i, i2);
            } else {
                hc8Var.K0 = i;
                hc8Var.L0 = i2;
            }
        }
        TextureView textureView3 = this.r;
        if (textureView3 != null) {
            addView(textureView3);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.l0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        v(motionEvent);
        return true;
    }

    public final void p(a77 a77Var) {
        long duration;
        zbb zbbVar = this.d;
        if (zbbVar != null) {
            zbbVar.j = true;
            if (a77Var != null) {
                int i = a77Var.K1;
                if (a77Var.k != null) {
                    TLRPC.Document F0 = a77Var.F0();
                    if (F0 != null && F0.id != 0) {
                        this.d.z = new TLRPC.TL_inputDocument();
                        TLRPC.InputDocument inputDocument = this.d.z;
                        inputDocument.id = F0.id;
                        inputDocument.file_reference = F0.file_reference;
                        inputDocument.access_hash = F0.access_hash;
                    }
                    int i2 = 0;
                    if (TextUtils.isEmpty(a77Var.k.attachPath)) {
                        zc4.H(i);
                        File K = zc4.K(F0, null, false, true);
                        if (K == null || !K.exists()) {
                            zc4.H(i);
                            K = zc4.K(F0, null, true, true);
                            if (K == null || !K.exists()) {
                                zbb zbbVar2 = this.d;
                                zbbVar2.y = null;
                                zbbVar2.z = null;
                                zbbVar2.A = null;
                                zbbVar2.B = null;
                                zbbVar2.D = 0L;
                                zbbVar2.C = 0L;
                                zbbVar2.E = 0.0f;
                                zbbVar2.F = 1.0f;
                                return;
                            }
                            this.d.y = K.getAbsolutePath();
                        }
                        this.d.y = K.getAbsolutePath();
                    } else {
                        this.d.y = a77Var.k.attachPath;
                    }
                    zbb zbbVar3 = this.d;
                    zbbVar3.A = null;
                    zbbVar3.B = null;
                    if (F0 != null) {
                        ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
                        int size = arrayList.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = arrayList.get(i3);
                            i3++;
                            TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                            if (documentAttribute2 instanceof TLRPC.TL_documentAttributeAudio) {
                                this.d.A = documentAttribute2.performer;
                                if (!TextUtils.isEmpty(documentAttribute2.title)) {
                                    this.d.B = documentAttribute2.title;
                                }
                                this.d.C = (long) (documentAttribute2.duration * 1000.0d);
                            } else if (documentAttribute2 instanceof TLRPC.TL_documentAttributeFilename) {
                                this.d.B = documentAttribute2.file_name;
                            }
                        }
                    }
                    zbb zbbVar4 = this.d;
                    zbbVar4.D = 0L;
                    if (zbbVar4.K) {
                        zbbVar4.D = (long) (zbbVar4.Z * getDuration());
                    }
                    this.d.E = 0.0f;
                    if (i()) {
                        ArrayList arrayList2 = this.F.h;
                        int size2 = arrayList2.size();
                        while (i2 < size2) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zbb zbbVar5 = ((tl2) obj).n;
                            if (zbbVar5 != null && zbbVar5.K) {
                                duration = this.F.getDuration();
                                break;
                            }
                        }
                    }
                    zbb zbbVar6 = this.d;
                    duration = zbbVar6.K ? getDuration() : zbbVar6.C;
                    hwb hwbVar = this.G;
                    int maxCount = hwbVar == null ? 1 : hwbVar.getMaxCount();
                    zbb zbbVar7 = this.d;
                    zbbVar7.F = zbbVar7.C != 0 ? Math.min(1.0f, Math.min(duration, maxCount * 59000) / this.d.C) : 1.0f;
                }
            }
            zbbVar.y = null;
            zbbVar.z = null;
            zbbVar.A = null;
            zbbVar.B = null;
            zbbVar.D = 0L;
            zbbVar.C = 0L;
            zbbVar.E = 0.0f;
            zbbVar.F = 1.0f;
        }
        q(this.d, true);
    }

    public final void q(zbb zbbVar, boolean z) {
        boolean z2;
        jjc jjcVar = this.E;
        if (jjcVar != null) {
            jjcVar.f0();
            this.E.l0();
            this.E = null;
        }
        if (zbbVar != null) {
            hwb hwbVar = this.G;
            boolean z3 = false;
            if (hwbVar != null) {
                String str = zbbVar.y;
                String str2 = zbbVar.A;
                String str3 = zbbVar.B;
                long j = zbbVar.C;
                long j2 = zbbVar.D;
                float f = zbbVar.E;
                float f2 = zbbVar.F;
                float f3 = zbbVar.G;
                if (!TextUtils.equals(hwbVar.P, str)) {
                    awb awbVar = hwbVar.b0;
                    if (awbVar != null) {
                        awbVar.a();
                        hwbVar.b0 = null;
                        hwbVar.V = false;
                    }
                    hwbVar.P = str;
                    hwbVar.p();
                }
                hwbVar.P = str;
                boolean isEmpty = TextUtils.isEmpty(str);
                hwbVar.O = !isEmpty;
                if (isEmpty) {
                    hwbVar.Q = false;
                    str2 = null;
                    str3 = null;
                }
                String str4 = TextUtils.isEmpty(str2) ? null : str2;
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                if (hwbVar.O) {
                    hwbVar.S = j;
                    hwbVar.R = j2 - ((long) (j * f));
                    hwbVar.T = f;
                    hwbVar.U = f2;
                    hwbVar.W = f3;
                    if (str4 != null) {
                        StaticLayout staticLayout = new StaticLayout(str4, hwbVar.M0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        hwbVar.N0 = staticLayout;
                        hwbVar.O0 = staticLayout.getLineCount() > 0 ? hwbVar.N0.getLineWidth(0) : 0.0f;
                        hwbVar.P0 = hwbVar.N0.getLineCount() > 0 ? hwbVar.N0.getLineLeft(0) : 0.0f;
                    } else {
                        hwbVar.O0 = 0.0f;
                        hwbVar.N0 = null;
                    }
                    if (str3 != null) {
                        StaticLayout staticLayout2 = new StaticLayout(str3, hwbVar.Q0, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                        hwbVar.R0 = staticLayout2;
                        hwbVar.S0 = staticLayout2.getLineCount() > 0 ? hwbVar.R0.getLineWidth(0) : 0.0f;
                        hwbVar.T0 = hwbVar.R0.getLineCount() > 0 ? hwbVar.R0.getLineLeft(0) : 0.0f;
                    } else {
                        hwbVar.S0 = 0.0f;
                        hwbVar.R0 = null;
                    }
                }
                if (z) {
                    z2 = true;
                } else {
                    z2 = true;
                    hwbVar.f0.f(hwbVar.O, true);
                }
                hwbVar.invalidate();
            } else {
                z2 = true;
            }
            if (zbbVar.y != null) {
                jjc jjcVar2 = new jjc();
                this.E = jjcVar2;
                jjcVar2.E = z2;
                jjcVar2.K = new h44((Object) this, (byte) 25);
                jjcVar2.i0(Uri.fromFile(new File(zbbVar.y)), "other");
                b();
                if (this.e != null && getDuration() > 0) {
                    long duration = (long) (zbbVar.Z * getDuration());
                    this.e.p0(duration, false);
                    this.G.setProgress(duration);
                }
                z2 = true;
                w(true);
            }
            qfb qfbVar = ((ffb) this).D0;
            ueb uebVar = qfbVar.w1;
            if (uebVar != null) {
                zbb zbbVar2 = qfbVar.L1;
                if (zbbVar2 != null && zbbVar2.y != null) {
                    z3 = z2;
                }
                uebVar.setHasAudio(z3);
            }
        }
    }

    public final void r() {
        if (this.d == null) {
            return;
        }
        int measuredHeight = getMeasuredHeight() > 0 ? getMeasuredHeight() : hl.q.y;
        zbb zbbVar = this.d;
        int i = zbbVar.A0;
        Paint paint = this.U;
        if (i == 0 || zbbVar.B0 == 0) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                new jq0((Object) this, measuredHeight, (byte) 3).a(wne.b(bitmap, true));
            } else {
                paint.setShader(null);
            }
        } else {
            float f = measuredHeight;
            zbb zbbVar2 = this.d;
            int i2 = zbbVar2.A0;
            this.V = i2;
            int i3 = zbbVar2.B0;
            this.W = i3;
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, new int[]{i2, i3}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
            jic jicVar = this.n;
            if (jicVar != null) {
                int i4 = this.V;
                int i5 = this.W;
                ug4 ug4Var = jicVar.b;
                if (ug4Var == null) {
                    jicVar.n = i4;
                    jicVar.r = i5;
                } else {
                    ug4Var.f(i4, i5);
                }
            }
            hc8 hc8Var = this.s;
            if (hc8Var != null) {
                int i6 = this.V;
                int i7 = this.W;
                ug4 ug4Var2 = hc8Var.m0;
                if (ug4Var2 != null) {
                    ug4Var2.f(i6, i7);
                } else {
                    hc8Var.K0 = i6;
                    hc8Var.L0 = i7;
                }
            }
        }
        invalidate();
    }

    public final void s(zbb zbbVar, gt9 gt9Var, boolean z) {
        jjc jjcVar;
        if (zbbVar == null || zbbVar.o0 == null) {
            jjc jjcVar2 = this.y;
            if (jjcVar2 != null) {
                jjcVar2.f0();
                this.y.l0();
                this.y = null;
            }
            hwb hwbVar = this.G;
            if (hwbVar != null) {
                hwbVar.setRoundNull(z);
            }
            this.x = null;
            hl.r(this.L);
            return;
        }
        jjc jjcVar3 = this.y;
        if (jjcVar3 != null) {
            jjcVar3.l0();
            this.y = null;
        }
        jjc jjcVar4 = new jjc();
        this.y = jjcVar4;
        jjcVar4.E = true;
        jjcVar4.K = new bj4((Object) this, (byte) 29);
        this.y.i0(Uri.fromFile(zbbVar.o0), "other");
        b();
        this.x = gt9Var;
        if (gt9Var != null && (jjcVar = this.y) != null) {
            jjcVar.z0(gt9Var.w0);
        }
        this.G.n(zbbVar.o0.getAbsolutePath(), zbbVar.q0, zbbVar.r0, zbbVar.s0, zbbVar.t0, zbbVar.u0, z);
        y(true);
    }

    public void set(zbb zbbVar) {
        n(zbbVar, null, 0L);
    }

    public void setAllowCropping(boolean z) {
        this.l0 = z;
    }

    public void setCollageView(ul2 ul2Var) {
        this.F = ul2Var;
    }

    public void setCropEditorDrawing(w33 w33Var) {
        if (this.B0 != w33Var) {
            this.B0 = w33Var;
            invalidate();
        }
    }

    public void setDraw(boolean z) {
        this.f0 = z;
        invalidate();
    }

    public void setOnTapListener(Runnable runnable) {
        this.z0 = runnable;
    }

    public void setVideoTimelineView(hwb hwbVar) {
        this.G = hwbVar;
        if (hwbVar != null) {
            hwbVar.setDelegate(new zh4((Object) this, (byte) 27));
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            set(null);
        }
    }

    public final void t(zbb zbbVar, pcb pcbVar, long j) {
        ArrayList arrayList;
        yl0 yl0Var;
        if (zbbVar == null || zbbVar.v()) {
            jjc jjcVar = this.e;
            if (jjcVar != null) {
                jjcVar.f0();
                this.e.l0();
                this.e = null;
            }
            n00 n00Var = this.I;
            if (n00Var == null || !n00Var.g) {
                jic jicVar = this.n;
                if (jicVar != null) {
                    jicVar.clearAnimation();
                    this.n.animate().alpha(0.0f).withEndAction(new yp8(this, (byte) 6)).start();
                }
            } else {
                n00Var.a(null);
            }
            hwb hwbVar = this.G;
            if (hwbVar != null) {
                hwbVar.o(false, null, 1L, 0.0f);
            }
            hl.r(this.L);
            if (pcbVar != null) {
                hl.d3(pcbVar);
                return;
            }
            return;
        }
        jjc jjcVar2 = this.e;
        if (jjcVar2 != null) {
            jjcVar2.l0();
            this.e = null;
        }
        byte b = 1;
        byte b2 = 0;
        jjc jjcVar3 = new jjc();
        this.e = jjcVar3;
        jjcVar3.E = true;
        jjcVar3.K = new cn3((ViewGroup) this, (Object) zbbVar, (Object) new Runnable[]{pcbVar}, (byte) 25);
        jic jicVar2 = this.n;
        if (jicVar2 != null) {
            jicVar2.clearAnimation();
            jic jicVar3 = this.n;
            ug4 ug4Var = jicVar3.b;
            if (ug4Var != null) {
                ug4Var.postRunnable(new sg4(ug4Var, b2));
            }
            jicVar3.a = null;
            removeView(this.n);
            this.n = null;
        }
        this.n = new jic(this.e, getContext());
        this.H.e();
        jic jicVar4 = this.n;
        tl0 tl0Var = zbbVar.u ? null : this.H;
        jicVar4.s = tl0Var;
        ug4 ug4Var2 = jicVar4.b;
        if (ug4Var2 != null && (yl0Var = ug4Var2.J) != null) {
            tl0 tl0Var2 = yl0Var.t;
            if (tl0Var2 != null && tl0Var2.m != null) {
                tl0Var2.m = null;
            }
            yl0Var.t = tl0Var;
            if (tl0Var != null && tl0Var.m != yl0Var) {
                tl0Var.m = yl0Var;
                tl0Var.d();
            }
        }
        this.n.setOpaque(false);
        a();
        n00 n00Var2 = this.I;
        if (n00Var2 == null || !n00Var2.g) {
            this.n.setAlpha(pcbVar != null ? 1.0f : 0.0f);
            addView(this.n, rwe.e(-2, -2, 51));
        } else {
            n00Var2.a(this.n);
        }
        uk7 uk7Var = new uk7(this, (byte) 18);
        ybb ybbVar = zbbVar.d1;
        if (ybbVar != null) {
            uk7Var.a(ybbVar);
        } else if (!zbbVar.K || Build.VERSION.SDK_INT < 24) {
            ybb ybbVar2 = new ybb();
            zbbVar.d1 = ybbVar2;
            uk7Var.a(ybbVar2);
        } else {
            Utilities.e.c(new vbb(zbbVar, uk7Var, b));
        }
        File file = zbbVar.Z0;
        if (file == null) {
            file = zbbVar.L;
        }
        this.e.i0(Uri.fromFile(file), "other");
        this.e.t0(this.A0.isEmpty());
        this.e.r0(true);
        if (zbbVar.h) {
            j = (long) ((zbbVar.Z * zbbVar.h0) + j);
        }
        if (j > 0) {
            this.e.p0(j, false);
        }
        b();
        w(true);
        boolean z = zbbVar.u && (arrayList = zbbVar.v) != null && arrayList.size() == 1 && ((a77) zbbVar.v.get(0)).D == 5;
        hwb hwbVar2 = this.G;
        File file2 = zbbVar.Z0;
        if (file2 == null) {
            file2 = zbbVar.L;
        }
        hwbVar2.o(z, file2.getAbsolutePath(), getDuration(), zbbVar.P);
        this.G.setVideoLeft(zbbVar.Z);
        this.G.setVideoRight(zbbVar.a0);
        hwb hwbVar3 = this.G;
        if (hwbVar3 == null || j <= 0) {
            return;
        }
        hwbVar3.setProgress(j);
    }

    public final void u(zbb zbbVar) {
        Drawable drawable = this.T;
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        if (zbbVar == null) {
            this.T = null;
            return;
        }
        long j = zbbVar.z0;
        if (j == Long.MIN_VALUE) {
            this.T = null;
            return;
        }
        Drawable d = d(this.T, zbbVar.a, j, zbbVar.y0);
        zbbVar.x0 = d;
        this.T = d;
        if (this.S != d) {
            this.S = null;
        }
        if (d != null) {
            d.setCallback(this);
        }
        tl0 tl0Var = this.H;
        if (tl0Var != null) {
            Drawable drawable2 = this.T;
            if (drawable2 == null) {
                tl0Var.f(null, false);
            } else if (drawable2 instanceof BitmapDrawable) {
                tl0Var.f(((BitmapDrawable) drawable2).getBitmap(), false);
            } else {
                int intrinsicWidth = drawable2.getIntrinsicWidth();
                int intrinsicHeight = this.T.getIntrinsicHeight();
                if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                    intrinsicWidth = 1080;
                    intrinsicHeight = 1920;
                }
                float f = intrinsicWidth;
                float f2 = intrinsicHeight;
                float max = Math.max(100.0f / f, 100.0f / f2);
                if (max > 1.0f) {
                    intrinsicWidth = (int) (f * max);
                    intrinsicHeight = (int) (f2 * max);
                }
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                this.T.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                this.T.draw(new Canvas(createBitmap));
                tl0Var.f(createBitmap, true);
            }
        }
        invalidate();
    }

    public final boolean v(MotionEvent motionEvent) {
        double d;
        float f;
        PointF pointF;
        if (this.l0) {
            boolean z = motionEvent.getPointerCount() > 1;
            PointF pointF2 = this.n0;
            if (z) {
                pointF2.x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pointF2.y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                f = vxe.a(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
                d = Math.atan2(motionEvent.getY(1) - motionEvent.getY(0), motionEvent.getX(1) - motionEvent.getX(0));
            } else {
                pointF2.x = motionEvent.getX(0);
                pointF2.y = motionEvent.getY(0);
                d = 0.0d;
                f = 0.0f;
            }
            boolean z2 = this.q0;
            PointF pointF3 = this.m0;
            if (z2 != z) {
                pointF3.x = pointF2.x;
                pointF3.y = pointF2.y;
                this.o0 = f;
                this.p0 = d;
                this.q0 = z;
            }
            if (this.d != null) {
                float width = r2.i0 / getWidth();
                int actionMasked = motionEvent.getActionMasked();
                Matrix matrix = this.t0;
                if (actionMasked == 0) {
                    this.v0 = 0.0f;
                    this.w0 = false;
                    invalidate();
                    this.x0 = true;
                    matrix.set(this.d.n0);
                }
                if (motionEvent.getActionMasked() == 2 && this.x0 && this.d != null) {
                    float f2 = pointF2.x * width;
                    float f3 = pointF2.y * width;
                    float f4 = pointF3.x * width;
                    float f5 = pointF3.y * width;
                    if (motionEvent.getPointerCount() > 1) {
                        float f6 = this.o0;
                        if (f6 != 0.0f) {
                            float f7 = f / f6;
                            matrix.postScale(f7, f7, f2, f3);
                        }
                        pointF = pointF2;
                        float degrees = (float) Math.toDegrees(d - this.p0);
                        float f8 = this.v0 + degrees;
                        this.v0 = f8;
                        if (!this.s0) {
                            boolean z3 = Math.abs(f8) > 20.0f;
                            this.s0 = z3;
                            if (!z3) {
                                c(matrix);
                                this.s0 = (((float) Math.round(this.e0 / 90.0f)) * 90.0f) - this.e0 > 20.0f;
                            }
                            if (!this.w0) {
                                hl.X3(this);
                                this.w0 = true;
                            }
                        }
                        if (this.s0) {
                            matrix.postRotate(degrees, f2, f3);
                        }
                        this.r0 = true;
                    } else {
                        pointF = pointF2;
                    }
                    if (motionEvent.getPointerCount() > 1 || this.r0) {
                        matrix.postTranslate(f2 - f4, f3 - f5);
                    }
                    Matrix matrix2 = this.u0;
                    matrix2.set(matrix);
                    Matrix matrix3 = this.a0;
                    matrix3.set(matrix);
                    c(matrix3);
                    float round = (Math.round(this.e0 / 90.0f) * 90.0f) - this.e0;
                    if (this.s0) {
                        if (Math.abs(round) < 3.5f) {
                            matrix2.postRotate(round, this.c0, this.d0);
                            if (!this.w0) {
                                hl.X3(this);
                                this.w0 = true;
                            }
                        } else {
                            this.w0 = false;
                        }
                    }
                    this.d.n0.set(matrix2);
                    this.d.j = true;
                    a();
                    invalidate();
                } else {
                    pointF = pointF2;
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    if (motionEvent.getPointerCount() <= 1) {
                        this.r0 = false;
                        qfb qfbVar = ((ffb) this).D0;
                        qfbVar.p1.a(true, false, qfbVar.j0);
                        qfbVar.p1.b(qfbVar.d1.getText());
                    }
                    this.x0 = false;
                    this.s0 = false;
                    this.v0 = 0.0f;
                    this.w0 = false;
                    invalidate();
                }
                PointF pointF4 = pointF;
                pointF3.x = pointF4.x;
                pointF3.y = pointF4.y;
                this.o0 = f;
                this.p0 = d;
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.T == drawable || super.verifyDrawable(drawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00aa, code lost:
    
        if (r3 <= (r11 + r9)) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(boolean z) {
        long S;
        boolean c0;
        if (this.E == null || this.d == null) {
            return;
        }
        boolean z2 = true;
        if (this.e == null && this.y == null && !i()) {
            this.E.t0(this.A0.isEmpty());
            this.E.r0(true);
            long S2 = this.E.S();
            if (!z || this.E.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.E.U();
            zbb zbbVar = this.d;
            if ((U < zbbVar.E || U > zbbVar.F) && System.currentTimeMillis() - this.K > 500) {
                this.K = System.currentTimeMillis();
                this.E.p0(-this.d.D, false);
                return;
            }
            return;
        }
        if (i()) {
            S = this.F.getPositionWithOffset();
            c0 = this.F.r0;
        } else {
            jjc jjcVar = this.e;
            if (jjcVar == null) {
                jjcVar = this.y;
            }
            S = jjcVar.S();
            c0 = jjcVar.c0();
        }
        zbb zbbVar2 = this.d;
        float f = zbbVar2.F;
        float f2 = zbbVar2.E;
        float f3 = zbbVar2.C;
        long j = (long) ((f - f2) * f3);
        if (c0) {
            long j2 = zbbVar2.D;
            if (S >= j2) {
            }
        }
        z2 = false;
        long j3 = S - (zbbVar2.D - ((long) (f2 * f3)));
        if (this.E.c0() != z2) {
            this.E.t0(z2);
            this.E.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.E.S() - j3) > (i() ? lq7.W4 : lq7.E1)) {
                this.E.p0(j3, false);
            }
        }
    }

    public final void x(int i, boolean z) {
        HashSet hashSet = this.A0;
        if (z) {
            hashSet.add(Integer.valueOf(i));
        } else {
            hashSet.remove(Integer.valueOf(i));
        }
        jjc jjcVar = this.e;
        if (jjcVar != null) {
            jjcVar.t0(hashSet.isEmpty());
        }
        ul2 ul2Var = this.F;
        if (ul2Var != null) {
            ul2Var.setPlaying(hashSet.isEmpty());
        }
        w(true);
        y(true);
    }

    public final void y(boolean z) {
        long S;
        boolean c0;
        if (this.y == null || this.d == null) {
            return;
        }
        if (this.e == null && !i()) {
            this.y.t0(this.A0.isEmpty());
            this.y.r0(true);
            gt9 gt9Var = this.x;
            if (gt9Var != null && !gt9Var.D0) {
                gt9Var.D0 = true;
                gt9Var.E0.f(true, true);
                gt9Var.invalidate();
            }
            long S2 = this.y.S();
            if (!z || this.y.U() == -9223372036854775807L) {
                return;
            }
            float U = S2 / this.y.U();
            zbb zbbVar = this.d;
            if ((U < zbbVar.s0 || U > zbbVar.t0) && System.currentTimeMillis() - this.K > 500) {
                this.K = System.currentTimeMillis();
                this.y.p0(-this.d.r0, false);
                return;
            }
            return;
        }
        if (i()) {
            S = this.F.getPositionWithOffset();
            c0 = this.F.r0;
        } else {
            S = this.e.S();
            c0 = this.e.c0();
        }
        zbb zbbVar2 = this.d;
        float f = zbbVar2.t0;
        float f2 = zbbVar2.s0;
        float f3 = zbbVar2.q0;
        long j = (long) ((f - f2) * f3);
        long j2 = zbbVar2.r0;
        boolean z2 = S >= j2 && S <= j + j2;
        boolean z3 = c0 && z2;
        long j3 = (S - j2) + ((long) (f2 * f3));
        gt9 gt9Var2 = this.x;
        if (gt9Var2 != null && gt9Var2.D0 != z2) {
            gt9Var2.D0 = z2;
            gt9Var2.invalidate();
        }
        if (this.y.c0() != z3) {
            this.y.t0(z3);
            this.y.p0(j3, false);
        } else if (z) {
            if (Math.abs(this.y.S() - j3) > (i() ? lq7.W4 : lq7.E1)) {
                this.y.p0(j3, false);
            }
        }
    }
}
