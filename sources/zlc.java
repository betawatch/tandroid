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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zlc extends FrameLayout implements tz7, zr7 {
    public static final float[] V = {0.02f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.02f};
    public boolean E;
    public boolean F;
    public boolean G;
    public float H;
    public zm2 I;
    public final xlc J;
    public final TextureView K;
    public final zu9 L;
    public final ff1 M;
    public float N;
    public final v0b O;
    public final sua P;
    public sj5 Q;
    public final ia R;
    public final TLRPC.Document S;
    public int T;
    public long U;
    public final bmb a;
    public final Paint b;
    public final Paint c;
    public final boolean d;
    public File e;
    public float f;
    public final String h;
    public final ImageReceiver n;
    public cyb r;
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
    public zlc(Context context, bmb bmbVar, int i, int i2, rtb rtbVar) {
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
        this.a = bmbVar;
        paint.setColor(-16777216);
        paint2.setColor(lo2.f(0.5f, wtb.v0(wtb.Dk, rtbVar), -16777216));
        imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
        TLRPC.TL_help_premiumPromo tL_help_premiumPromo = gw6.d0(i).E;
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
                ylc ylcVar = null;
                for (int i4 = 0; i4 < document.thumbs.size(); i4++) {
                    if (document.thumbs.get(i4) instanceof TLRPC.TL_photoStrippedSize) {
                        this.L = new zu9(getResources(), br5.B("b", document.thumbs.get(i4).bytes));
                        gf1 gf1Var = new gf1();
                        gf1Var.m = 4.0f;
                        gf1Var.g = 3.5f;
                        gf1Var.l = true;
                        bmb bmbVar2 = this.a;
                        gf1Var.o = this;
                        this.M = new ff1(gf1Var, bmbVar2);
                        ylcVar = new ylc(this, this.L, this.M);
                        ylcVar.x = true;
                    }
                }
                this.h = pe4.s(null, document);
                zArr = null;
                this.n.d0(null, null, ylcVar, null, tL_help_premiumPromo, 1);
                pe4.H(this.s).Z(document, tL_help_premiumPromo, 3, 0);
                this.S = document;
                Utilities.e.c(new bac(this, document, (byte) 27));
                if (i2 != 1) {
                    ia iaVar = new ia(b);
                    iaVar.c = new RectF();
                    Bitmap[] bitmapArr = new Bitmap[16];
                    iaVar.d = bitmapArr;
                    iaVar.e = new Rect();
                    iaVar.h = new Paint();
                    this.R = iaVar;
                    iaVar.b = ol.M(16.0f);
                    TextPaint textPaint = new TextPaint(65);
                    textPaint.setTypeface(ol.o1("fonts/rcondensedbold.ttf"));
                    textPaint.setTextSize(iaVar.b);
                    textPaint.setColor(lo2.o(wtb.w0(zArr, wtb.Qk, false), 30));
                    textPaint.setTextAlign(Paint.Align.CENTER);
                    int i5 = 0;
                    while (i5 < 16) {
                        int i6 = i5 < 10 ? i5 + 48 : i5 + 55;
                        int i7 = iaVar.b;
                        bitmapArr[i5] = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
                        new Canvas(bitmapArr[i5]).drawText(Character.toString((char) i6), r13 >> 1, iaVar.b, textPaint);
                        i5++;
                    }
                } else if (i2 == 6 || i2 == 9 || i2 == 3 || i2 == 7 || i2 == 11 || i2 == 4 || i2 == 24 || i2 == 43) {
                    v0b v0bVar = new v0b(40);
                    this.O = v0bVar;
                    v0bVar.o = 3.0f;
                    v0bVar.N = i2;
                    if (i2 == 3 || i2 == 24 || i2 == 43) {
                        v0bVar.r = (byte) 14;
                        v0bVar.s = (byte) 18;
                        v0bVar.t = (byte) 18;
                    } else {
                        v0bVar.r = (byte) 14;
                        v0bVar.s = (byte) 16;
                        v0bVar.t = (byte) 15;
                    }
                    if (i2 == 43) {
                        v0bVar.G = true;
                    }
                    v0bVar.w = 0.98f;
                    v0bVar.v = 0.98f;
                    v0bVar.u = 0.98f;
                    v0bVar.o = 4.0f;
                    v0bVar.O = rtbVar;
                    v0bVar.P = wtb.Qk;
                    v0bVar.c();
                } else if (i2 == 2) {
                    sua suaVar = new sua();
                    this.P = suaVar;
                    ArrayList arrayList = suaVar.e;
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < 200; i8++) {
                            arrayList.add(new rua(suaVar));
                        }
                    }
                    int o = lo2.o(wtb.w0(zArr, wtb.Qk, false), 80);
                    if (suaVar.g != o) {
                        suaVar.g = o;
                        suaVar.c.setColor(o);
                    }
                } else if (i2 == 13) {
                    sj5 sj5Var = new sj5();
                    this.Q = sj5Var;
                    ArrayList arrayList2 = sj5Var.g;
                    if (arrayList2.isEmpty()) {
                        for (int i9 = 0; i9 < 25; i9++) {
                            arrayList2.add(new rj5(sj5Var));
                        }
                    }
                } else {
                    v0b v0bVar2 = new v0b(lka.o() == 2 ? 800 : lka.o() == 1 ? 400 : 100);
                    this.O = v0bVar2;
                    v0bVar2.O = rtbVar;
                    v0bVar2.P = wtb.Qk;
                    v0bVar2.r = (byte) 4;
                    v0bVar2.w = 0.98f;
                    v0bVar2.v = 0.98f;
                    v0bVar2.u = 0.98f;
                    v0bVar2.G = true;
                    v0bVar2.o = 4.0f;
                    v0bVar2.H = true;
                    v0bVar2.J = true;
                    v0bVar2.L = false;
                    v0bVar2.c();
                }
                if (i2 != 1 || i2 == 3 || i2 == 11) {
                    this.d = true;
                }
                xlc xlcVar = new xlc(this, context);
                this.J = xlcVar;
                xlcVar.setResizeMode(0);
                TextureView textureView = new TextureView(context);
                this.K = textureView;
                xlcVar.addView(textureView);
                setWillNotDraw(false);
                addView(xlcVar);
            }
        }
        zArr = null;
        if (i2 != 1) {
        }
        if (i2 != 1) {
        }
        this.d = true;
        xlc xlcVar2 = new xlc(this, context);
        this.J = xlcVar2;
        xlcVar2.setResizeMode(0);
        TextureView textureView2 = new TextureView(context);
        this.K = textureView2;
        xlcVar2.addView(textureView2);
        setWillNotDraw(false);
        addView(xlcVar2);
    }

    public final void a() {
        File file = this.e;
        if ((file != null && file.exists()) || lka.w0) {
            File file2 = this.e;
            if (file2 == null || !file2.exists()) {
                this.f = 0.671f;
            } else {
                if ((ds7.e().p & 512) != 0) {
                    cyb cybVar = this.r;
                    if (cybVar != null) {
                        ol.r(cybVar);
                    }
                    cyb cybVar2 = new cyb(this, (byte) 24);
                    this.r = cybVar2;
                    ol.e3(cybVar2, 300L);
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
        if ((this.e != null || lka.w0) && this.I == null) {
            this.J.a(this.f, 0);
            zm2 zm2Var = new zm2(this, (byte) 1);
            this.I = zm2Var;
            TextureView textureView = this.K;
            zm2Var.with(textureView);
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
                    sb.append(pe4.H(i).G(gw6.d0(i).E));
                    sb.append("&name=");
                    sb.append(URLEncoder.encode(pe4.C(document), "UTF-8"));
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

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.Y1) {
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
        zu9 zu9Var;
        ff1 ff1Var;
        ia iaVar2 = this.R;
        sua suaVar = this.P;
        int i6 = 1;
        int i7 = 0;
        v0b v0bVar = this.O;
        if (v0bVar != null || suaVar != null || this.Q != null || iaVar2 != null) {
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
                            op6 op6Var = new op6();
                            gad gadVar = Utilities.c;
                            op6Var.a = Math.abs(((int) gadVar.nextLong()) % height);
                            op6Var.c = currentTimeMillis;
                            op6Var.b = Math.abs(((int) gadVar.nextLong()) % 6) + 4;
                            ((ArrayList[]) iaVar2.f)[i9].add(op6Var);
                        }
                        np6[][] np6VarArr = (np6[][]) iaVar2.g;
                        if (np6VarArr != null) {
                            j = 150;
                            if (np6VarArr.length == width + 1) {
                            }
                        } else {
                            j = 150;
                        }
                        iaVar2.g = new np6[width + 1][];
                        int i10 = 0;
                        while (i10 <= width) {
                            ((np6[][]) iaVar2.g)[i10] = new np6[height + 1];
                            int i11 = 0;
                            while (i11 <= height) {
                                np6[][] np6VarArr2 = (np6[][]) iaVar2.g;
                                np6[] np6VarArr3 = np6VarArr2[i10];
                                float f8 = f7;
                                np6 np6Var = new np6();
                                np6Var.d = iaVar2;
                                np6VarArr3[i11] = np6Var;
                                np6 np6Var2 = np6VarArr2[i10][i11];
                                np6Var2.getClass();
                                gad gadVar2 = Utilities.c;
                                np6Var2.b = Math.abs(((int) gadVar2.nextLong()) % 16);
                                np6Var2.c = Math.abs(((int) gadVar2.nextLong()) % 16);
                                np6Var2.a = Math.abs(((int) gadVar2.nextLong()) % ds7.W4) + currentTimeMillis + j;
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
                                op6 op6Var2 = (op6) arrayList.get(i13);
                                int i14 = i8;
                                if (currentTimeMillis - op6Var2.c > 50) {
                                    int i15 = op6Var2.a + i6;
                                    op6Var2.a = i15;
                                    op6Var2.c = currentTimeMillis;
                                    if (i15 - op6Var2.b >= height) {
                                        if (arrayList.size() == i6) {
                                            op6Var2.a = 0;
                                            op6Var2.c = currentTimeMillis;
                                            op6Var2.b = Math.abs(((int) Utilities.c.nextLong()) % 6) + 4;
                                        } else {
                                            arrayList.remove(op6Var2);
                                            i13--;
                                        }
                                    }
                                    if (op6Var2.a > op6Var2.b && i13 == arrayList.size() - i6) {
                                        gad gadVar3 = Utilities.c;
                                        if (Math.abs(gadVar3.nextInt(i14)) == 0) {
                                            i2 = i6;
                                            op6 op6Var3 = new op6();
                                            op6Var3.a = 0;
                                            op6Var3.c = currentTimeMillis;
                                            j2 = currentTimeMillis;
                                            op6Var3.b = Math.abs(((int) gadVar3.nextLong()) % 6) + i14;
                                            arrayList.add(op6Var3);
                                        } else {
                                            i2 = i6;
                                            j2 = currentTimeMillis;
                                        }
                                        min = Math.min(op6Var2.a, height + 1);
                                        max = Math.max(0, op6Var2.a - op6Var2.b);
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
                                                float i17 = Utilities.i(((f10 - ((op6Var2.a - max) / (op6Var2.b - 1))) * 0.8f) + f4, f10, 0.0f);
                                                np6 np6Var3 = ((np6[][]) iaVar2.g)[i12][max];
                                                ia iaVar3 = (ia) np6Var3.d;
                                                i3 = height;
                                                i4 = width;
                                                long j3 = np6Var3.a - j2;
                                                iaVar = iaVar2;
                                                if (j3 < j) {
                                                    float i18 = Utilities.i(1.0f - (j3 / f9), 1.0f, 0.0f);
                                                    Paint paint = (Paint) iaVar3.h;
                                                    Bitmap[] bitmapArr = (Bitmap[]) iaVar3.d;
                                                    i5 = i12;
                                                    paint.setAlpha((int) ig4.z(1.0f, i18, i17, 255.0f));
                                                    canvas.drawBitmap(bitmapArr[np6Var3.b], f11, f12, paint);
                                                    paint.setAlpha((int) (i17 * i18 * 255.0f));
                                                    canvas.drawBitmap(bitmapArr[np6Var3.c], f11, f12, paint);
                                                    paint.setAlpha(ds7.d4);
                                                    if (i18 >= 1.0f) {
                                                        np6Var3.b = np6Var3.c;
                                                        np6Var3.c = Math.abs(((int) Utilities.c.nextLong()) % 16);
                                                        np6Var3.a = j2 + Math.abs(((int) r2.nextLong()) % ds7.W4) + j;
                                                    }
                                                } else {
                                                    i5 = i12;
                                                    ((Paint) iaVar3.h).setAlpha((int) (i17 * 255.0f));
                                                    canvas.drawBitmap(((Bitmap[]) iaVar3.d)[np6Var3.b], f11, f12, (Paint) iaVar3.h);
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
                                min = Math.min(op6Var2.a, height + 1);
                                max = Math.max(0, op6Var2.a - op6Var2.b);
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
                    if (v0bVar != null) {
                        v0bVar.d(canvas);
                    } else if (suaVar != null) {
                        Paint paint2 = suaVar.c;
                        if (this.I != null) {
                            float i19 = Utilities.i(r3.getCurrentPosition() / this.I.getDuration(), 1.0f, 0.0f);
                            int i20 = (int) (i19 / 0.11111111f);
                            int i21 = i20 + 1;
                            float c = z00.c(i20, 0.11111111f, i19, 0.11111111f);
                            float[] fArr = V;
                            f3 = i21 < 10 ? (fArr[i21] * c) + ((1.0f - c) * fArr[i20]) : fArr[i20];
                        } else {
                            f3 = 0.2f;
                        }
                        suaVar.f = (((1.0f - Utilities.i(this.H / 0.1f, 1.0f, 0.0f)) * 0.9f) + 0.1f) * 150.0f * f3;
                        ArrayList arrayList2 = suaVar.e;
                        int o = lo2.o(wtb.w0(null, wtb.Qk, false), 80);
                        if (suaVar.g != o) {
                            suaVar.g = o;
                            paint2.setColor(o);
                        }
                        long currentTimeMillis2 = System.currentTimeMillis();
                        for (int i22 = 0; i22 < arrayList2.size(); i22++) {
                            rua ruaVar = (rua) arrayList2.get(i22);
                            sua suaVar2 = ruaVar.g;
                            float[] fArr2 = suaVar2.d;
                            int i23 = i22 << 2;
                            float f14 = ruaVar.a;
                            fArr2[i23] = f14;
                            fArr2[i23 + 1] = ruaVar.b;
                            fArr2[i23 + 2] = (ol.M(30.0f) * ruaVar.c) + f14;
                            fArr2[i23 + 3] = (ol.M(30.0f) * ruaVar.d) + ruaVar.b;
                            float M2 = ol.M(4.0f);
                            float f15 = suaVar2.h;
                            float f16 = (f15 / 660.0f) * M2 * suaVar2.f;
                            float f17 = (ruaVar.c * f16) + ruaVar.a;
                            ruaVar.a = f17;
                            float f18 = (ruaVar.d * f16) + ruaVar.b;
                            ruaVar.b = f18;
                            float f19 = ruaVar.f;
                            if (f19 != 1.0f) {
                                float f20 = (f15 / 200.0f) + f19;
                                ruaVar.f = f20;
                                if (f20 > 1.0f) {
                                    ruaVar.f = 1.0f;
                                }
                            }
                            if (currentTimeMillis2 > ruaVar.e || !suaVar.b.contains(f17, f18)) {
                                ruaVar.a(currentTimeMillis2, false);
                            }
                        }
                        canvas.drawLines(suaVar.d, paint2);
                    } else {
                        sj5 sj5Var = this.Q;
                        if (sj5Var != null) {
                            ArrayList arrayList3 = sj5Var.g;
                            System.currentTimeMillis();
                            int i24 = 0;
                            while (i24 < arrayList3.size()) {
                                rj5 rj5Var = (rj5) arrayList3.get(i24);
                                sj5 sj5Var2 = rj5Var.m;
                                Paint paint3 = sj5Var2.f;
                                float f21 = rj5Var.l;
                                if (f21 != 1.0f) {
                                    f2 = f5;
                                    float f22 = (sj5Var2.h / rj5Var.j) + f21;
                                    rj5Var.l = f22;
                                    if (f22 > 1.0f) {
                                        rj5Var.l = 1.0f;
                                    }
                                } else {
                                    f2 = f5;
                                }
                                if (rj5Var.f != null) {
                                    canvas.save();
                                    float pow2 = 1.0f - (((float) Math.pow(rj5Var.l - f2, d)) * 4.0f);
                                    float z2 = ttb.z(pow2, 0.4f, 0.7f, rj5Var.k / sj5Var2.b);
                                    float f23 = f13;
                                    cn9.n(rj5Var.i, f23, rj5Var.c, rj5Var.b - (rj5Var.h / f13), canvas);
                                    canvas.scale(z2, z2, rj5Var.h / f23, rj5Var.i / f23);
                                    paint3.setAlpha((int) (rj5Var.d * pow2));
                                    canvas.drawBitmap(rj5Var.f, 0.0f, 0.0f, paint3);
                                    canvas.restore();
                                }
                                if (rj5Var.l >= 1.0f) {
                                    rj5Var.a(i24, false);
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
                    rectF = ol.P;
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight() + this.N);
                } else {
                    rectF = ol.P;
                    rectF.set(measuredWidth, -f24, getMeasuredWidth() - measuredWidth, min2);
                }
                rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
                rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
                canvas.drawRoundRect(rectF, this.N + ol.M(3.0f), this.N + ol.M(3.0f), this.c);
                rectF.inset(ol.M(3.0f), ol.M(3.0f));
                float f25 = this.N;
                Paint paint4 = this.b;
                canvas.drawRoundRect(rectF, f25, f25, paint4);
                if (z) {
                    rectF.set(measuredWidth, getMeasuredHeight() - min2, getMeasuredWidth() - measuredWidth, getMeasuredHeight());
                } else {
                    rectF.set(measuredWidth, 0.0f, getMeasuredWidth() - measuredWidth, min2);
                }
                M = this.N - ol.M(3.0f);
                this.N = M;
                zu9Var = this.L;
                if (zu9Var != null && zu9Var.f != M) {
                    if (M <= 0.05f) {
                        i = 0;
                    }
                    Paint paint5 = zu9Var.c;
                    if (i == 0) {
                        paint5.setShader(zu9Var.d);
                    } else {
                        paint5.setShader(null);
                    }
                    zu9Var.f = M;
                    zu9Var.invalidateSelf();
                }
                ff1Var = this.M;
                if (ff1Var != null) {
                    ff1Var.b = this.N;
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
                    canvas.drawCircle(imageReceiver.r(), imageReceiver.M0 + ol.M(12.0f), ol.M(6.0f), paint4);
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
        rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
        rectF.inset(-ol.M(3.0f), -ol.M(3.0f));
        canvas.drawRoundRect(rectF, this.N + ol.M(3.0f), this.N + ol.M(3.0f), this.c);
        rectF.inset(ol.M(3.0f), ol.M(3.0f));
        float f252 = this.N;
        Paint paint42 = this.b;
        canvas.drawRoundRect(rectF, f252, f252, paint42);
        if (z) {
        }
        M = this.N - ol.M(3.0f);
        this.N = M;
        zu9Var = this.L;
        if (zu9Var != null) {
            if (M <= 0.05f) {
            }
            Paint paint52 = zu9Var.c;
            if (i == 0) {
            }
            zu9Var.f = M;
            zu9Var.invalidateSelf();
        }
        ff1Var = this.M;
        if (ff1Var != null) {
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
        ds7.f(this.s).b(this, ds7.Y1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        c();
        ds7.f(this.s).n(this, ds7.Y1);
        sj5 sj5Var = this.Q;
        if (sj5Var != null) {
            HashMap hashMap = sj5Var.c;
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((Bitmap) it.next()).recycle();
            }
            hashMap.clear();
            this.Q = null;
        }
        zm2 zm2Var = this.I;
        if (zm2Var != null) {
            this.U = zm2Var.getCurrentPosition();
            this.I.release(new rc((byte) 10));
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
            rectF = ol.P;
            rectF.set(measuredWidth2, -this.N, getMeasuredWidth() - measuredWidth2, min);
        } else {
            rectF = ol.P;
            rectF.set(measuredWidth2, getMeasuredHeight() - min, getMeasuredWidth() - measuredWidth2, getMeasuredHeight() + this.N);
        }
        if (this.T != measuredWidth) {
            this.T = measuredWidth;
            ia iaVar = this.R;
            if (iaVar != null) {
                RectF rectF2 = (RectF) iaVar.c;
                ((Rect) iaVar.e).set(0, 0, getMeasuredWidth(), getMeasuredHeight());
                rectF2.set(rectF);
                rectF2.inset(ol.M(16.0f), ol.M(16.0f));
            }
            v0b v0bVar = this.O;
            if (v0bVar != null) {
                RectF rectF3 = v0bVar.c;
                RectF rectF4 = v0bVar.a;
                byte b = this.w;
                if (b == 6 || b == 9 || b == 3 || b == 7 || b == 24 || b == 43 || b == 11 || b == 4) {
                    rectF4.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                    rectF4.inset(ol.M(30.0f), ol.M(30.0f));
                } else {
                    float width = (int) (rectF.width() * 0.4f);
                    rectF4.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
                    v0bVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                }
                v0bVar.f();
                rectF3.set(rectF);
                rectF3.inset(ol.M(10.0f), ol.M(10.0f));
            }
            sua suaVar = this.P;
            if (suaVar != null) {
                RectF rectF5 = suaVar.a;
                rectF5.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                suaVar.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                rectF5.inset(ol.M(100.0f), ol.M(100.0f));
                rectF5.offset(0.0f, getMeasuredHeight() * 0.1f);
                ArrayList arrayList = suaVar.e;
                long currentTimeMillis = System.currentTimeMillis();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((rua) arrayList.get(i5)).a(currentTimeMillis, true);
                }
            }
            sj5 sj5Var = this.Q;
            if (sj5Var != null) {
                sj5Var.d.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.e.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                this.Q.d.inset(ol.M(0.0f), getMeasuredHeight() * 0.1f);
                ArrayList arrayList2 = this.Q.g;
                System.currentTimeMillis();
                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                    ((rj5) arrayList2.get(i6)).a(i6, true);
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
        xlc xlcVar = this.J;
        xlcVar.invalidateOutline();
        if (this.d) {
            rectF = ol.P;
            rectF.set(f2, 0.0f, f - f2, min);
        } else {
            RectF rectF2 = ol.P;
            float f3 = size2;
            rectF2.set(f2, f3 - min, f - f2, f3);
            rectF = rectF2;
        }
        xlcVar.getLayoutParams().width = (int) rectF.width();
        xlcVar.getLayoutParams().height = (int) rectF.height();
        ((ViewGroup.MarginLayoutParams) xlcVar.getLayoutParams()).leftMargin = (int) rectF.left;
        ((ViewGroup.MarginLayoutParams) xlcVar.getLayoutParams()).topMargin = (int) rectF.top;
        super.onMeasure(i, i2);
    }

    @Override // tz7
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
            zm2 zm2Var = this.I;
            if (zm2Var != null) {
                this.U = zm2Var.getCurrentPosition();
                this.I.release(new rc((byte) 10));
                this.I = null;
            }
            imageReceiver.x0();
        }
    }
}
