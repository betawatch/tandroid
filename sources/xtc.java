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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class xtc extends View implements tw7 {
    public String E;
    public int F;
    public final TextPaint G;
    public BitmapShader H;
    public final RectF I;
    public final Paint J;
    public final Paint K;
    public final RectF L;
    public final Matrix M;
    public final nk8 N;
    public ym8 O;
    public double P;
    public boolean Q;
    public final ImageReceiver R;
    public int S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public boolean a;
    public long a0;
    public fn b;
    public long b0;
    public long c;
    public int c0;
    public Uri d;
    public int d0;
    public Runnable e;
    public ArrayList e0;
    public vtc f;
    public TLRPC.Document f0;
    public String g0;
    public float h;
    public int h0;
    public int n;
    public int r;
    public boolean s;
    public Bitmap w;
    public Bitmap x;
    public final Drawable y;

    public xtc(Context context, nk8 nk8Var) {
        super(context);
        this.n = -1;
        TextPaint textPaint = new TextPaint(1);
        this.G = textPaint;
        this.I = new RectF();
        this.J = new Paint(2);
        this.K = new Paint(2);
        this.L = new RectF();
        this.M = new Matrix();
        this.W = new Path();
        this.h0 = -1;
        setVisibility(4);
        this.y = context.getResources().getDrawable(R.drawable.videopreview);
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setColor(-1);
        this.N = nk8Var;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.R = imageReceiver;
        imageReceiver.n0(this);
        imageReceiver.h1 = new ztb(this, (byte) 19);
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
        fn fnVar = this.b;
        if (fnVar != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = fnVar.t0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(true);
            }
            if (fnVar.e0 != null) {
                fnVar.e0.h();
            }
        }
        Utilities.e.b(new hsc(this, (byte) 7));
        setVisibility(4);
        this.x = null;
        this.H = null;
        invalidate();
        this.n = -1;
        this.d = null;
        this.s = false;
        this.a = false;
        if (this.a0 != 0) {
            this.a0 = 0L;
            this.g0 = null;
            this.f0 = null;
            this.e0 = null;
            b(-1);
        }
    }

    public final void b(int i) {
        int i2 = this.h0;
        if (i2 == i) {
            return;
        }
        int i3 = xw7.b2;
        int i4 = xw7.a2;
        if (i == -1) {
            xw7.f(i2).n(this, i4);
            xw7.f(this.h0).n(this, i3);
        } else {
            xw7.f(i).b(this, i4);
            xw7.f(i).b(this, i3);
        }
        this.h0 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(fc7 fc7Var, ctc ctcVar) {
        TLRPC.Document document;
        long j;
        if (ctcVar == null) {
            return;
        }
        byte b = 2;
        if (ctcVar.Y() > 0) {
            btc btcVar = null;
            for (int i = 0; i < ctcVar.Y(); i++) {
                ArrayList arrayList = ctcVar.Z(i).d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    btc btcVar2 = (btc) obj;
                    if (btcVar == null || ((!btcVar.b() && btcVar2.b()) || (btcVar.b() == btcVar2.b() && btcVar2.i * btcVar2.j < btcVar.i * btcVar.j))) {
                        btcVar = btcVar2;
                    }
                }
            }
            if (btcVar != null && !btcVar.b()) {
                int T = ctcVar.T();
                zsc Z = (T < 0 || T >= ctcVar.Y()) ? null : ctcVar.Z(T);
                if (Z != null) {
                    btcVar = Z.a();
                }
            }
            if (btcVar != null) {
                if (!btcVar.b()) {
                    a();
                    return;
                }
                btcVar.b();
                if (!btcVar.d.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = btcVar.d;
                    wr3 wr3Var = Utilities.e;
                    ptc ptcVar = new ptc((km8) this, btcVar, fc7Var, b);
                    this.e = ptcVar;
                    wr3Var.b(ptcVar);
                }
            }
        } else {
            Uri uri = ctcVar.G;
            if (uri != null) {
                "file".equalsIgnoreCase(uri.getScheme());
                if (!uri.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = uri;
                    wr3 wr3Var2 = Utilities.e;
                    ptc ptcVar2 = new ptc((km8) this, uri, fc7Var, (byte) 1);
                    this.e = ptcVar2;
                    wr3Var2.b(ptcVar2);
                }
            }
        }
        TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
        if (q1 != null) {
            TLRPC.Document document2 = q1.document;
            if (document2 == null || !"application/x-tgstoryboardmap".equalsIgnoreCase(document2.mime_type)) {
                ArrayList<TLRPC.Document> arrayList2 = q1.alt_documents;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    TLRPC.Document document3 = arrayList2.get(i3);
                    i3++;
                    TLRPC.Document document4 = document3;
                    if ("application/x-tgstoryboardmap".equalsIgnoreCase(document4.mime_type)) {
                        document = document4;
                        break;
                    }
                }
            } else {
                document = q1.document;
            }
            j = document != null ? 0L : document.id;
            if (this.a0 == j) {
                this.a0 = j;
                this.e0 = null;
                if (document == null) {
                    this.g0 = null;
                    this.f0 = null;
                    b(-1);
                    this.e0 = null;
                    return;
                }
                uf4.I(fc7Var.K1);
                File L = uf4.L(document);
                if (L == null || !L.exists()) {
                    this.g0 = uf4.t(null, document);
                    this.f0 = document;
                    b(fc7Var.K1);
                    uf4.I(fc7Var.K1).a0(document, fc7Var, 2, 0);
                    return;
                }
                this.g0 = null;
                this.f0 = null;
                b(-1);
                d(L);
                return;
            }
            return;
        }
        document = null;
        if (document != null) {
        }
        if (this.a0 == j) {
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
                    Collections.sort(arrayList, Comparator$-CC.comparingDouble(new zy7((byte) 6)));
                    this.b0 = j;
                    this.c0 = i;
                    this.d0 = i2;
                    this.e0 = arrayList;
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
                        arrayList.add(new wtc(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Double.parseDouble(split[0])));
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
            this.e0 = null;
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.a2) {
            if (i == xw7.b2 && ((String) objArr[0]).equals(this.g0)) {
                this.g0 = null;
                this.f0 = null;
                b(-1);
                return;
            }
            return;
        }
        if (((String) objArr[0]).equals(this.g0)) {
            uf4.I(i2);
            File L = uf4.L(this.f0);
            if (L != null && L.exists()) {
                d(L);
            }
            this.g0 = null;
            this.f0 = null;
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
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Runnable, vtc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(fc7 fc7Var, final float f, int i) {
        boolean z;
        TLRPC.Document document;
        this.O = null;
        if (this.e0 != null) {
            long j = this.b0;
            TLRPC.MessageMedia q1 = fc7.q1(fc7Var);
            if (q1 != null) {
                document = q1.document;
                if (document == null || document.id != j) {
                    ArrayList<TLRPC.Document> arrayList = q1.alt_documents;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.Document document2 = arrayList.get(i2);
                        i2++;
                        TLRPC.Document document3 = document2;
                        if (document3.id == j) {
                            document = document3;
                            break;
                        }
                    }
                }
                if (document == null) {
                    this.P = (this.c * f) / 1000.0d;
                    this.R.b0(gu5.b(document), null, null, null, fc7Var, 0);
                    z = true;
                    this.Q = z;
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
                    this.E = bm.h0((int) (j2 / 1000), false, false);
                    this.F = (int) Math.ceil(this.G.measureText(r2));
                    invalidate();
                    if (this.f != null) {
                        Utilities.e.a(this.f);
                    }
                    if (z) {
                        fn fnVar = this.b;
                        if (fnVar != null) {
                            AnimatedFileDrawableStream animatedFileDrawableStream = fnVar.t0;
                            if (animatedFileDrawableStream != null) {
                                animatedFileDrawableStream.b(true);
                            }
                            if (fnVar.e0 != null) {
                                fnVar.e0.e();
                            }
                        }
                        wr3 wr3Var = Utilities.e;
                        ?? r3 = new Runnable() { // from class: vtc
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4;
                                xtc xtcVar = xtc.this;
                                RectF rectF = xtcVar.I;
                                if (xtcVar.b == null) {
                                    xtcVar.h = f;
                                    return;
                                }
                                int max = Math.max(xw7.d3, bm.M(100.0f));
                                Bitmap q = xtcVar.b.q(j2, false);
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
                                        Bitmap a = wd1.a(max, i4);
                                        rectF.set(0.0f, 0.0f, max, i4);
                                        Canvas canvas = new Canvas(a);
                                        canvas.drawBitmap(q, (Rect) null, rectF, xtcVar.J);
                                        canvas.setBitmap(null);
                                        q = a;
                                    } catch (Throwable unused) {
                                        q = null;
                                    }
                                }
                                bm.g3(new dtc(xtcVar, q, (byte) 7));
                            }
                        };
                        this.f = r3;
                        wr3Var.b(r3);
                        return;
                    }
                    return;
                }
                this.R.e0(null);
            }
            document = null;
            if (document == null) {
            }
        } else {
            this.R.e0(null);
        }
        z = false;
        this.Q = z;
        if (i != 0) {
        }
        final long j22 = (long) (this.c * f);
        this.E = bm.h0((int) (j22 / 1000), false, false);
        this.F = (int) Math.ceil(this.G.measureText(r2));
        invalidate();
        if (this.f != null) {
        }
        if (z) {
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap = this.w;
        if (bitmap != null) {
            bitmap.recycle();
            this.w = null;
        }
        boolean z = this.Q;
        TextPaint textPaint = this.G;
        Drawable drawable = this.y;
        if (z) {
            canvas.save();
            this.W.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.W.addRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.W);
            canvas.scale(getWidth() / this.U, getHeight() / this.V);
            canvas.translate(-this.S, -this.T);
            ImageReceiver imageReceiver = this.R;
            imageReceiver.g0(0.0f, 0.0f, imageReceiver.p(), imageReceiver.n());
            imageReceiver.g(canvas);
            canvas.restore();
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            drawable.draw(canvas);
            canvas.drawText(this.E, (getMeasuredWidth() - this.F) / 2.0f, getMeasuredHeight() - bm.M(9.0f), textPaint);
            return;
        }
        if (this.x == null || this.H == null) {
            return;
        }
        Matrix matrix = this.M;
        matrix.reset();
        float measuredWidth = getMeasuredWidth() / this.x.getWidth();
        matrix.preScale(measuredWidth, measuredWidth);
        this.H.setLocalMatrix(matrix);
        float measuredWidth2 = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        RectF rectF2 = this.L;
        rectF2.set(0.0f, 0.0f, measuredWidth2, measuredHeight);
        canvas.drawRoundRect(rectF2, bm.M(6.0f), bm.M(6.0f), this.K);
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
        canvas.drawText(this.E, (getMeasuredWidth() - this.F) / 2.0f, getMeasuredHeight() - bm.M(9.0f), textPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotY(getMeasuredHeight());
    }
}
