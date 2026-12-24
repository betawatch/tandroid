// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class vb2 {
    public static volatile int c;
    public static boolean d;
    public static long e;
    public static TextPaint f;
    public static Paint g;
    public static final ArrayList a = new ArrayList(2);
    public static final WeakHashMap b = new WeakHashMap();
    public static final RectF h = new RectF();

    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(View view, Canvas canvas, int i, fi7 fi7Var, ho hoVar, ImageReceiver imageReceiver, int i2) {
        ArrayList arrayList;
        String str;
        ub2 ub2Var;
        nrb nrbVar;
        StaticLayout staticLayout;
        orb orbVar;
        File file;
        Uri d2;
        orb i3;
        if (canvas == null || fi7Var == null || imageReceiver == null) {
            e(view);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        int o = yxa.o();
        int i4 = o == 0 ? 0 : o == 2 ? 2 : 1;
        if (i4 > 0) {
            if (uptimeMillis - e >= 2000) {
                e = uptimeMillis;
                try {
                    PowerManager powerManager = (PowerManager) a.b.getSystemService("power");
                    d = powerManager != null && powerManager.isPowerSaveMode();
                } catch (Throwable unused) {
                    d = false;
                }
            }
            if (!d && o2d.c() && DictationAsr.U(i) && DictationAsr.s() && imageReceiver.Q0 >= cn.M(140.0f) && imageReceiver.R0 >= cn.M(100.0f)) {
                if (hoVar.s()) {
                    TLRPC.Document I0 = fi7Var.I0();
                    long j = I0 != null ? I0.id : 0L;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    sb.append("|");
                    byte b2 = 1;
                    sb.append(fi7.E0(fi7Var.k));
                    sb.append("|");
                    sb.append(fi7Var.i1());
                    sb.append("|");
                    sb.append(j);
                    String sb2 = sb.toString();
                    int i5 = 0;
                    while (true) {
                        arrayList = a;
                        str = null;
                        if (i5 >= arrayList.size()) {
                            ub2Var = null;
                            break;
                        }
                        ub2Var = (ub2) arrayList.get(i5);
                        int i6 = i5;
                        if (ub2Var.a == view) {
                            break;
                        } else {
                            i5 = i6 + 1;
                        }
                    }
                    if (ub2Var != null && !sb2.equals(ub2Var.b)) {
                        e(view);
                        ub2Var = null;
                    }
                    if (ub2Var == null) {
                        if (!hoVar.f0 || c > 0) {
                            return;
                        }
                        WeakHashMap weakHashMap = b;
                        tb2 tb2Var = (tb2) weakHashMap.get(view);
                        if (tb2Var != null && sb2.equals(tb2Var.a)) {
                            long j2 = j;
                            if (uptimeMillis - tb2Var.c <= 350) {
                                tb2Var.c = uptimeMillis;
                                if (uptimeMillis - tb2Var.b < 350) {
                                    return;
                                }
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    ub2 ub2Var2 = (ub2) arrayList.get(size);
                                    if (!ub2Var2.a.isAttachedToWindow() || uptimeMillis - ub2Var2.h > 1500) {
                                        ((ub2) arrayList.remove(size)).a();
                                    }
                                }
                                if (a.size() >= i4) {
                                    return;
                                }
                                try {
                                    file = hoVar.K;
                                } catch (Throwable unused2) {
                                }
                                if (b(file)) {
                                    long[] jArr = qrb.L;
                                    i3 = new s8b(file.getAbsolutePath(), file, b2);
                                } else {
                                    ok4.I(i);
                                    byte b3 = 1;
                                    File P = ok4.P(fi7Var.k, false, true);
                                    if (b(P)) {
                                        long[] jArr2 = qrb.L;
                                        i3 = new s8b(P.getAbsolutePath(), P, b3);
                                    } else {
                                        if (I0 != null && fi7Var.B() && (d2 = bm4.d(i, fi7Var, I0)) != null) {
                                            i3 = qrb.i(d2);
                                        }
                                        orbVar = null;
                                        if (orbVar != null) {
                                            return;
                                        }
                                        b.remove(view);
                                        long max = Math.max(0, hoVar.o());
                                        ub2Var = new ub2(view, sb2);
                                        ub2Var.g = max;
                                        StringBuilder p = j19.p("Dictation: captions: autoplay bind ", sb2, " (");
                                        p.append(orbVar.d() ? "tg" : "file");
                                        p.append("), active=");
                                        ArrayList arrayList2 = a;
                                        p.append(arrayList2.size() + 1);
                                        tk4.b(p.toString());
                                        qrb qrbVar = new qrb(orbVar, new af1((Object) ub2Var, (byte) 22), o2d.b(fi7Var, j2), new sb2(i, fi7Var, j2, (byte) 0), new jr1(ub2Var, r1, view, (byte) 13));
                                        ub2Var.c = qrbVar;
                                        qrb[] qrbVarArr = {qrbVar};
                                        qrbVar.d = 0;
                                        qrbVar.g = DictationAsr.y(i, fi7.E0(fi7Var.k), fi7Var);
                                        n2d n2dVar = !o2d.d(fi7Var, j2) ? null : new n2d(et7.a0(i), fi7.E0(fi7Var.k), fi7Var.i1(), j2);
                                        if (n2dVar != null) {
                                            ub2Var.c.s(n2dVar);
                                        }
                                        arrayList2.add(ub2Var);
                                    }
                                }
                                orbVar = i3;
                                if (orbVar != null) {
                                }
                            }
                        }
                        tb2 tb2Var2 = new tb2();
                        tb2Var2.a = sb2;
                        tb2Var2.b = uptimeMillis;
                        tb2Var2.c = uptimeMillis;
                        weakHashMap.put(view, tb2Var2);
                        return;
                    }
                    ub2Var.h = uptimeMillis;
                    ub2Var.g = Math.max(0, hoVar.o());
                    if (f == null) {
                        TextPaint textPaint = new TextPaint(1);
                        f = textPaint;
                        textPaint.setColor(-1);
                        f.setTextSize(cn.M(12.5f));
                        f.setTypeface(cn.o());
                    }
                    if (g == null) {
                        Paint paint = new Paint(1);
                        g = paint;
                        paint.setColor(-2013265920);
                    }
                    float max2 = Math.max(cn.M(60.0f), imageReceiver.Q0 - cn.M(32.0f));
                    if (ub2Var.c != null) {
                        if (Math.abs(max2 - ub2Var.i) > cn.M(4.0f)) {
                            ub2Var.i = max2;
                            ub2Var.c.r(new if1(new TextPaint(f), (byte) 1), 0.96f * max2, 2);
                        }
                        if (ub2Var.e) {
                            ub2Var.c.m(ub2Var.g);
                        }
                    }
                    ArrayList arrayList3 = ub2Var.d;
                    if (arrayList3 != null) {
                        long j3 = ub2Var.g;
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            nrbVar = (nrb) arrayList3.get(i7);
                            if (j3 >= nrbVar.a && j3 < nrbVar.b) {
                                break;
                            }
                        }
                    }
                    nrbVar = null;
                    if (nrbVar != null && !TextUtils.isEmpty(nrbVar.c)) {
                        str = nrbVar.c.toString().trim();
                    }
                    String str2 = str;
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    if (!isEmpty && !ub2Var.f) {
                        ub2Var.f = true;
                        String a2 = o2d.a(i, fi7Var);
                        if (a2 != null) {
                            LinkedHashSet linkedHashSet = o2d.l;
                            synchronized (linkedHashSet) {
                                linkedHashSet.remove(a2);
                                linkedHashSet.add(a2);
                                while (true) {
                                    LinkedHashSet linkedHashSet2 = o2d.l;
                                    if (linkedHashSet2.size() <= 16) {
                                        break;
                                    }
                                    Iterator it = linkedHashSet2.iterator();
                                    it.next();
                                    it.remove();
                                }
                            }
                        }
                    }
                    float min = Math.min(50L, Math.max(0L, uptimeMillis - ub2Var.n));
                    ub2Var.n = uptimeMillis;
                    float f2 = ub2Var.m;
                    float f3 = 0.0f;
                    if (isEmpty) {
                        ub2Var.m = ds1.v(min, 180.0f, f2, 0.0f);
                    } else {
                        ub2Var.m = yz6.A(min, 120.0f, f2, 1.0f);
                        if (!TextUtils.equals(str2, ub2Var.j) || Math.abs(max2 - ub2Var.k) > cn.M(2.0f)) {
                            ub2Var.j = str2;
                            ub2Var.k = max2;
                            ub2Var.l = StaticLayout.Builder.obtain(str2, 0, str2.length(), f, (int) Math.ceil(max2)).setAlignment(Layout.Alignment.ALIGN_CENTER).setIncludePad(false).setMaxLines(3).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(2).setHyphenationFrequency(0).build();
                        }
                    }
                    if (ub2Var.m <= 0.01f || (staticLayout = ub2Var.l) == null) {
                        return;
                    }
                    int min2 = Math.min(staticLayout.getLineCount(), 3);
                    for (int i8 = 0; i8 < min2; i8++) {
                        f3 = Math.max(f3, staticLayout.getLineWidth(i8));
                    }
                    int lineBottom = staticLayout.getLineBottom(min2 - 1);
                    float M = cn.M(8.0f);
                    float M2 = cn.M(4.0f);
                    float min3 = Math.min(imageReceiver.Q0 - cn.M(16.0f), (M * 2.0f) + f3);
                    float f4 = (2.0f * M2) + lineBottom;
                    float f5 = (imageReceiver.Q0 * 0.5f) + imageReceiver.O0;
                    float M3 = (imageReceiver.P0 + imageReceiver.R0) - cn.M(i2);
                    float f6 = M3 - f4;
                    if (f6 >= imageReceiver.P0 + cn.M(4.0f)) {
                        RectF rectF = h;
                        float f7 = min3 * 0.5f;
                        rectF.set(f5 - f7, f6, f7 + f5, M3);
                        int save = canvas.save();
                        float f8 = imageReceiver.O0;
                        float f9 = imageReceiver.P0;
                        canvas.clipRect(f8, f9, imageReceiver.Q0 + f8, imageReceiver.R0 + f9);
                        int alpha = g.getAlpha();
                        int alpha2 = f.getAlpha();
                        g.setAlpha(Utilities.j((int) (ub2Var.m * 136.0f), j38.d4, 0));
                        f.setAlpha(Utilities.j((int) (ub2Var.m * 255.0f), j38.d4, 0));
                        canvas.drawRoundRect(rectF, cn.M(7.0f), cn.M(7.0f), g);
                        canvas.translate(f5 - (staticLayout.getWidth() * 0.5f), f6 + M2);
                        staticLayout.draw(canvas);
                        g.setAlpha(alpha);
                        f.setAlpha(alpha2);
                        canvas.restoreToCount(save);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e(view);
    }

    public static boolean b(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            String name = file.getName();
            if (!name.endsWith(".temp") && !name.endsWith(".preload")) {
                return true;
            }
        }
        return false;
    }

    public static void c(boolean z) {
        int i = c;
        if (z) {
            c = i + 1;
        } else {
            c = Math.max(0, i - 1);
        }
    }

    public static void d() {
        b.clear();
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ub2 ub2Var = (ub2) arrayList.remove(size);
            ub2Var.a();
            View view = ub2Var.a;
            if (view.isAttachedToWindow()) {
                view.invalidate();
            }
        }
    }

    public static void e(View view) {
        b.remove(view);
        ArrayList arrayList = a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((ub2) arrayList.get(size)).a == view) {
                ((ub2) arrayList.remove(size)).a();
            }
        }
    }
}
