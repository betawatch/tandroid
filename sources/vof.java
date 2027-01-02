// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.view.View;
import j$.util.Comparator$-CC;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class vof extends View implements fq7 {
    public String H;
    public int I;
    public final TextPaint J;
    public BitmapShader K;
    public final RectF L;
    public final Paint M;
    public final Paint N;
    public final RectF O;
    public final Matrix P;
    public final sc8 Q;
    public af8 R;
    public double S;
    public boolean T;
    public final ImageReceiver U;
    public int V;
    public int W;
    public boolean a;
    public int a0;
    public tn b;
    public int b0;
    public long c;
    private final Path c0;
    public Uri d;
    public long d0;
    public Runnable e;
    public long e0;
    public tof f;
    public int f0;
    public int g0;
    public float h;
    public ArrayList h0;
    public dsb i0;
    public String j0;
    public int k0;
    public int n;
    public int r;
    public boolean s;
    public Bitmap w;
    public Bitmap x;
    public final Drawable y;

    public vof(Context context, sc8 sc8Var) {
        super(context);
        this.n = -1;
        TextPaint textPaint = new TextPaint(1);
        this.J = textPaint;
        this.L = new RectF();
        this.M = new Paint(2);
        this.N = new Paint(2);
        this.O = new RectF();
        this.P = new Matrix();
        this.c0 = new Path();
        this.k0 = -1;
        setVisibility(4);
        this.y = context.getResources().getDrawable(R.drawable.videopreview);
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setColor(-1);
        this.Q = sc8Var;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.U = imageReceiver;
        imageReceiver.n0(this);
        imageReceiver.k1 = new d4b(this, (byte) 29);
    }

    public final void a() {
        if (this.e != null) {
            Utilities.e.a(this.e);
            this.e = null;
        }
        if (this.f != null) {
            Utilities.e.a(this.f);
            this.f = null;
        }
        tn tnVar = this.b;
        if (tnVar != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = tnVar.w0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(true);
            }
            if (tnVar.h0 != null) {
                tnVar.h0.h();
            }
        }
        Utilities.e.b(new t9f(this, (byte) 29));
        setVisibility(4);
        this.x = null;
        this.K = null;
        invalidate();
        this.n = -1;
        this.d = null;
        this.s = false;
        this.a = false;
        if (this.d0 != 0) {
            this.d0 = 0L;
            this.j0 = null;
            this.i0 = null;
            this.h0 = null;
            b(-1);
        }
    }

    public final void b(int i) {
        int i2 = this.k0;
        if (i2 == i) {
            return;
        }
        int i3 = jq7.b2;
        int i4 = jq7.a2;
        if (i == -1) {
            jq7.f(i2).n(this, i4);
            jq7.f(this.k0).n(this, i3);
        } else {
            jq7.f(i).b(this, i4);
            jq7.f(i).b(this, i3);
        }
        this.k0 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(n57 n57Var, aof aofVar) {
        dsb dsbVar;
        long j;
        if (aofVar == null) {
            return;
        }
        if (aofVar.Y() > 0) {
            znf znfVar = null;
            for (int i = 0; i < aofVar.Y(); i++) {
                ArrayList arrayList = aofVar.Z(i).d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    znf znfVar2 = (znf) obj;
                    if (znfVar == null || ((!znfVar.b() && znfVar2.b()) || (znfVar.b() == znfVar2.b() && znfVar2.i * znfVar2.j < znfVar.i * znfVar.j))) {
                        znfVar = znfVar2;
                    }
                }
            }
            if (znfVar != null && !znfVar.b()) {
                int T = aofVar.T();
                xnf Z = (T < 0 || T >= aofVar.Y()) ? null : aofVar.Z(T);
                if (Z != null) {
                    znfVar = Z.a();
                }
            }
            if (znfVar != null) {
                if (!znfVar.b()) {
                    a();
                    return;
                }
                znfVar.b();
                if (!znfVar.d.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = znfVar.d;
                    kp3 kp3Var = Utilities.e;
                    gmf gmfVar = new gmf((me8) this, znfVar, n57Var, (byte) 4);
                    this.e = gmfVar;
                    kp3Var.b(gmfVar);
                }
            }
        } else {
            Uri uri = aofVar.J;
            if (uri != null) {
                "file".equalsIgnoreCase(uri.getScheme());
                if (!uri.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = uri;
                    kp3 kp3Var2 = Utilities.e;
                    gmf gmfVar2 = new gmf((me8) this, uri, n57Var, (byte) 3);
                    this.e = gmfVar2;
                    kp3Var2.b(gmfVar2);
                }
            }
        }
        fec r1 = n57.r1(n57Var);
        if (r1 != null) {
            dsb dsbVar2 = r1.document;
            if (dsbVar2 == null || !"application/x-tgstoryboardmap".equalsIgnoreCase(dsbVar2.mime_type)) {
                ArrayList<dsb> arrayList2 = r1.alt_documents;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    dsb dsbVar3 = arrayList2.get(i3);
                    i3++;
                    dsb dsbVar4 = dsbVar3;
                    if ("application/x-tgstoryboardmap".equalsIgnoreCase(dsbVar4.mime_type)) {
                        dsbVar = dsbVar4;
                        break;
                    }
                }
            } else {
                dsbVar = r1.document;
            }
            j = dsbVar != null ? 0L : dsbVar.id;
            if (this.d0 == j) {
                this.d0 = j;
                this.h0 = null;
                if (dsbVar == null) {
                    this.j0 = null;
                    this.i0 = null;
                    b(-1);
                    this.h0 = null;
                    return;
                }
                sc4.I(n57Var.K1);
                File L = sc4.L(dsbVar);
                if (L == null || !L.exists()) {
                    this.j0 = sc4.t(null, dsbVar);
                    this.i0 = dsbVar;
                    b(n57Var.K1);
                    sc4.I(n57Var.K1).a0(dsbVar, n57Var, 2, 0);
                    return;
                }
                this.j0 = null;
                this.i0 = null;
                b(-1);
                d(L);
                return;
            }
            return;
        }
        dsbVar = null;
        if (dsbVar != null) {
        }
        if (this.d0 == j) {
        }
    }

    public final void d(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            ArrayList arrayList = new ArrayList();
            long j = 0;
            int i = 0;
            int i2 = 0;
            while (true) {
                String readLine = randomAccessFile.readLine();
                if (readLine == null) {
                    Collections.sort(arrayList, Comparator$-CC.comparingDouble(new ms7((byte) 6)));
                    this.e0 = j;
                    this.f0 = i;
                    this.g0 = i2;
                    this.h0 = arrayList;
                    return;
                }
                if (readLine.startsWith("file=mtproto:")) {
                    j = Long.parseLong(readLine.substring(13));
                } else if (readLine.startsWith("frame_width=")) {
                    i = Integer.parseInt(readLine.substring(12));
                } else if (readLine.startsWith("frame_height=")) {
                    i2 = Integer.parseInt(readLine.substring(13));
                } else {
                    String[] split = readLine.split(",");
                    if (split.length == 3) {
                        arrayList.add(new uof(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Double.parseDouble(split[0])));
                    }
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
            this.h0 = null;
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.a2) {
            if (i == jq7.b2 && ((String) objArr[0]).equals(this.j0)) {
                this.j0 = null;
                this.i0 = null;
                b(-1);
                return;
            }
            return;
        }
        if (((String) objArr[0]).equals(this.j0)) {
            sc4.I(i2);
            File L = sc4.L(this.i0);
            if (L != null && L.exists()) {
                d(L);
            }
            this.j0 = null;
            this.i0 = null;
            b(-1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Runnable, tof] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(n57 n57Var, final float f, int i) {
        boolean z;
        dsb dsbVar;
        this.R = null;
        if (this.h0 != null) {
            long j = this.e0;
            fec r1 = n57.r1(n57Var);
            if (r1 != null) {
                dsbVar = r1.document;
                if (dsbVar == null || dsbVar.id != j) {
                    ArrayList<dsb> arrayList = r1.alt_documents;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        dsb dsbVar2 = arrayList.get(i2);
                        i2++;
                        dsb dsbVar3 = dsbVar2;
                        if (dsbVar3.id == j) {
                            dsbVar = dsbVar3;
                            break;
                        }
                    }
                }
                if (dsbVar == null) {
                    this.S = (this.c * f) / 1000.0d;
                    this.U.b0(vo5.b(dsbVar), null, null, null, n57Var, 0);
                    z = true;
                    this.T = z;
                    if (i != 0) {
                        this.r = i;
                        int i3 = ((int) (i * f)) / 5;
                        if (this.n == i3) {
                            return;
                        } else {
                            this.n = i3;
                        }
                    }
                    final long j2 = (long) (this.c * f);
                    this.H = pm.h0((int) (j2 / 1000), false, false);
                    this.I = (int) Math.ceil(this.J.measureText(r2));
                    invalidate();
                    if (this.f != null) {
                        Utilities.e.a(this.f);
                    }
                    if (z) {
                        tn tnVar = this.b;
                        if (tnVar != null) {
                            AnimatedFileDrawableStream animatedFileDrawableStream = tnVar.w0;
                            if (animatedFileDrawableStream != null) {
                                animatedFileDrawableStream.b(true);
                            }
                            if (tnVar.h0 != null) {
                                tnVar.h0.e();
                            }
                        }
                        kp3 kp3Var = Utilities.e;
                        ?? r3 = new Runnable() { // from class: tof
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4;
                                vof vofVar = vof.this;
                                RectF rectF = vofVar.L;
                                if (vofVar.b == null) {
                                    vofVar.h = f;
                                    return;
                                }
                                int max = Math.max(jq7.d3, pm.M(100.0f));
                                Bitmap q = vofVar.b.q(j2, false);
                                if (q != null) {
                                    int width = q.getWidth();
                                    int height = q.getHeight();
                                    if (width > height) {
                                        i4 = (int) (height / (width / max));
                                    } else {
                                        int i5 = (int) (width / (height / max));
                                        i4 = max;
                                        max = i5;
                                    }
                                    try {
                                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                        Bitmap a = py2.a(max, i4);
                                        rectF.set(0.0f, 0.0f, max, i4);
                                        Canvas canvas = new Canvas(a);
                                        canvas.drawBitmap(q, (Rect) null, rectF, vofVar.M);
                                        canvas.setBitmap(null);
                                        q = a;
                                    } catch (Throwable unused) {
                                        q = null;
                                    }
                                }
                                pm.h3(new mif(vofVar, q, (byte) 26));
                            }
                        };
                        this.f = r3;
                        kp3Var.b(r3);
                        return;
                    }
                    return;
                }
                this.U.e0(null);
            }
            dsbVar = null;
            if (dsbVar == null) {
            }
        } else {
            this.U.e0(null);
        }
        z = false;
        this.T = z;
        if (i != 0) {
        }
        final long j22 = (long) (this.c * f);
        this.H = pm.h0((int) (j22 / 1000), false, false);
        this.I = (int) Math.ceil(this.J.measureText(r2));
        invalidate();
        if (this.f != null) {
        }
        if (z) {
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.w;
        if (bitmap != null) {
            bitmap.recycle();
            this.w = null;
        }
        boolean z = this.T;
        TextPaint textPaint = this.J;
        Drawable drawable = this.y;
        if (z) {
            canvas.save();
            this.c0.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.c0.addRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.c0);
            canvas.scale(getWidth() / this.a0, getHeight() / this.b0);
            canvas.translate(-this.V, -this.W);
            ImageReceiver imageReceiver = this.U;
            imageReceiver.g0(0.0f, 0.0f, imageReceiver.p(), imageReceiver.n());
            imageReceiver.g(canvas);
            canvas.restore();
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            drawable.draw(canvas);
            canvas.drawText(this.H, (getMeasuredWidth() - this.I) / 2.0f, getMeasuredHeight() - pm.M(9.0f), textPaint);
            return;
        }
        if (this.x == null || this.K == null) {
            return;
        }
        Matrix matrix = this.P;
        matrix.reset();
        float measuredWidth = getMeasuredWidth() / this.x.getWidth();
        matrix.preScale(measuredWidth, measuredWidth);
        this.K.setLocalMatrix(matrix);
        float measuredWidth2 = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF2 = this.O;
        rectF2.set(0.0f, 0.0f, measuredWidth2, measuredHeight);
        canvas.drawRoundRect(rectF2, pm.M(6.0f), pm.M(6.0f), this.N);
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
        canvas.drawText(this.H, (getMeasuredWidth() - this.I) / 2.0f, getMeasuredHeight() - pm.M(9.0f), textPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotY(getMeasuredHeight());
    }
}
