// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xjc extends FrameLayout implements zx7, hq7 {
    public static final float[] V = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public sl2 I;
    public final vjc J;
    public final TextureView K;
    public final ht9 L;
    public final ge1 M;
    public float N;
    public final yya O;
    public final vsa P;
    public bi5 Q;
    public final ia R;
    public final TLRPC.Document S;
    public int T;
    public long U;
    public final dkb a;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public y1c r;
    public final int s;
    public final byte w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0186  */
    /* JADX WARN: Type inference failed for: r9v15, types: [android.graphics.Bitmap[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xjc(Context context, dkb dkbVar, int i, int i2, trb trbVar) {
        super(context);
        boolean[] zArr;
        byte b = 1;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = false;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        this.s = i;
        this.w = i2;
        this.a = dkbVar;
        paint.setColor(-16777216);
        paint2.setColor(fn2.f(0.5f, xrb.v0(xrb.Dk, trbVar), -16777216));
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = qu6.d0(i).E;
        String o0 = PremiumPreviewFragment.o0(i2);
        if (tL_help_premiumPromo != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= tL_help_premiumPromo.video_sections.size()) {
                    i3 = -1;
                    break;
                } else if (tL_help_premiumPromo.video_sections.get(i3).equals(o0)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                TLRPC.Document document = tL_help_premiumPromo.videos.get(i3);
                wjc wjcVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.L = new ht9(getResources(), lp5.B("b", document.thumbs.get(i4).bytes));
                        he1 he1Var = new he1();
                        he1Var.m = 4.0f;
                        he1Var.g = 3.5f;
                        he1Var.l = true;
                        dkb dkbVar2 = this.a;
                        he1Var.o = this;
                        this.M = new ge1(he1Var, dkbVar2);
                        wjcVar = new wjc(this, this.L, this.M);
                        wjcVar.x = true;
                    }
                }
                this.h = zc4.s(null, document);
                zArr = null;
                this.n.d0(null, null, wjcVar, null, tL_help_premiumPromo, 1);
                zc4.H(this.s).Y(document, tL_help_premiumPromo, 3, 0);
                this.S = document;
                Utilities.e.c(new sac(this, document, (byte) 26));
                if (i2 != 1) {
                    ia iaVar = new ia(b);
                    iaVar.c = new RectF();
                    ?? r9 = new Bitmap[16];
                    iaVar.d = r9;
                    iaVar.e = new Rect();
                    iaVar.h = new Paint();
                    this.R = iaVar;
                    iaVar.b = hl.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(hl.o1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(iaVar.b);
                    textPaint.setColor(fn2.o(xrb.w0(zArr, xrb.Qk, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = iaVar.b;
                        r9[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(r9[i5]).drawText(Character.toString((char) i6), r13 >> 1, iaVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == 3 || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    yya yyaVar = new yya(40);
                    this.O = yyaVar;
                    yyaVar.o = 3.0f;
                    yyaVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        yyaVar.r = (byte) 14;
                        yyaVar.s = (byte) 18;
                        yyaVar.t = (byte) 18;
                    } else {
                        yyaVar.r = (byte) 14;
                        yyaVar.s = (byte) 16;
                        yyaVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        yyaVar.G = true;
                    }
                    yyaVar.w = 0.98f;
                    yyaVar.v = 0.98f;
                    yyaVar.u = 0.98f;
                    yyaVar.o = 4.0f;
                    yyaVar.O = trbVar;
                    yyaVar.P = xrb.Qk;
                    yyaVar.c();
                } else if (i2 == 2) {
                    vsa vsaVar = new vsa();
                    this.P = vsaVar;
                    ArrayList arrayList = vsaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new usa(vsaVar));
                        }
                    }
                    int o = fn2.o(xrb.w0(zArr, xrb.Qk, false), 80);
                    if (vsaVar.g != o) {
                        vsaVar.g = o;
                        vsaVar.c.setColor(o);
                    }
                } else if (i2 == 13) {
                    bi5 bi5Var = new bi5();
                    this.Q = bi5Var;
                    ArrayList arrayList2 = bi5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new ai5(bi5Var));
                        }
                    }
                } else {
                    yya yyaVar2 = new yya(qia.o() == 2 ? 800 : qia.o() == 1 ? 400 : 100);
                    this.O = yyaVar2;
                    yyaVar2.O = trbVar;
                    yyaVar2.P = xrb.Qk;
                    yyaVar2.r = (byte) 4;
                    yyaVar2.w = 0.98f;
                    yyaVar2.v = 0.98f;
                    yyaVar2.u = 0.98f;
                    yyaVar2.G = true;
                    yyaVar2.o = 4.0f;
                    yyaVar2.H = true;
                    yyaVar2.J = true;
                    yyaVar2.L = false;
                    yyaVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.d = true;
                }
                vjc vjcVar = new vjc(this, context);
                this.J = vjcVar;
                vjcVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.K = textureView;
                vjcVar.addView(textureView);
                setWillNotDraw(false);
                addView(vjcVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.d = true;
        vjc vjcVar2 = new vjc(this, context);
        this.J = vjcVar2;
        vjcVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.K = textureView2;
        vjcVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(vjcVar2);
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || qia.x0) {
            File file2 = this.e;
            if (file2 == null || !file2.exists()) {
                this.f = 0.671f;
            } else {
                if ((lq7.e().p & 512) != 0) {
                    y1c y1cVar = this.r;
                    if (y1cVar != null) {
                        hl.r(y1cVar);
                    }
                    y1c y1cVar2 = new y1c(this, (byte) 22);
                    this.r = y1cVar2;
                    hl.e3(y1cVar2, 300L);
                    return;
                }
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(a.b, Uri.fromFile(this.e));
                    int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
                    int parseInt2 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
                    mediaMetadataRetriever.release();
                    this.f = parseInt / parseInt2;
                } catch (Exception unused) {
                    this.f = 0.671f;
                }
            }
            if (this.F) {
                b();
            }
        }
        this.r = null;
    }

    public final void b() {
        Uri uri;
        TLRPC.Document document = this.S;
        int i = this.s;
        if ((this.e != null || qia.x0) && this.I == null) {
            this.J.a(this.f, 0);
            sl2 sl2Var = new sl2(this, (byte) 1);
            this.I = sl2Var;
            TextureView textureView = this.K;
            sl2Var.with(textureView);
            File file = this.e;
            if (file == null || !file.exists()) {
                try {
                    StringBuilder sb = new StringBuilder("?account=");
                    sb.append(i);
                    sb.append("&id=");
                    sb.append(document.id);
                    sb.append("&hash=");
                    sb.append(document.access_hash);
                    sb.append("&dc=");
                    sb.append(document.dc_id);
                    sb.append("&size=");
                    sb.append(document.size);
                    sb.append("&mime=");
                    sb.append(URLEncoder.encode(document.mime_type, "UTF-8"));
                    sb.append("&rid=");
                    sb.append(zc4.H(i).G(qu6.d0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(zc4.C(document), "UTF-8"));
                    sb.append("&reference=");
                    byte[] bArr = document.file_reference;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    sb.append(Utilities.f(bArr));
                    uri = Uri.parse("tg://" + this.h + sb.toString());
                } catch (Exception unused) {
                    uri = null;
                }
            } else {
                uri = Uri.fromFile(this.e);
            }
            if (uri == null) {
                return;
            }
            this.I.preparePlayer(uri, false, 1.0f);
            if (!this.G) {
                this.n.x0();
                textureView.setAlpha(0.0f);
            }
            this.I.seekTo(this.U + 60);
            this.I.play();
        }
    }

    public final void c() {
        boolean z = this.x && this.y;
        if (this.E != z) {
            this.E = z;
            ImageReceiver imageReceiver = this.n;
            if (z) {
                imageReceiver.I();
            } else {
                imageReceiver.K();
            }
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.Y1) {
            String str = (String) objArr[0];
            String str2 = this.h;
            if (str2 == null || !str2.equals(str)) {
                return;
            }
            this.e = (File) objArr[1];
            a();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x006c, code lost:
    
        if (r5.length != (r3 + 1)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00c7, code lost:
    
        if (r5[0].length == (r2 + 1)) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e3  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        float f2;
        float f3;
        float f4;
        long j;
        long j2;
        int i2;
        int min;
        int max;
        int i3;
        int i4;
        ia iaVar;
        int i5;
        boolean z;
        RectF rectF;
        float M;
        ht9 ht9Var;
        ge1 ge1Var;
        ia iaVar2 = this.R;
        vsa vsaVar = this.P;
        int i6 = 1;
        int i7 = 0;
        yya yyaVar = this.O;
        if (yyaVar != null || vsaVar != null || this.Q != null || iaVar2 != null) {
            float f5 = 0.5f;
            if (this.H < 0.5f) {
                float f6 = 1.0f;
                f = 0.9f;
                double d = 2.0d;
                float pow = (float) Math.pow(1.0f - r11, 2.0d);
                canvas.save();
                canvas.scale(pow, pow, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (iaVar2 != null) {
                    Rect rect = (Rect) iaVar2.e;
                    int width = rect.width() / iaVar2.b;
                    int height = rect.height() / iaVar2.b;
                    if (width != 0 && height != 0) {
                        float f7 = 150.0f;
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList[] arrayListArr = (ArrayList[]) iaVar2.f;
                        int i8 = 4;
                        if (arrayListArr != null) {
                            f4 = 0.2f;
                        } else {
                            f4 = 0.2f;
                        }
                        iaVar2.f = new ArrayList[width + 1];
                        for (int i9 = 0; i9 <= width; i9++) {
                            ((ArrayList[]) iaVar2.f)[i9] = new ArrayList();
                            yn6 yn6Var = new yn6();
                            e8d e8dVar = Utilities.c;
                            yn6Var.a = Math.abs(((int) e8dVar.nextLong()) % height);
                            yn6Var.c = currentTimeMillis;
                            yn6Var.b = Math.abs(((int) e8dVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) iaVar2.f)[i9].add(yn6Var);
                        }
                        xn6[][] xn6VarArr = (xn6[][]) iaVar2.g;
                        if (xn6VarArr != null) {
                            j = 150;
                            if (xn6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        iaVar2.g = new xn6[width + 1][];
                        int i10 = 0;
                        while (i10 <= width) {
                            ((xn6[][]) iaVar2.g)[i10] = new xn6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                xn6[][] xn6VarArr2 = (xn6[][]) iaVar2.g;
                                xn6[] xn6VarArr3 = xn6VarArr2[i10];
                                float f8 = f7;
                                xn6 xn6Var = new xn6();
                                xn6Var.d = iaVar2;
                                xn6VarArr3[i11] = xn6Var;
                                xn6 xn6Var2 = xn6VarArr2[i10][i11];
                                xn6Var2.getClass();
                                e8d e8dVar2 = Utilities.c;
                                xn6Var2.b = Math.abs(((int) e8dVar2.nextLong()) % 16);
                                xn6Var2.c = Math.abs(((int) e8dVar2.nextLong()) % 16);
                                xn6Var2.a = Math.abs(((int) e8dVar2.nextLong()) % lq7.W4) + currentTimeMillis + j;
                                i11++;
                                f6 = f6;
                                f7 = f8;
                            }
                            i10++;
                            f7 = f7;
                        }
                        float f9 = f7;
                        float f10 = f6;
                        int i12 = 0;
                        while (i12 <= width) {
                            ArrayList arrayList = ((ArrayList[]) iaVar2.f)[i12];
                            int i13 = i7;
                            while (i13 < arrayList.size()) {
                                yn6 yn6Var2 = (yn6) arrayList.get(i13);
                                int i14 = i8;
                                if (currentTimeMillis - yn6Var2.c > 50) {
                                    int i15 = yn6Var2.a + i6;
                                    yn6Var2.a = i15;
                                    yn6Var2.c = currentTimeMillis;
                                    if (i15 - yn6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            yn6Var2.a = 0;
                                            yn6Var2.c = currentTimeMillis;
                                            yn6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(yn6Var2);
                                            i13--;
                                        }
                                    }
                                    if (yn6Var2.a > yn6Var2.b && i13 == arrayList.size() - i6) {
                                        e8d e8dVar3 = Utilities.c;
                                        if (Math.abs(e8dVar3.nextInt(i14)) == 0) {
                                            i2 = i6;
                                            yn6 yn6Var3 = new yn6();
                                            yn6Var3.a = 0;
                                            yn6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            yn6Var3.b = Math.abs(((int) e8dVar3.nextLong()) % 6) + i14;
                                            arrayList.add(yn6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(yn6Var2.a, height + 1);
                                        max = Math.max(0, yn6Var2.a - yn6Var2.b);
                                        while (max < min) {
                                            int i16 = iaVar2.b;
                                            float f11 = i16 * i12;
                                            float f12 = i16 * max;
                                            if (((RectF) iaVar2.c).contains(f11, f12)) {
                                                i3 = height;
                                                i4 = width;
                                                iaVar = iaVar2;
                                                i5 = i12;
                                            } else {
                                                float i17 = Utilities.i(((f10 - ((yn6Var2.a - max) / (yn6Var2.b - 1))) * 0.8f) + f4, f10, 0.0f);
                                                xn6 xn6Var3 = ((xn6[][]) iaVar2.g)[i12][max];
                                                ia iaVar3 = (ia) xn6Var3.d;
                                                i3 = height;
                                                i4 = width;
                                                long j3 = xn6Var3.a - j2;
                                                iaVar = iaVar2;
                                                if (j3 < j) {
                                                    float i18 = Utilities.i(1.0f - (j3 / f9), 1.0f, 0.0f);
                                                    Paint paint = (Paint) iaVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) iaVar3.d;
                                                    i5 = i12;
                                                    paint.setAlpha((int) se4.z(1.0f, i18, i17, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[xn6Var3.b], f11, f12, paint);
                                                    paint.setAlpha((int) (i17 * i18 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[xn6Var3.c], f11, f12, paint);
                                                    paint.setAlpha(lq7.d4);
                                                    if (i18 >= 1.0f) {
                                                        xn6Var3.b = xn6Var3.c;
                                                        xn6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        xn6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % lq7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = i12;
                                                    ((Paint) iaVar3.h).setAlpha((int) (i17 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) iaVar3.d)[xn6Var3.b], f11, f12, (Paint) iaVar3.h);
                                                }
                                            }
                                            max++;
                                            width = i4;
                                            height = i3;
                                            iaVar2 = iaVar;
                                            i12 = i5;
                                            f10 = 1.0f;
                                        }
                                        i13++;
                                        i6 = i2;
                                        currentTimeMillis = j2;
                                        i8 = 4;
                                        f10 = 1.0f;
                                    }
                                }
                                j2 = currentTimeMillis;
                                i2 = i6;
                                min = Math.min(yn6Var2.a, height + 1);
                                max = Math.max(0, yn6Var2.a - yn6Var2.b);
                                while (max < min) {
                                }
                                i13++;
                                i6 = i2;
                                currentTimeMillis = j2;
                                i8 = 4;
                                f10 = 1.0f;
                            }
                            i12++;
                            i7 = 0;
                            i8 = 4;
                            f10 = 1.0f;
                        }
                    }
                    i = i6;
                } else {
                    i = 1;
                    float f13 = 2.0f;
                    if (yyaVar != null) {
                        yyaVar.d(canvas);
                    } else if (vsaVar != null) {
                        Paint paint2 = vsaVar.c;
                        if (this.I != null) {
                            float i19 = Utilities.i(r3.getCurrentPosition() / this.I.getDuration(), 1.0f, 0.0f);
                            int i20 = (int) (i19 / 0.11111111f);
                            int i21 = i20 + 1;
                            float c = b00.c(i20, 0.11111111f, i19, 0.11111111f);
                            float[] fArr = V;
                            f3 = i21 < 10 ? (fArr[i21] * c) + ((1.0f - c) * fArr[i20]) : fArr[i20];
                        } else {
                            f3 = 0.2f;
                        }
                        vsaVar.f = (((1.0f - Utilities.i(this.H / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f3;
                        ArrayList arrayList2 = vsaVar.e;
                        int o = fn2.o(xrb.w0(null, xrb.Qk, false), 80);
                        if (vsaVar.g != o) {
                            vsaVar.g = o;
                            paint2.setColor(o);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                            usa usaVar = (usa) arrayList2.get(i22);
                            vsa vsaVar2 = usaVar.g;
                            float[] fArr2 = vsaVar2.d;
                            int i23 = i22 << 2;
                            float f14 = usaVar.a;
                            fArr2[i23] = f14;
                            fArr2[i23 + 1] = usaVar.b;
                            fArr2[i23 + 2] = (hl.M(30.0f) * usaVar.c) + f14;
                            fArr2[i23 + 3] = (hl.M(30.0f) * usaVar.d) + usaVar.b;
                            float M2 = hl.M(4.0f);
                            float f15 = vsaVar2.h;
                            float f16 = (f15 / 660.0f) * M2 * vsaVar2.f;
                            float f17 = (usaVar.c * f16) + usaVar.a;
                            usaVar.a = f17;
                            float f18 = (usaVar.d * f16) + usaVar.b;
                            usaVar.b = f18;
                            float f19 = usaVar.f;
                            if (f19 != 1.0f) {
                                float f20 = (f15 / 200.0f) + f19;
                                usaVar.f = f20;
                                if (f20 > 1.0f) {
                                    usaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > usaVar.e || !vsaVar.b.contains(f17, f18)) {
                                usaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(vsaVar.d, paint2);
                    } else {
                        bi5 bi5Var = this.Q;
                        if (bi5Var != null) {
                            ArrayList arrayList3 = bi5Var.g;
                            System.currentTimeMillis();
                            int i24 = 0;
                            while (i24 < arrayList3.size()) {
                                ai5 ai5Var = (ai5) arrayList3.get(i24);
                                bi5 bi5Var2 = ai5Var.m;
                                Paint paint3 = bi5Var2.f;
                                float f21 = ai5Var.l;
                                if (f21 != 1.0f) {
                                    f2 = f5;
                                    float f22 = (bi5Var2.h / ai5Var.j) + f21;
                                    ai5Var.l = f22;
                                    if (f22 > 1.0f) {
                                        ai5Var.l = 1.0f;
                                    }
                                } else {
                                    f2 = f5;
                                }
                                if (ai5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(ai5Var.l - f2, d)) * 4.0f);
                                    float A = irb.A(pow2, 0.4f, 0.7f, ai5Var.k / bi5Var2.b);
                                    float f23 = f13;
                                    jl9.m(ai5Var.i, f23, ai5Var.c, ai5Var.b - (ai5Var.h / f13), canvas);
                                    canvas.scale(A, A, ai5Var.h / f23, ai5Var.i / f23);
                                    paint3.setAlpha((int) (ai5Var.d * pow2));
                                    canvas.drawBitmap(ai5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (ai5Var.l >= 1.0f) {
                                    ai5Var.a(i24, false);
                                }
                                i24++;
                                f5 = f2;
                                d = 2.0d;
                                f13 = 2.0f;
                            }
                        }
                    }
                }
                canvas.restore();
                invalidate();
                float min2 = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * f);
                float measuredWidth = (getMeasuredWidth() - (0.671f * min2)) / 2.0f;
                float f24 = 0.0671f * min2;
                this.N = f24;
                z = this.d;
                if (z) {
                    rectF = hl.P;
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight() + this.N);
                } else {
                    rectF = hl.P;
                    rectF.set(measuredWidth, -f24, getMeasuredWidth() - measuredWidth, min2);
                }
                rectF.inset(-hl.M(3.0f), -hl.M(3.0f));
                rectF.inset(-hl.M(3.0f), -hl.M(3.0f));
                canvas.drawRoundRect(rectF, this.N + hl.M(3.0f), this.N + hl.M(3.0f), this.c);
                rectF.inset(hl.M(3.0f), hl.M(3.0f));
                float f25 = this.N;
                Paint paint4 = this.b;
                canvas.drawRoundRect(rectF, f25, f25, paint4);
                if (z) {
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight());
                } else {
                    rectF.set(measuredWidth, 0.0f, getMeasuredWidth() - measuredWidth, min2);
                }
                M = this.N - hl.M(3.0f);
                this.N = M;
                ht9Var = this.L;
                if (ht9Var != null && ht9Var.f != M) {
                    if (M <= 0.05f) {
                        i = 0;
                    }
                    Paint paint5 = ht9Var.c;
                    if (i == 0) {
                        paint5.setShader(ht9Var.d);
                    } else {
                        paint5.setShader(null);
                    }
                    ht9Var.f = M;
                    ht9Var.invalidateSelf();
                }
                ge1Var = this.M;
                if (ge1Var != null) {
                    ge1Var.b = this.N;
                }
                float f26 = this.N;
                ImageReceiver imageReceiver = this.n;
                if (z) {
                    int i25 = (int) f26;
                    imageReceiver.r0(i25, i25, 0, 0);
                } else {
                    int i26 = (int) f26;
                    imageReceiver.r0(0, 0, i26, i26);
                }
                if (!this.G) {
                    imageReceiver.i0(rectF.left, rectF.top, rectF.width(), rectF.height());
                    imageReceiver.h(canvas, null);
                }
                super.dispatchDraw(canvas);
                if (z) {
                    canvas.drawCircle(imageReceiver.r(), imageReceiver.M0 + hl.M(12.0f), hl.M(6.0f), paint4);
                    return;
                }
                return;
            }
        }
        i = 1;
        f = 0.9f;
        float min22 = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * f);
        float measuredWidth2 = (getMeasuredWidth() - (0.671f * min22)) / 2.0f;
        float f242 = 0.0671f * min22;
        this.N = f242;
        z = this.d;
        if (z) {
        }
        rectF.inset(-hl.M(3.0f), -hl.M(3.0f));
        rectF.inset(-hl.M(3.0f), -hl.M(3.0f));
        canvas.drawRoundRect(rectF, this.N + hl.M(3.0f), this.N + hl.M(3.0f), this.c);
        rectF.inset(hl.M(3.0f), hl.M(3.0f));
        float f252 = this.N;
        Paint paint42 = this.b;
        canvas.drawRoundRect(rectF, f252, f252, paint42);
        if (z) {
        }
        M = this.N - hl.M(3.0f);
        this.N = M;
        ht9Var = this.L;
        if (ht9Var != null) {
            if (M <= 0.05f) {
            }
            Paint paint52 = ht9Var.c;
            if (i == 0) {
            }
            ht9Var.f = M;
            ht9Var.invalidateSelf();
        }
        ge1Var = this.M;
        if (ge1Var != null) {
        }
        float f262 = this.N;
        ImageReceiver imageReceiver2 = this.n;
        if (z) {
        }
        if (!this.G) {
        }
        super.dispatchDraw(canvas);
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y = true;
        c();
        if (!this.G) {
            a();
        }
        lq7.f(this.s).b(this, lq7.Y1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        lq7.f(this.s).n(this, lq7.Y1);
        bi5 bi5Var = this.Q;
        if (bi5Var != null) {
            HashMap hashMap = bi5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.Q = null;
        }
        sl2 sl2Var = this.I;
        if (sl2Var != null) {
            this.U = sl2Var.getCurrentPosition();
            this.I.release(new kc((byte) 10));
            this.I = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        RectF rectF;
        super.onLayout(z, i, i2, i3, i4);
        int measuredWidth = getMeasuredWidth() << (getMeasuredHeight() + 16);
        float min = (int) (Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.9f);
        float measuredWidth2 = (getMeasuredWidth() - (0.671f * min)) / 2.0f;
        if (this.d) {
            rectF = hl.P;
            rectF.set(measuredWidth2, -this.N, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = hl.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.N);
        }
        if (this.T != measuredWidth) {
            this.T = measuredWidth;
            ia iaVar = this.R;
            if (iaVar != null) {
                RectF rectF2 = (RectF) iaVar.c;
                ((Rect) iaVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(hl.M(16.0f), hl.M(16.0f));
            }
            yya yyaVar = this.O;
            if (yyaVar != null) {
                RectF rectF3 = yyaVar.c;
                RectF rectF4 = yyaVar.a;
                byte b = this.w;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(hl.M(30.0f), hl.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    yyaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                yyaVar.f();
                rectF3.set(rectF);
                rectF3.inset(hl.M(10.0f), hl.M(10.0f));
            }
            vsa vsaVar = this.P;
            if (vsaVar != null) {
                RectF rectF5 = vsaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vsaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(hl.M(100.0f), hl.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = vsaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((usa) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            bi5 bi5Var = this.Q;
            if (bi5Var != null) {
                bi5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.d.inset(hl.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.Q.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((ai5) arrayList2.get(i6)).a(i6, true);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        RectF rectF;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float min = (int) (Math.min(size2, size) * 0.9f);
        float f = size;
        float f2 = (f - (0.671f * min)) / 2.0f;
        this.N = 0.0671f * min;
        vjc vjcVar = this.J;
        vjcVar.invalidateOutline();
        if (this.d) {
            rectF = hl.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = hl.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        vjcVar.getLayoutParams().width = (int) rectF.width();
        vjcVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) vjcVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) vjcVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // zx7
    public void setOffset(float f) {
        boolean z;
        boolean z2 = this.d;
        float f2 = -f;
        if (f < 0.0f) {
            float measuredWidth = f2 / getMeasuredWidth();
            setAlpha((Utilities.i(1.0f - measuredWidth, 1.0f, 0.0f) * 0.5f) + 0.5f);
            setRotationY(50.0f * measuredWidth);
            invalidate();
            if (z2) {
                setTranslationY((-getMeasuredHeight()) * 0.3f * measuredWidth);
            } else {
                setTranslationY(getMeasuredHeight() * 0.3f * measuredWidth);
            }
            this.H = Math.abs(measuredWidth);
            z = measuredWidth < 1.0f;
            if (measuredWidth >= 0.1f) {
                r4 = false;
            }
        } else {
            float measuredWidth2 = f2 / getMeasuredWidth();
            invalidate();
            setRotationY(50.0f * measuredWidth2);
            if (z2) {
                setTranslationY(getMeasuredHeight() * 0.3f * measuredWidth2);
            } else {
                setTranslationY((-getMeasuredHeight()) * 0.3f * measuredWidth2);
            }
            z = measuredWidth2 > -1.0f;
            r4 = measuredWidth2 > -0.1f;
            this.H = Math.abs(measuredWidth2);
        }
        if (z != this.x) {
            this.x = z;
            c();
        }
        if (r4 != this.F) {
            this.F = r4;
            ImageReceiver imageReceiver = this.n;
            imageReceiver.u0 = r4;
            if (r4) {
                imageReceiver.w0(false);
                b();
                return;
            }
            sl2 sl2Var = this.I;
            if (sl2Var != null) {
                this.U = sl2Var.getCurrentPosition();
                this.I.release(new kc((byte) 10));
                this.I = null;
            }
            imageReceiver.x0();
        }
    }
}
