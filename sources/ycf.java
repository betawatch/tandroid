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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class ycf extends View implements uv7 {
    public String H;
    public int I;
    public final TextPaint J;
    public BitmapShader K;
    public final RectF L;
    public final Paint M;
    public final Paint N;
    public final RectF O;
    public final Matrix P;
    public final oi8 Q;
    public xk8 R;
    public double S;
    public boolean T;
    public final ImageReceiver U;
    public int V;
    public int W;
    public boolean a;
    public int a0;
    public rn b;
    public int b0;
    public long c;
    private final Path c0;
    public Uri d;
    public long d0;
    public Runnable e;
    public long e0;
    public wcf f;
    public int f0;
    public int g0;
    public float h;
    public ArrayList h0;
    public TLRPC.Document i0;
    public String j0;
    public int k0;
    public int n;
    public int r;
    public boolean s;
    public Bitmap w;
    public Bitmap x;
    public final Drawable y;

    public ycf(Context context, oi8 oi8Var) {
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
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setColor(-1);
        this.Q = oi8Var;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.U = imageReceiver;
        imageReceiver.n0(this);
        imageReceiver.k1 = new uce(this, (byte) 23);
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
        rn rnVar = this.b;
        if (rnVar != null) {
            AnimatedFileDrawableStream animatedFileDrawableStream = rnVar.w0;
            if (animatedFileDrawableStream != null) {
                animatedFileDrawableStream.b(true);
            }
            if (rnVar.h0 != null) {
                rnVar.h0.h();
            }
        }
        Utilities.e.b(new dwe(this, (byte) 25));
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
        int i3 = yv7.b2;
        int i4 = yv7.a2;
        if (i == -1) {
            yv7.f(i2).n(this, i4);
            yv7.f(this.k0).n(this, i3);
        } else {
            yv7.f(i).b(this, i4);
            yv7.f(i).b(this, i3);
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
    public final void c(xa7 xa7Var, ccf ccfVar) {
        TLRPC.Document document;
        long j;
        if (ccfVar == null) {
            return;
        }
        byte b = 2;
        if (ccfVar.Y() > 0) {
            bcf bcfVar = null;
            for (int i = 0; i < ccfVar.Y(); i++) {
                ArrayList arrayList = ccfVar.Z(i).d;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    bcf bcfVar2 = (bcf) obj;
                    if (bcfVar == null || ((!bcfVar.b() && bcfVar2.b()) || (bcfVar.b() == bcfVar2.b() && bcfVar2.i * bcfVar2.j < bcfVar.i * bcfVar.j))) {
                        bcfVar = bcfVar2;
                    }
                }
            }
            if (bcfVar != null && !bcfVar.b()) {
                int T = ccfVar.T();
                zbf Z = (T < 0 || T >= ccfVar.Y()) ? null : ccfVar.Z(T);
                if (Z != null) {
                    bcfVar = Z.a();
                }
            }
            if (bcfVar != null) {
                if (!bcfVar.b()) {
                    a();
                    return;
                }
                bcfVar.b();
                if (!bcfVar.d.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = bcfVar.d;
                    is3 is3Var = Utilities.e;
                    ocf ocfVar = new ocf((jk8) this, bcfVar, xa7Var, b);
                    this.e = ocfVar;
                    is3Var.b(ocfVar);
                }
            }
        } else {
            Uri uri = ccfVar.J;
            if (uri != null) {
                "file".equalsIgnoreCase(uri.getScheme());
                if (!uri.equals(this.d)) {
                    if (this.a) {
                        a();
                    }
                    this.d = uri;
                    is3 is3Var2 = Utilities.e;
                    ocf ocfVar2 = new ocf((jk8) this, uri, xa7Var, (byte) 1);
                    this.e = ocfVar2;
                    is3Var2.b(ocfVar2);
                }
            }
        }
        TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
        if (r1 != null) {
            TLRPC.Document document2 = r1.document;
            if (document2 == null || !"application/x-tgstoryboardmap".equalsIgnoreCase(document2.mime_type)) {
                ArrayList<TLRPC.Document> arrayList2 = r1.alt_documents;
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
                document = r1.document;
            }
            j = document != null ? 0L : document.id;
            if (this.d0 == j) {
                this.d0 = j;
                this.h0 = null;
                if (document == null) {
                    this.j0 = null;
                    this.i0 = null;
                    b(-1);
                    this.h0 = null;
                    return;
                }
                og4.I(xa7Var.K1);
                File L = og4.L(document);
                if (L == null || !L.exists()) {
                    this.j0 = og4.t(null, document);
                    this.i0 = document;
                    b(xa7Var.K1);
                    og4.I(xa7Var.K1).a0(document, xa7Var, 2, 0);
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
        document = null;
        if (document != null) {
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
                    Collections.sort(arrayList, Comparator$-CC.comparingDouble(new by7((byte) 6)));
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
                        arrayList.add(new xcf(Integer.parseInt(split[1]), Integer.parseInt(split[2]), Double.parseDouble(split[0])));
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
            this.h0 = null;
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.a2) {
            if (i == yv7.b2 && ((String) objArr[0]).equals(this.j0)) {
                this.j0 = null;
                this.i0 = null;
                b(-1);
                return;
            }
            return;
        }
        if (((String) objArr[0]).equals(this.j0)) {
            og4.I(i2);
            File L = og4.L(this.i0);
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
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Runnable, wcf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(xa7 xa7Var, final float f, int i) {
        boolean z;
        TLRPC.Document document;
        this.R = null;
        if (this.h0 != null) {
            long j = this.e0;
            TLRPC.MessageMedia r1 = xa7.r1(xa7Var);
            if (r1 != null) {
                document = r1.document;
                if (document == null || document.id != j) {
                    ArrayList<TLRPC.Document> arrayList = r1.alt_documents;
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
                    this.S = (this.c * f) / 1000.0d;
                    this.U.b0(yt5.b(document), null, null, null, xa7Var, 0);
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
                    this.H = nm.h0((int) (j2 / 1000), false, false);
                    this.I = (int) Math.ceil(this.J.measureText(r2));
                    invalidate();
                    if (this.f != null) {
                        Utilities.e.a(this.f);
                    }
                    if (z) {
                        rn rnVar = this.b;
                        if (rnVar != null) {
                            AnimatedFileDrawableStream animatedFileDrawableStream = rnVar.w0;
                            if (animatedFileDrawableStream != null) {
                                animatedFileDrawableStream.b(true);
                            }
                            if (rnVar.h0 != null) {
                                rnVar.h0.e();
                            }
                        }
                        is3 is3Var = Utilities.e;
                        ?? r3 = new Runnable() { // from class: wcf
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i4;
                                ycf ycfVar = ycf.this;
                                RectF rectF = ycfVar.L;
                                if (ycfVar.b == null) {
                                    ycfVar.h = f;
                                    return;
                                }
                                int max = Math.max(yv7.d3, nm.M(100.0f));
                                Bitmap q = ycfVar.b.q(j2, false);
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
                                        Bitmap a = d13.a(max, i4);
                                        rectF.set(0.0f, 0.0f, max, i4);
                                        Canvas canvas = new Canvas(a);
                                        canvas.drawBitmap(q, (Rect) null, rectF, ycfVar.M);
                                        canvas.setBitmap(null);
                                        q = a;
                                    } catch (Throwable unused) {
                                        q = null;
                                    }
                                }
                                nm.h3(new g7f((Object) ycfVar, (Object) q, (byte) 19));
                            }
                        };
                        this.f = r3;
                        is3Var.b(r3);
                        return;
                    }
                    return;
                }
                this.U.e0(null);
            }
            document = null;
            if (document == null) {
            }
        } else {
            this.U.e0(null);
        }
        z = false;
        this.T = z;
        if (i != 0) {
        }
        final long j22 = (long) (this.c * f);
        this.H = nm.h0((int) (j22 / 1000), false, false);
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
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.c0.addRoundRect(rectF, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
            canvas.clipPath(this.c0);
            canvas.scale(getWidth() / this.a0, getHeight() / this.b0);
            canvas.translate(-this.V, -this.W);
            ImageReceiver imageReceiver = this.U;
            imageReceiver.g0(0.0f, 0.0f, imageReceiver.p(), imageReceiver.n());
            imageReceiver.g(canvas);
            canvas.restore();
            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            drawable.draw(canvas);
            canvas.drawText(this.H, (getMeasuredWidth() - this.I) / 2.0f, getMeasuredHeight() - nm.M(9.0f), textPaint);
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
        canvas.drawRoundRect(rectF2, nm.M(6.0f), nm.M(6.0f), this.N);
        drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
        canvas.drawText(this.H, (getMeasuredWidth() - this.I) / 2.0f, getMeasuredHeight() - nm.M(9.0f), textPaint);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setPivotY(getMeasuredHeight());
    }
}
