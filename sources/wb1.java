// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.camera.Size;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class wb1 extends e {
    public boolean E;
    public l1b F;
    public float G;
    public final PointF[] H;
    public final PointF[] I;
    public final PointF[] J;
    public final PointF[] K;
    public final RectF L;
    public final RectF M;
    public long N;
    public vb1 O;
    public boolean P;
    public long Q;
    public int R;
    public int S;
    public String T;
    public final byte U;
    public boolean V;
    public wh8 W;
    public jg0 X;
    public final byte Y;
    public ValueAnimator Z;
    public zd3 a;
    public float a0;
    public ub1 b;
    public float b0;
    public TextView c;
    public l1b c0;
    public CameraView d;
    public float d0;
    public final HandlerThread e;
    public RectF e0;
    public Handler f;
    public final p1 f0;
    public float g0;
    public TextView h;
    public long h0;
    public final Paint n;
    public final Paint r;
    private Path s;
    public ImageView w;
    public AnimatorSet x;
    public float y;

    /* JADX WARN: Multi-variable type inference failed */
    public wb1(int i) {
        super(null);
        this.e = new HandlerThread("ScanCamera");
        this.n = new Paint();
        this.r = new Paint(1);
        this.s = new Path();
        this.y = 0.5f;
        this.E = false;
        this.F = null;
        this.G = 0.0f;
        this.H = new PointF[4];
        this.I = new PointF[4];
        this.J = new PointF[4];
        this.K = new PointF[4];
        for (int i2 = 0; i2 < 4; i2++) {
            this.H[i2] = new PointF(-1.0f, -1.0f);
            this.I[i2] = new PointF(-1.0f, -1.0f);
            this.J[i2] = new PointF(-1.0f, -1.0f);
            this.K[i2] = new PointF(-1.0f, -1.0f);
        }
        this.L = new RectF();
        this.M = new RectF();
        this.N = 0L;
        this.R = 0;
        this.S = 0;
        this.V = false;
        this.W = null;
        this.X = null;
        this.a0 = 0.0f;
        this.b0 = 0.0f;
        this.d0 = 0.0f;
        this.f0 = new p1(this, (byte) 12);
        this.g0 = 0.0f;
        this.h0 = 0L;
        this.Y = i;
        if (f0()) {
            Utilities.e.b(new ob1(this, (byte) 7));
        }
        int o = hqa.o();
        if (o == 0) {
            this.U = (byte) 8;
        } else if (o != 1) {
            this.U = (byte) 40;
        } else {
            this.U = (byte) 24;
        }
    }

    public static Bitmap e0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.set(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        colorMatrix2.preConcat(colorMatrix);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static Bitmap g0(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 85.0f, 85.0f, 85.0f, 0.0f, -22950.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public static void i0(RectF rectF, PointF[] pointFArr) {
        pointFArr[0].set(rectF.left, rectF.top);
        pointFArr[1].set(rectF.right, rectF.top);
        pointFArr[2].set(rectF.right, rectF.bottom);
        pointFArr[3].set(rectF.left, rectF.bottom);
    }

    public static sb1 j0(Activity activity, int i, vb1 vb1Var) {
        if (activity == null) {
            return null;
        }
        sb1 sb1Var = new sb1(activity, new tr5[]{new ActionBarLayout(activity, false)}, i, vb1Var);
        sb1Var.w0(false);
        bm.m3(sb1Var, false);
        bm.s3(sb1Var, -16777216, false, null);
        sb1Var.w0(false);
        sb1Var.getWindow().addFlags(512);
        sb1Var.show();
        return sb1Var;
    }

    public static PointF[] k0(Point[] pointArr, int i, int i2) {
        PointF[] pointFArr = new PointF[pointArr.length];
        for (int i3 = 0; i3 < pointArr.length; i3++) {
            Point point = pointArr[i3];
            pointFArr[i3] = new PointF(point.x / i, point.y / i2);
        }
        return pointFArr;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.E;
        a aVar = this.actionBar;
        byte b = this.Y;
        i48 i48Var = null;
        if (z) {
            aVar.K(-1, false);
            this.actionBar.J(-1, false);
            this.actionBar.setTitleColor(-1);
        } else if (b == 0) {
            r1c.l(aVar, 1, p0c.t6, null);
            r1c.l(this.actionBar, 3, p0c.o8, null);
            r1c.l(this.actionBar, 5, p0c.u8, null);
        } else {
            aVar.K(p0c.v0(null, p0c.t6, false), false);
            this.actionBar.J(p0c.v0(null, p0c.o8, false), false);
            this.actionBar.setTitleColor(p0c.v0(null, p0c.u8, false));
        }
        this.actionBar.setCastShadows(false);
        if (!bm.S1() && !f0()) {
            a aVar2 = this.actionBar;
            if (aVar2.J && aVar2.w == null) {
                View view = new View(aVar2.getContext());
                aVar2.w = view;
                r1c.h(p0c.r8, aVar2.K0, view);
                aVar2.addView(aVar2.w);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.w.getLayoutParams();
                layoutParams.height = aVar2.getStatusBarInset();
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                aVar2.w.setLayoutParams(layoutParams);
            }
        }
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 18));
        this.n.setColor(2130706432);
        Paint paint = this.r;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        tb1 tb1Var = new tb1(this, context);
        tb1Var.setOnTouchListener(new s8((byte) 20));
        this.fragmentView = tb1Var;
        if (f0()) {
            this.fragmentView.postDelayed(new ob1(this, (byte) 6), 450L);
        } else {
            d0();
        }
        a aVar3 = this.actionBar;
        if (b == 0) {
            int i = p0c.X5;
            r1c.h(i, null, aVar3);
            r1c.h(i, null, this.fragmentView);
        } else {
            aVar3.setBackgroundDrawable(null);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setTitleColor(-1);
            this.actionBar.K(-1, false);
            this.actionBar.J(587202559, false);
            tb1Var.setBackgroundColor(-16777216);
            tb1Var.addView(this.actionBar);
        }
        if (b == 2 || b == 3) {
            this.actionBar.setTitle(wi6.M0(2131753871, null));
        }
        Paint paint2 = new Paint(1);
        paint2.setPathEffect(kd6.c());
        paint2.setColor(fp2.p(-1, 40));
        ub1 ub1Var = new ub1(context, paint2);
        this.b = ub1Var;
        ub1Var.setGravity(1);
        this.b.setTextSize(1, 24.0f);
        tb1Var.addView(this.b);
        TextView textView = new TextView(context);
        this.c = textView;
        if (b == 3) {
            textView.setTextColor(p0c.v0(null, p0c.x6, false));
        } else {
            r1c.X(textView, p0c.x6, null);
        }
        this.c.setGravity(1);
        this.c.setTextSize(1, 16.0f);
        tb1Var.addView(this.c);
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextColor(-1);
        this.h.setGravity(81);
        this.h.setAlpha(0.0f);
        if (b == 0) {
            this.b.setText(wi6.M0(2131747063, null));
            this.c.setText(wi6.M0(2131747062, null));
            r1c.X(this.b, p0c.A6, null);
            this.h.setTypeface(Typeface.MONOSPACE);
        } else {
            if (b == 1 || b == 3) {
                this.b.setText(wi6.M0(2131753871, null));
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131753874, null));
                String[] strArr = {wi6.M0(2131753879, null), wi6.M0(2131753869, null)};
                int i2 = 0;
                for (int i3 = 2; i2 < i3; i3 = 2) {
                    String spannableStringBuilder2 = spannableStringBuilder.toString();
                    int indexOf = spannableStringBuilder2.indexOf(42);
                    int i4 = indexOf + 1;
                    int indexOf2 = spannableStringBuilder2.indexOf(42, i4);
                    if (indexOf == -1 || indexOf2 == -1 || indexOf == indexOf2) {
                        break;
                    }
                    this.b.setMovementMethod(new xl((byte) 0));
                    spannableStringBuilder.replace(indexOf2, indexOf2 + 1, (CharSequence) " ");
                    spannableStringBuilder.replace(indexOf, i4, (CharSequence) " ");
                    spannableStringBuilder.setSpan(new clc(strArr[i2], 0), i4, indexOf2, 33);
                    spannableStringBuilder.setSpan(new vkc(bm.o()), i4, indexOf2, 33);
                    i2++;
                }
                this.b.setLinkTextColor(-1);
                this.b.setTextSize(1, 16.0f);
                this.b.setLineSpacing(bm.M(2.0f), 1.0f);
                this.b.setPadding(0, 0, 0, 0);
                this.b.setText(spannableStringBuilder);
            }
            this.b.setTextColor(-1);
            if (b == 3) {
                this.c.setTextColor(-1711276033);
            }
            this.h.setTextSize(1, 16.0f);
            this.h.setPadding(bm.M(10.0f), 0, bm.M(10.0f), bm.M(10.0f));
            i48Var = null;
            this.h.setText(wi6.M0(2131753873, null));
            tb1Var.addView(this.h);
            ImageView imageView = new ImageView(context);
            this.w = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            this.w.setImageResource(R.drawable.qr_flashlight);
            this.w.setBackgroundDrawable(p0c.I(bm.M(60.0f), 587202559));
            tb1Var.addView(this.w);
            this.w.setOnClickListener(new u81(this, (byte) 3));
        }
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            i48Var = ((LaunchActivity) parentActivity).x1;
        }
        if (i48Var != null && this.a == null) {
            zd3 zd3Var = new zd3(i48Var);
            i48Var.b.add(zd3Var);
            i48Var.a();
            this.a = zd3Var;
        }
        this.fragmentView.setKeepScreenOn(true);
        return this.fragmentView;
    }

    public final void d0() {
        TextView textView;
        if (this.fragmentView == null || !CameraView.isCameraAllowed()) {
            return;
        }
        CameraController.getInstance().initCamera(null);
        CameraView cameraView = new CameraView(this.fragmentView.getContext(), false);
        this.d = cameraView;
        cameraView.setUseMaxPreview(true);
        this.d.setOptimizeForBarcode(true);
        this.d.setDelegate(new mh0(this, (byte) 27));
        ((ViewGroup) this.fragmentView).addView(this.d, 0, n6f.c(-1.0f, -1));
        if (this.Y != 0 || (textView = this.h) == null) {
            return;
        }
        this.d.addView(textView);
    }

    public final boolean f0() {
        byte b = this.Y;
        return b == 1 || b == 2 || b == 3;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if (f0()) {
            return arrayList;
        }
        arrayList.add(new t1c(this.b, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(this.c, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x6));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x001c, code lost:
    
        if (r6 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0022, code lost:
    
        if (r6 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0025, code lost:
    
        if (r5 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x002d, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.b) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0035, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.c) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x003d, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.e) != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0041, code lost:
    
        if (r5.k == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0045, code lost:
    
        if (r5.h != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0049, code lost:
    
        if (r5.o == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x004d, code lost:
    
        if (r5.n == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x004f, code lost:
    
        r15.P = true;
        org.telegram.messenger.camera.CameraController.getInstance().stopPreview(r15.d.getCameraSession());
        bm.g3(new f41(r15, r5, 12));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0024, code lost:
    
        r5 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(Bitmap bitmap) {
        wp7 wp7Var;
        p1 p1Var = this.f0;
        if (this.d != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                Size previewSize = this.d.getPreviewSize();
                wp7 wp7Var2 = null;
                byte b = this.Y;
                if (b == 0) {
                    try {
                        wp7Var = MrzRecognizer.j(bitmap);
                    } catch (Exception unused) {
                    }
                } else {
                    int min = (int) (Math.min(previewSize.getWidth(), previewSize.getHeight()) / 1.5f);
                    b57 l0 = l0(previewSize, (previewSize.getWidth() - min) / 2, (previewSize.getHeight() - min) / 2, min, bitmap);
                    boolean z = this.P;
                    if (z) {
                        this.S++;
                    }
                    if (l0 != null) {
                        this.R = 0;
                        String str = (String) l0.b;
                        this.T = str;
                        if (!z) {
                            this.P = true;
                            this.V = this.O.J(str, new ob1(this, (byte) 0));
                            this.Q = SystemClock.elapsedRealtime();
                            bm.g3(new ob1(this, (byte) 1));
                        }
                        bm.g3(new f41(this, l0, (byte) 10));
                    } else if (z) {
                        int i = this.R + 1;
                        this.R = i;
                        if (i > 4 && !this.V) {
                            this.P = false;
                            this.S = 0;
                            this.T = null;
                            bm.g3(new ob1(this, (byte) 1));
                            bm.h3(p1Var, 500L);
                            return;
                        }
                    }
                    if (((this.S == 0 && l0 != null && ((RectF) l0.c) == null && !this.V) || (SystemClock.elapsedRealtime() - this.Q > 1000 && !this.V)) && this.T != null) {
                        CameraView cameraView = this.d;
                        if (cameraView != null && cameraView.getCameraSession() != null && b != 3) {
                            CameraController.getInstance().stopPreview(this.d.getCameraSession());
                        }
                        bm.g3(new f41(this, this.T, (byte) 11));
                        if (b == 3) {
                            bm.g3(new ob1(this, (byte) 2));
                        }
                    } else if (this.P) {
                        this.f.postDelayed(new ob1(this, (byte) 3), Math.max(16L, (1000 / this.U) - ((long) this.g0)));
                    }
                }
            } catch (Throwable unused2) {
                bm.g3(new ob1(this, (byte) 8));
            }
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            float f = this.g0;
            long j = this.h0;
            float f2 = (f * j) + elapsedRealtime2;
            long j2 = j + 1;
            this.h0 = j2;
            this.g0 = f2 / j2;
            this.h0 = Math.max(j2, 30L);
            if (this.P) {
                return;
            }
            bm.h3(p1Var, 500L);
            return;
        }
        return;
        wp7Var = MrzRecognizer.i(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r3v25, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.graphics.PointF[]] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final b57 l0(Size size, int i, int i2, int i3, Bitmap bitmap) {
        b57 b57Var;
        b57 b57Var2;
        int i4;
        int i5;
        vp6 vp6Var;
        ?? r3;
        ?? r2;
        ue3 ue3Var;
        b57 b57Var3 = null;
        try {
            RectF rectF = new RectF();
            jg0 jg0Var = this.X;
            float f = Float.MIN_VALUE;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            try {
                if (jg0Var == null || !jg0Var.b.k()) {
                    b57Var2 = null;
                    if (this.W != null) {
                        if (bitmap != null) {
                            int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
                            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                            vp6Var = new xc9(bitmap.getWidth(), bitmap.getHeight(), iArr);
                            i4 = bitmap.getWidth();
                            i5 = bitmap.getHeight();
                        } else {
                            rp8 rp8Var = new rp8(size.getWidth(), size.getHeight(), i, i2, i3, i3);
                            i4 = size.getWidth();
                            i5 = size.getHeight();
                            vp6Var = rp8Var;
                        }
                        on9 n0 = this.W.n0(new vj2((Object) new b57(vp6Var), (byte) 9));
                        ep9[] ep9VarArr = (ep9[]) n0.c;
                        String str = (String) n0.b;
                        if (ep9VarArr.length == 0) {
                            r3 = null;
                            rectF = null;
                        } else {
                            float f3 = Float.MIN_VALUE;
                            float f4 = Float.MAX_VALUE;
                            for (ep9 ep9Var : ep9VarArr) {
                                float f5 = ep9Var.a;
                                float f6 = ep9Var.b;
                                f2 = Math.min(f2, f5);
                                f = Math.max(f, ep9Var.a);
                                f4 = Math.min(f4, f6);
                                f3 = Math.max(f3, f6);
                            }
                            rectF.set(f2, f4, f, f3);
                            if (ep9VarArr.length == 4) {
                                r3 = new PointF[4];
                                for (int i7 = 0; i7 < 4; i7++) {
                                    ep9 ep9Var2 = ep9VarArr[i7];
                                    r3[i7] = new PointF(ep9Var2.a / i4, ep9Var2.b / i5);
                                }
                            } else {
                                r3 = null;
                            }
                        }
                        r2 = str;
                    } else {
                        i4 = 1;
                        i5 = 1;
                        b57 b57Var4 = b57Var2;
                        r3 = b57Var4;
                        r2 = b57Var4;
                    }
                } else {
                    if (bitmap != null) {
                        ue3Var = new ue3((byte) 5);
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        ue3Var.d = bitmap;
                        ae0 ae0Var = (ae0) ue3Var.b;
                        ae0Var.a = width;
                        ae0Var.b = height;
                        i4 = bitmap.getWidth();
                        i5 = bitmap.getHeight();
                    } else {
                        ue3Var = new ue3((byte) 5);
                        ByteBuffer wrap = ByteBuffer.wrap(null);
                        int width2 = size.getWidth();
                        int height2 = size.getHeight();
                        if (wrap == null) {
                            throw new IllegalArgumentException("Null image data supplied.");
                        }
                        if (wrap.capacity() < width2 * height2) {
                            throw new IllegalArgumentException("Invalid image data size.");
                        }
                        ue3Var.c = wrap;
                        ae0 ae0Var2 = (ae0) ue3Var.b;
                        ae0Var2.a = width2;
                        ae0Var2.b = height2;
                        i4 = size.getWidth();
                        i5 = size.getWidth();
                    }
                    SparseArray h = this.X.h(ue3Var);
                    if (h.size() > 0) {
                        ig0 ig0Var = (ig0) h.valueAt(0);
                        String str2 = ig0Var.b;
                        Point[] pointArr = ig0Var.e;
                        r3 = k0(pointArr, i4, i5);
                        if (pointArr.length == 0) {
                            rectF = null;
                            b57Var2 = null;
                            r2 = str2;
                        } else {
                            int length = pointArr.length;
                            float f7 = Float.MIN_VALUE;
                            float f8 = Float.MAX_VALUE;
                            while (i6 < length) {
                                Point point = pointArr[i6];
                                b57 b57Var5 = b57Var3;
                                f2 = Math.min(f2, point.x);
                                f = Math.max(f, point.x);
                                f8 = Math.min(f8, point.y);
                                f7 = Math.max(f7, point.y);
                                i6++;
                                b57Var3 = b57Var5;
                            }
                            b57Var2 = b57Var3;
                            rectF.set(f2, f8, f, f7);
                            r2 = str2;
                        }
                    } else {
                        b57Var2 = null;
                        if (bitmap != null) {
                            Bitmap e0 = e0(bitmap);
                            bitmap.recycle();
                            ue3 ue3Var2 = new ue3((byte) 5);
                            int width3 = e0.getWidth();
                            int height3 = e0.getHeight();
                            ue3Var2.d = e0;
                            ae0 ae0Var3 = (ae0) ue3Var2.b;
                            ae0Var3.a = width3;
                            ae0Var3.b = height3;
                            i4 = e0.getWidth();
                            i5 = e0.getHeight();
                            SparseArray h2 = this.X.h(ue3Var2);
                            if (h2.size() > 0) {
                                ig0 ig0Var2 = (ig0) h2.valueAt(0);
                                String str3 = ig0Var2.b;
                                Point[] pointArr2 = ig0Var2.e;
                                r3 = k0(pointArr2, i4, i5);
                                if (pointArr2.length == 0) {
                                    rectF = null;
                                    r2 = str3;
                                } else {
                                    int length2 = pointArr2.length;
                                    float f9 = Float.MIN_VALUE;
                                    float f10 = Float.MAX_VALUE;
                                    while (i6 < length2) {
                                        Point point2 = pointArr2[i6];
                                        f2 = Math.min(f2, point2.x);
                                        f = Math.max(f, point2.x);
                                        f10 = Math.min(f10, point2.y);
                                        f9 = Math.max(f9, point2.y);
                                        i6++;
                                    }
                                    rectF.set(f2, f10, f, f9);
                                    r2 = str3;
                                }
                            } else {
                                Bitmap g0 = g0(e0);
                                e0.recycle();
                                ue3 ue3Var3 = new ue3((byte) 5);
                                int width4 = g0.getWidth();
                                int height4 = g0.getHeight();
                                ue3Var3.d = g0;
                                ae0 ae0Var4 = (ae0) ue3Var3.b;
                                ae0Var4.a = width4;
                                ae0Var4.b = height4;
                                int width5 = e0.getWidth();
                                int height5 = e0.getHeight();
                                SparseArray h3 = this.X.h(ue3Var3);
                                if (h3.size() > 0) {
                                    ig0 ig0Var3 = (ig0) h3.valueAt(0);
                                    String str4 = ig0Var3.b;
                                    Point[] pointArr3 = ig0Var3.e;
                                    PointF[] k0 = k0(pointArr3, width5, height5);
                                    if (pointArr3.length == 0) {
                                        rectF = null;
                                    } else {
                                        int length3 = pointArr3.length;
                                        float f11 = Float.MIN_VALUE;
                                        float f12 = Float.MAX_VALUE;
                                        while (i6 < length3) {
                                            Point point3 = pointArr3[i6];
                                            f2 = Math.min(f2, point3.x);
                                            f = Math.max(f, point3.x);
                                            f12 = Math.min(f12, point3.y);
                                            f11 = Math.max(f11, point3.y);
                                            i6++;
                                        }
                                        rectF.set(f2, f12, f, f11);
                                    }
                                    r3 = k0;
                                    i5 = height5;
                                    r2 = str4;
                                    i4 = width5;
                                } else {
                                    i4 = width5;
                                    i5 = height5;
                                }
                            }
                        }
                        b57 b57Var42 = b57Var2;
                        r3 = b57Var42;
                        r2 = b57Var42;
                    }
                }
                if (TextUtils.isEmpty(r2)) {
                    bm.g3(new ob1(this, (byte) 8));
                    return b57Var2;
                }
                if (this.Y == 2 && !r2.startsWith("tg://login?token=")) {
                    bm.g3(new ob1(this, (byte) 8));
                    return b57Var2;
                }
                b57 b57Var6 = new b57((byte) 13);
                if (rectF != null) {
                    float M = bm.M(25.0f);
                    float M2 = bm.M(15.0f);
                    rectF.set(rectF.left - M, rectF.top - M2, rectF.right + M, rectF.bottom + M2);
                    float f13 = i4;
                    float f14 = i5;
                    rectF.set(rectF.left / f13, rectF.top / f14, rectF.right / f13, rectF.bottom / f14);
                }
                b57Var6.d = r3;
                b57Var6.c = rectF;
                b57Var6.b = r2;
                return b57Var6;
            } catch (Throwable unused) {
                bm.g3(new ob1(this, (byte) 8));
                return b57Var;
            }
        } catch (Throwable unused2) {
            b57Var = b57Var3;
        }
    }

    public final void m0() {
        if (this.e0 == null) {
            this.e0 = new RectF();
        }
        int width = this.fragmentView.getWidth();
        int min = (int) (Math.min(width, r1) / 1.5f);
        float f = width;
        float height = this.fragmentView.getHeight();
        this.e0.set(((width - min) / 2.0f) / f, ((r1 - min) / 2.0f) / height, ((width + min) / 2.0f) / f, ((r1 + min) / 2.0f) / height);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 != -1 || i != 11 || intent == null || intent.getData() == null) {
            return;
        }
        try {
            Point f1 = bm.f1();
            b57 l0 = l0(null, 0, 0, 0, fu5.H(null, intent.getData(), f1.x, f1.y, true));
            if (l0 != null) {
                vb1 vb1Var = this.O;
                if (vb1Var != null) {
                    vb1Var.x((String) l0.b);
                }
                finishFragment();
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        CameraView cameraView = this.d;
        if (cameraView != null) {
            cameraView.destroy(false, null);
            this.d = null;
        }
        this.e.quitSafely();
        zd3 zd3Var = this.a;
        if (zd3Var != null) {
            i48 i48Var = (i48) zd3Var.a;
            if (i48Var.b.remove(zd3Var)) {
                i48Var.a();
            }
            this.a = null;
        }
        jg0 jg0Var = this.X;
        if (jg0Var != null) {
            jg0Var.d();
        }
    }
}
