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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xnc extends FrameLayout implements i18, ut7 {
    public static final float[] V = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public dn2 I;
    public final vnc J;
    public final TextureView K;
    public final sw9 L;
    public final lf1 M;
    public float N;
    public final s2b O;
    public final owa P;
    public ik5 Q;
    public final ka R;
    public final TLRPC.Document S;
    public int T;
    public long U;
    public final xnb a;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public unc r;
    public final int s;
    public final byte w;
    public boolean x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xnc(Context context, xnb xnbVar, int i, int i2, nvb nvbVar) {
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
        this.a = xnbVar;
        paint.setColor(-16777216);
        paint2.setColor(qo2.f(0.5f, svb.w0(svb.Bk, nvbVar), -16777216));
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = yw6.d0(i).E;
        String p0 = PremiumPreviewFragment.p0(i2);
        if (tL_help_premiumPromo != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= tL_help_premiumPromo.video_sections.size()) {
                    i3 = -1;
                    break;
                } else if (tL_help_premiumPromo.video_sections.get(i3).equals(p0)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 >= 0) {
                TLRPC.Document document = tL_help_premiumPromo.videos.get(i3);
                wnc wncVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.L = new sw9(getResources(), rr5.B("b", document.thumbs.get(i4).bytes));
                        mf1 mf1Var = new mf1();
                        mf1Var.m = 4.0f;
                        mf1Var.g = 3.5f;
                        mf1Var.l = true;
                        xnb xnbVar2 = this.a;
                        mf1Var.o = this;
                        this.M = new lf1(mf1Var, xnbVar2);
                        wncVar = new wnc(this, this.L, this.M);
                        wncVar.x = true;
                    }
                }
                this.h = df4.s(null, document);
                zArr = null;
                this.n.d0(null, null, wncVar, null, tL_help_premiumPromo, 1);
                df4.H(this.s).Z(document, tL_help_premiumPromo, 3, 0);
                this.S = document;
                Utilities.e.b(new bnc(this, document, (byte) 8));
                if (i2 != 1) {
                    ka kaVar = new ka(b);
                    kaVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    kaVar.d = bitmapArr;
                    kaVar.e = new Rect();
                    kaVar.h = new Paint();
                    this.R = kaVar;
                    kaVar.b = ul.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(ul.p1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(kaVar.b);
                    textPaint.setColor(qo2.o(svb.x0(zArr, svb.Ok, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = kaVar.b;
                        bitmapArr[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(bitmapArr[i5]).drawText(Character.toString((char) i6), r13 >> 1, kaVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == 3 || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    s2b s2bVar = new s2b(40);
                    this.O = s2bVar;
                    s2bVar.o = 3.0f;
                    s2bVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        s2bVar.r = (byte) 14;
                        s2bVar.s = (byte) 18;
                        s2bVar.t = (byte) 18;
                    } else {
                        s2bVar.r = (byte) 14;
                        s2bVar.s = (byte) 16;
                        s2bVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        s2bVar.G = true;
                    }
                    s2bVar.w = 0.98f;
                    s2bVar.v = 0.98f;
                    s2bVar.u = 0.98f;
                    s2bVar.o = 4.0f;
                    s2bVar.O = nvbVar;
                    s2bVar.P = svb.Ok;
                    s2bVar.c();
                } else if (i2 == 2) {
                    owa owaVar = new owa();
                    this.P = owaVar;
                    ArrayList arrayList = owaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new nwa(owaVar));
                        }
                    }
                    int o = qo2.o(svb.x0(zArr, svb.Ok, false), 80);
                    if (owaVar.g != o) {
                        owaVar.g = o;
                        owaVar.c.setColor(o);
                    }
                } else if (i2 == 13) {
                    ik5 ik5Var = new ik5();
                    this.Q = ik5Var;
                    ArrayList arrayList2 = ik5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new hk5(ik5Var));
                        }
                    }
                } else {
                    s2b s2bVar2 = new s2b(fma.o() == 2 ? 800 : fma.o() == 1 ? 400 : 100);
                    this.O = s2bVar2;
                    s2bVar2.O = nvbVar;
                    s2bVar2.P = svb.Ok;
                    s2bVar2.r = (byte) 4;
                    s2bVar2.w = 0.98f;
                    s2bVar2.v = 0.98f;
                    s2bVar2.u = 0.98f;
                    s2bVar2.G = true;
                    s2bVar2.o = 4.0f;
                    s2bVar2.H = true;
                    s2bVar2.J = true;
                    s2bVar2.L = false;
                    s2bVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.d = true;
                }
                vnc vncVar = new vnc(this, context);
                this.J = vncVar;
                vncVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.K = textureView;
                vncVar.addView(textureView);
                setWillNotDraw(false);
                addView(vncVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.d = true;
        vnc vncVar2 = new vnc(this, context);
        this.J = vncVar2;
        vncVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.K = textureView2;
        vncVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(vncVar2);
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || fma.w0) {
            File file2 = this.e;
            if (file2 == null || !file2.exists()) {
                this.f = 0.671f;
            } else {
                if ((yt7.e().p & 512) != 0) {
                    unc uncVar = this.r;
                    if (uncVar != null) {
                        ul.r(uncVar);
                    }
                    unc uncVar2 = new unc(this, (byte) 0);
                    this.r = uncVar2;
                    ul.f3(uncVar2, 300L);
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
        if ((this.e != null || fma.w0) && this.I == null) {
            this.J.a(this.f, 0);
            dn2 dn2Var = new dn2(this, (byte) 1);
            this.I = dn2Var;
            TextureView textureView = this.K;
            dn2Var.with(textureView);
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
                    sb.append(df4.H(i).G(yw6.d0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(df4.C(document), "UTF-8"));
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

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.a2) {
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
        ka kaVar;
        int i5;
        boolean z;
        RectF rectF;
        float M;
        sw9 sw9Var;
        lf1 lf1Var;
        ka kaVar2 = this.R;
        owa owaVar = this.P;
        int i6 = 1;
        int i7 = 0;
        s2b s2bVar = this.O;
        if (s2bVar != null || owaVar != null || this.Q != null || kaVar2 != null) {
            float f5 = 0.5f;
            if (this.H < 0.5f) {
                float f6 = 1.0f;
                f = 0.9f;
                double d = 2.0d;
                float pow = (float) Math.pow(1.0f - r11, 2.0d);
                canvas.save();
                canvas.scale(pow, pow, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (kaVar2 != null) {
                    Rect rect = (Rect) kaVar2.e;
                    int width = rect.width() / kaVar2.b;
                    int height = rect.height() / kaVar2.b;
                    if (width != 0 && height != 0) {
                        float f7 = 150.0f;
                        long currentTimeMillis = System.currentTimeMillis();
                        ArrayList[] arrayListArr = (ArrayList[]) kaVar2.f;
                        int i8 = 4;
                        if (arrayListArr != null) {
                            f4 = 0.2f;
                        } else {
                            f4 = 0.2f;
                        }
                        kaVar2.f = new ArrayList[width + 1];
                        for (int i9 = 0; i9 <= width; i9++) {
                            ((ArrayList[]) kaVar2.f)[i9] = new ArrayList();
                            gq6 gq6Var = new gq6();
                            bcd bcdVar = Utilities.c;
                            gq6Var.a = Math.abs(((int) bcdVar.nextLong()) % height);
                            gq6Var.c = currentTimeMillis;
                            gq6Var.b = Math.abs(((int) bcdVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) kaVar2.f)[i9].add(gq6Var);
                        }
                        fq6[][] fq6VarArr = (fq6[][]) kaVar2.g;
                        if (fq6VarArr != null) {
                            j = 150;
                            if (fq6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        kaVar2.g = new fq6[width + 1][];
                        int i10 = 0;
                        while (i10 <= width) {
                            ((fq6[][]) kaVar2.g)[i10] = new fq6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                fq6[][] fq6VarArr2 = (fq6[][]) kaVar2.g;
                                fq6[] fq6VarArr3 = fq6VarArr2[i10];
                                float f8 = f7;
                                fq6 fq6Var = new fq6();
                                fq6Var.d = kaVar2;
                                fq6VarArr3[i11] = fq6Var;
                                fq6 fq6Var2 = fq6VarArr2[i10][i11];
                                fq6Var2.getClass();
                                bcd bcdVar2 = Utilities.c;
                                fq6Var2.b = Math.abs(((int) bcdVar2.nextLong()) % 16);
                                fq6Var2.c = Math.abs(((int) bcdVar2.nextLong()) % 16);
                                fq6Var2.a = Math.abs(((int) bcdVar2.nextLong()) % yt7.W4) + currentTimeMillis + j;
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
                            ArrayList arrayList = ((ArrayList[]) kaVar2.f)[i12];
                            int i13 = i7;
                            while (i13 < arrayList.size()) {
                                gq6 gq6Var2 = (gq6) arrayList.get(i13);
                                int i14 = i8;
                                if (currentTimeMillis - gq6Var2.c > 50) {
                                    int i15 = gq6Var2.a + i6;
                                    gq6Var2.a = i15;
                                    gq6Var2.c = currentTimeMillis;
                                    if (i15 - gq6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            gq6Var2.a = 0;
                                            gq6Var2.c = currentTimeMillis;
                                            gq6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(gq6Var2);
                                            i13--;
                                        }
                                    }
                                    if (gq6Var2.a > gq6Var2.b && i13 == arrayList.size() - i6) {
                                        bcd bcdVar3 = Utilities.c;
                                        if (Math.abs(bcdVar3.nextInt(i14)) == 0) {
                                            i2 = i6;
                                            gq6 gq6Var3 = new gq6();
                                            gq6Var3.a = 0;
                                            gq6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            gq6Var3.b = Math.abs(((int) bcdVar3.nextLong()) % 6) + i14;
                                            arrayList.add(gq6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(gq6Var2.a, height + 1);
                                        max = Math.max(0, gq6Var2.a - gq6Var2.b);
                                        while (max < min) {
                                            int i16 = kaVar2.b;
                                            float f11 = i16 * i12;
                                            float f12 = i16 * max;
                                            if (((RectF) kaVar2.c).contains(f11, f12)) {
                                                i3 = height;
                                                i4 = width;
                                                kaVar = kaVar2;
                                                i5 = i12;
                                            } else {
                                                float i17 = Utilities.i(((f10 - ((gq6Var2.a - max) / (gq6Var2.b - 1))) * 0.8f) + f4, f10, 0.0f);
                                                fq6 fq6Var3 = ((fq6[][]) kaVar2.g)[i12][max];
                                                ka kaVar3 = (ka) fq6Var3.d;
                                                i3 = height;
                                                i4 = width;
                                                long j3 = fq6Var3.a - j2;
                                                kaVar = kaVar2;
                                                if (j3 < j) {
                                                    float i18 = Utilities.i(1.0f - (j3 / f9), 1.0f, 0.0f);
                                                    Paint paint = (Paint) kaVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) kaVar3.d;
                                                    i5 = i12;
                                                    paint.setAlpha((int) xg4.z(1.0f, i18, i17, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[fq6Var3.b], f11, f12, paint);
                                                    paint.setAlpha((int) (i17 * i18 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[fq6Var3.c], f11, f12, paint);
                                                    paint.setAlpha(yt7.d4);
                                                    if (i18 >= 1.0f) {
                                                        fq6Var3.b = fq6Var3.c;
                                                        fq6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        fq6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % yt7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = i12;
                                                    ((Paint) kaVar3.h).setAlpha((int) (i17 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) kaVar3.d)[fq6Var3.b], f11, f12, (Paint) kaVar3.h);
                                                }
                                            }
                                            max++;
                                            width = i4;
                                            height = i3;
                                            kaVar2 = kaVar;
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
                                min = Math.min(gq6Var2.a, height + 1);
                                max = Math.max(0, gq6Var2.a - gq6Var2.b);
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
                    if (s2bVar != null) {
                        s2bVar.d(canvas);
                    } else if (owaVar != null) {
                        Paint paint2 = owaVar.c;
                        if (this.I != null) {
                            float i19 = Utilities.i(r3.getCurrentPosition() / this.I.getDuration(), 1.0f, 0.0f);
                            int i20 = (int) (i19 / 0.11111111f);
                            int i21 = i20 + 1;
                            float c = f10.c(i20, 0.11111111f, i19, 0.11111111f);
                            float[] fArr = V;
                            f3 = i21 < 10 ? (fArr[i21] * c) + ((1.0f - c) * fArr[i20]) : fArr[i20];
                        } else {
                            f3 = 0.2f;
                        }
                        owaVar.f = (((1.0f - Utilities.i(this.H / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f3;
                        ArrayList arrayList2 = owaVar.e;
                        int o = qo2.o(svb.x0(null, svb.Ok, false), 80);
                        if (owaVar.g != o) {
                            owaVar.g = o;
                            paint2.setColor(o);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                            nwa nwaVar = (nwa) arrayList2.get(i22);
                            owa owaVar2 = nwaVar.g;
                            float[] fArr2 = owaVar2.d;
                            int i23 = i22 << 2;
                            float f14 = nwaVar.a;
                            fArr2[i23] = f14;
                            fArr2[i23 + 1] = nwaVar.b;
                            fArr2[i23 + 2] = (ul.M(30.0f) * nwaVar.c) + f14;
                            fArr2[i23 + 3] = (ul.M(30.0f) * nwaVar.d) + nwaVar.b;
                            float M2 = ul.M(4.0f);
                            float f15 = owaVar2.h;
                            float f16 = (f15 / 660.0f) * M2 * owaVar2.f;
                            float f17 = (nwaVar.c * f16) + nwaVar.a;
                            nwaVar.a = f17;
                            float f18 = (nwaVar.d * f16) + nwaVar.b;
                            nwaVar.b = f18;
                            float f19 = nwaVar.f;
                            if (f19 != 1.0f) {
                                float f20 = (f15 / 200.0f) + f19;
                                nwaVar.f = f20;
                                if (f20 > 1.0f) {
                                    nwaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > nwaVar.e || !owaVar.b.contains(f17, f18)) {
                                nwaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(owaVar.d, paint2);
                    } else {
                        ik5 ik5Var = this.Q;
                        if (ik5Var != null) {
                            ArrayList arrayList3 = ik5Var.g;
                            System.currentTimeMillis();
                            int i24 = 0;
                            while (i24 < arrayList3.size()) {
                                hk5 hk5Var = (hk5) arrayList3.get(i24);
                                ik5 ik5Var2 = hk5Var.m;
                                Paint paint3 = ik5Var2.f;
                                float f21 = hk5Var.l;
                                if (f21 != 1.0f) {
                                    f2 = f5;
                                    float f22 = (ik5Var2.h / hk5Var.j) + f21;
                                    hk5Var.l = f22;
                                    if (f22 > 1.0f) {
                                        hk5Var.l = 1.0f;
                                    }
                                } else {
                                    f2 = f5;
                                }
                                if (hk5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(hk5Var.l - f2, d)) * 4.0f);
                                    float z2 = pvb.z(pow2, 0.4f, 0.7f, hk5Var.k / ik5Var2.b);
                                    float f23 = f13;
                                    to9.n(hk5Var.i, f23, hk5Var.c, hk5Var.b - (hk5Var.h / f13), canvas);
                                    canvas.scale(z2, z2, hk5Var.h / f23, hk5Var.i / f23);
                                    paint3.setAlpha((int) (hk5Var.d * pow2));
                                    canvas.drawBitmap(hk5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (hk5Var.l >= 1.0f) {
                                    hk5Var.a(i24, false);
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
                    rectF = ul.P;
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight() + this.N);
                } else {
                    rectF = ul.P;
                    rectF.set(measuredWidth, -f24, getMeasuredWidth() - measuredWidth, min2);
                }
                rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
                rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
                canvas.drawRoundRect(rectF, this.N + ul.M(3.0f), this.N + ul.M(3.0f), this.c);
                rectF.inset(ul.M(3.0f), ul.M(3.0f));
                float f25 = this.N;
                Paint paint4 = this.b;
                canvas.drawRoundRect(rectF, f25, f25, paint4);
                if (z) {
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight());
                } else {
                    rectF.set(measuredWidth, 0.0f, getMeasuredWidth() - measuredWidth, min2);
                }
                M = this.N - ul.M(3.0f);
                this.N = M;
                sw9Var = this.L;
                if (sw9Var != null && sw9Var.f != M) {
                    if (M <= 0.05f) {
                        i = 0;
                    }
                    Paint paint5 = sw9Var.c;
                    if (i == 0) {
                        paint5.setShader(sw9Var.d);
                    } else {
                        paint5.setShader(null);
                    }
                    sw9Var.f = M;
                    sw9Var.invalidateSelf();
                }
                lf1Var = this.M;
                if (lf1Var != null) {
                    lf1Var.b = this.N;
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
                    canvas.drawCircle(imageReceiver.r(), imageReceiver.M0 + ul.M(12.0f), ul.M(6.0f), paint4);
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
        rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
        rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
        canvas.drawRoundRect(rectF, this.N + ul.M(3.0f), this.N + ul.M(3.0f), this.c);
        rectF.inset(ul.M(3.0f), ul.M(3.0f));
        float f252 = this.N;
        Paint paint42 = this.b;
        canvas.drawRoundRect(rectF, f252, f252, paint42);
        if (z) {
        }
        M = this.N - ul.M(3.0f);
        this.N = M;
        sw9Var = this.L;
        if (sw9Var != null) {
            if (M <= 0.05f) {
            }
            Paint paint52 = sw9Var.c;
            if (i == 0) {
            }
            sw9Var.f = M;
            sw9Var.invalidateSelf();
        }
        lf1Var = this.M;
        if (lf1Var != null) {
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
        yt7.f(this.s).b(this, yt7.a2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        yt7.f(this.s).n(this, yt7.a2);
        ik5 ik5Var = this.Q;
        if (ik5Var != null) {
            HashMap hashMap = ik5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.Q = null;
        }
        dn2 dn2Var = this.I;
        if (dn2Var != null) {
            this.U = dn2Var.getCurrentPosition();
            this.I.release(new uc((byte) 10));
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
            rectF = ul.P;
            rectF.set(measuredWidth2, -this.N, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = ul.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.N);
        }
        if (this.T != measuredWidth) {
            this.T = measuredWidth;
            ka kaVar = this.R;
            if (kaVar != null) {
                RectF rectF2 = (RectF) kaVar.c;
                ((Rect) kaVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(ul.M(16.0f), ul.M(16.0f));
            }
            s2b s2bVar = this.O;
            if (s2bVar != null) {
                RectF rectF3 = s2bVar.c;
                RectF rectF4 = s2bVar.a;
                byte b = this.w;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(ul.M(30.0f), ul.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    s2bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                s2bVar.f();
                rectF3.set(rectF);
                rectF3.inset(ul.M(10.0f), ul.M(10.0f));
            }
            owa owaVar = this.P;
            if (owaVar != null) {
                RectF rectF5 = owaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                owaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(ul.M(100.0f), ul.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = owaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((nwa) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            ik5 ik5Var = this.Q;
            if (ik5Var != null) {
                ik5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.d.inset(ul.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.Q.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((hk5) arrayList2.get(i6)).a(i6, true);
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
        vnc vncVar = this.J;
        vncVar.invalidateOutline();
        if (this.d) {
            rectF = ul.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = ul.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        vncVar.getLayoutParams().width = (int) rectF.width();
        vncVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) vncVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) vncVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // i18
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
            dn2 dn2Var = this.I;
            if (dn2Var != null) {
                this.U = dn2Var.getCurrentPosition();
                this.I.release(new uc((byte) 10));
                this.I = null;
            }
            imageReceiver.x0();
        }
    }
}
