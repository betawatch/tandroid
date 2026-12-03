// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.util.Log;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vt5 {
    public static final j63 B = new j63(0.0d, 0.5d, 0.0d, 1.0d);
    public t11 A;
    public final zf9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public bm8 g;
    public bm8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final lia s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final bm8[] m = new bm8[3];
    public final float[] u = new float[2];
    public final st5 y = new st5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [iia] */
    public vt5(zf9 zf9Var) {
        final byte b = 1;
        this.a = zf9Var;
        Context context = zf9Var.getContext();
        wl3 wl3Var = new wl3(this, (byte) 19);
        final lia liaVar = new lia();
        liaVar.b = new ArrayList();
        liaVar.c = new ArrayList();
        liaVar.i = null;
        final byte b2 = 0;
        liaVar.j = new AtomicBoolean(false);
        liaVar.k = new AtomicBoolean(false);
        liaVar.l = new Runnable() { // from class: iia
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                hia hiaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        lia liaVar2 = liaVar;
                        if (liaVar2.j.get()) {
                            return;
                        }
                        liaVar2.k.set(false);
                        liaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (liaVar2) {
                            if (liaVar2.b.size() < 8) {
                                liaVar2.j.set(false);
                            } else {
                                ArrayList f = lia.f(liaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((jia) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    jia jiaVar = (jia) f.get(i2 - 1);
                                    jia jiaVar2 = (jia) f.get(i2);
                                    jiaVar.getClass();
                                    d2 += jiaVar.a(jiaVar2.a, jiaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    jia jiaVar3 = (jia) f.get(i4);
                                    jia jiaVar4 = (jia) f.get(i3);
                                    jiaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = jiaVar3.a(jiaVar4.a, jiaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        jia jiaVar5 = new jia(((((jia) f.get(i3)).a - ((jia) f.get(i4)).a) * d6) + ((jia) f.get(i4)).a, ((((jia) f.get(i3)).b - ((jia) f.get(i4)).b) * d6) + ((jia) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(jiaVar5);
                                        f.add(i3, jiaVar5);
                                        d4 = 0.0d;
                                    } else {
                                        j = currentTimeMillis;
                                        arrayList = arrayList3;
                                        d4 = d5;
                                    }
                                    i3++;
                                    arrayList2 = arrayList;
                                    currentTimeMillis = j;
                                }
                                long j2 = currentTimeMillis;
                                ArrayList arrayList4 = arrayList2;
                                if (arrayList4.size() == 47) {
                                    arrayList4.add((jia) z00.g(1, f));
                                }
                                ArrayList f2 = lia.f(arrayList4);
                                jia b3 = lia.b(f2);
                                double atan2 = Math.atan2(b3.b - ((jia) f2.get(0)).b, b3.a - ((jia) f2.get(0)).a);
                                jia b4 = lia.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    jia jiaVar6 = (jia) f2.get(i5);
                                    double d7 = jiaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = jiaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    jiaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    jiaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                jia b5 = lia.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    jia jiaVar7 = (jia) f2.get(i6);
                                    jiaVar7.a += d14;
                                    jiaVar7.b += d15;
                                }
                                m36 a2 = lia.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    jia jiaVar8 = (jia) f2.get(i7);
                                    jiaVar8.a = (250.0d / d16) * jiaVar8.a;
                                    jiaVar8.b = (250.0d / d17) * jiaVar8.b;
                                }
                                jia b6 = lia.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < liaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((kia) liaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = lia.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = lia.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = lia.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = lia.d(f2, b6, arrayList5, d28);
                                            d = d28;
                                            d20 = d25;
                                            d25 = d29;
                                            d22 = d19;
                                            d19 = d24;
                                        }
                                        d24 = d;
                                    }
                                    double min = Math.min(d20, d25);
                                    if (min < d21) {
                                        i8 = ((kia) liaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / lia.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < s11.c.size() && arrayList4.size() >= 1) {
                                    hia hiaVar2 = new hia(s11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = lia.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            jia jiaVar9 = (jia) arrayList4.get(e2);
                                            jia jiaVar10 = (jia) arrayList4.get(e2 / 2);
                                            jia jiaVar11 = (jia) arrayList4.get(0);
                                            hiaVar2.b = (float) jiaVar9.a;
                                            hiaVar2.c = (float) jiaVar9.b;
                                            hiaVar2.i = (float) jiaVar10.a;
                                            hiaVar2.j = (float) jiaVar10.b;
                                            hiaVar2.d = (float) jiaVar11.a;
                                            hiaVar2.e = (float) jiaVar11.b;
                                            hiaVar2.k = 16.0f;
                                        }
                                    } else {
                                        jia b7 = lia.b(arrayList4);
                                        hiaVar2.b = (float) b7.a;
                                        hiaVar2.c = (float) b7.b;
                                        m36 a3 = lia.a(arrayList4);
                                        hiaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        hiaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = lia.e(1, arrayList4)) > 0) {
                                            jia jiaVar12 = (jia) arrayList4.get(e);
                                            hiaVar2.h = (float) Math.atan2(jiaVar12.b - hiaVar2.c, jiaVar12.a - hiaVar2.b);
                                        }
                                    }
                                    hiaVar = hiaVar2;
                                    if (d21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(hiaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(hiaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    ol.d3(new v76(liaVar2, hiaVar, i9, f2));
                                    liaVar2.j.set(false);
                                }
                                hiaVar = null;
                                if (d21.a) {
                                }
                                ol.d3(new v76(liaVar2, hiaVar, i9, f2));
                                liaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        lia liaVar3 = liaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                kia kiaVar = new kia();
                                kiaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (liaVar3.h && (string = liaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = liaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            kia kiaVar2 = new kia();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                kiaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    kiaVar2.b.add(new jia(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                kiaVar2.c = liaVar3.g.getInt("score" + (size + i), 0);
                                                liaVar3.c.add(kiaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    kiaVar.b.add(new jia((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                kiaVar.c = liaVar3.g.getInt("score" + liaVar3.c.size(), 0);
                                liaVar3.c.add(kiaVar);
                            }
                            if (liaVar3.h) {
                                split = string.split("\\|");
                                int size2 = liaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                }
            }
        };
        liaVar.f = context;
        liaVar.e = wl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        liaVar.g = sharedPreferences;
        liaVar.h = sharedPreferences.getBoolean("learning", false);
        liaVar.a = sharedPreferences.getInt("scoreall", 0);
        lia.m.postRunnable(new Runnable() { // from class: iia
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                hia hiaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        lia liaVar2 = liaVar;
                        if (liaVar2.j.get()) {
                            return;
                        }
                        liaVar2.k.set(false);
                        liaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (liaVar2) {
                            if (liaVar2.b.size() < 8) {
                                liaVar2.j.set(false);
                            } else {
                                ArrayList f = lia.f(liaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((jia) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    jia jiaVar = (jia) f.get(i2 - 1);
                                    jia jiaVar2 = (jia) f.get(i2);
                                    jiaVar.getClass();
                                    d2 += jiaVar.a(jiaVar2.a, jiaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    jia jiaVar3 = (jia) f.get(i4);
                                    jia jiaVar4 = (jia) f.get(i3);
                                    jiaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = jiaVar3.a(jiaVar4.a, jiaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        jia jiaVar5 = new jia(((((jia) f.get(i3)).a - ((jia) f.get(i4)).a) * d6) + ((jia) f.get(i4)).a, ((((jia) f.get(i3)).b - ((jia) f.get(i4)).b) * d6) + ((jia) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(jiaVar5);
                                        f.add(i3, jiaVar5);
                                        d4 = 0.0d;
                                    } else {
                                        j = currentTimeMillis;
                                        arrayList = arrayList3;
                                        d4 = d5;
                                    }
                                    i3++;
                                    arrayList2 = arrayList;
                                    currentTimeMillis = j;
                                }
                                long j2 = currentTimeMillis;
                                ArrayList arrayList4 = arrayList2;
                                if (arrayList4.size() == 47) {
                                    arrayList4.add((jia) z00.g(1, f));
                                }
                                ArrayList f2 = lia.f(arrayList4);
                                jia b3 = lia.b(f2);
                                double atan2 = Math.atan2(b3.b - ((jia) f2.get(0)).b, b3.a - ((jia) f2.get(0)).a);
                                jia b4 = lia.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    jia jiaVar6 = (jia) f2.get(i5);
                                    double d7 = jiaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = jiaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    jiaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    jiaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                jia b5 = lia.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    jia jiaVar7 = (jia) f2.get(i6);
                                    jiaVar7.a += d14;
                                    jiaVar7.b += d15;
                                }
                                m36 a2 = lia.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    jia jiaVar8 = (jia) f2.get(i7);
                                    jiaVar8.a = (250.0d / d16) * jiaVar8.a;
                                    jiaVar8.b = (250.0d / d17) * jiaVar8.b;
                                }
                                jia b6 = lia.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < liaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((kia) liaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = lia.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = lia.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = lia.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = lia.d(f2, b6, arrayList5, d28);
                                            d = d28;
                                            d20 = d25;
                                            d25 = d29;
                                            d22 = d19;
                                            d19 = d24;
                                        }
                                        d24 = d;
                                    }
                                    double min = Math.min(d20, d25);
                                    if (min < d21) {
                                        i8 = ((kia) liaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / lia.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < s11.c.size() && arrayList4.size() >= 1) {
                                    hia hiaVar2 = new hia(s11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = lia.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            jia jiaVar9 = (jia) arrayList4.get(e2);
                                            jia jiaVar10 = (jia) arrayList4.get(e2 / 2);
                                            jia jiaVar11 = (jia) arrayList4.get(0);
                                            hiaVar2.b = (float) jiaVar9.a;
                                            hiaVar2.c = (float) jiaVar9.b;
                                            hiaVar2.i = (float) jiaVar10.a;
                                            hiaVar2.j = (float) jiaVar10.b;
                                            hiaVar2.d = (float) jiaVar11.a;
                                            hiaVar2.e = (float) jiaVar11.b;
                                            hiaVar2.k = 16.0f;
                                        }
                                    } else {
                                        jia b7 = lia.b(arrayList4);
                                        hiaVar2.b = (float) b7.a;
                                        hiaVar2.c = (float) b7.b;
                                        m36 a3 = lia.a(arrayList4);
                                        hiaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        hiaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = lia.e(1, arrayList4)) > 0) {
                                            jia jiaVar12 = (jia) arrayList4.get(e);
                                            hiaVar2.h = (float) Math.atan2(jiaVar12.b - hiaVar2.c, jiaVar12.a - hiaVar2.b);
                                        }
                                    }
                                    hiaVar = hiaVar2;
                                    if (d21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(hiaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(hiaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    ol.d3(new v76(liaVar2, hiaVar, i9, f2));
                                    liaVar2.j.set(false);
                                }
                                hiaVar = null;
                                if (d21.a) {
                                }
                                ol.d3(new v76(liaVar2, hiaVar, i9, f2));
                                liaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        lia liaVar3 = liaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                kia kiaVar = new kia();
                                kiaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (liaVar3.h && (string = liaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = liaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            kia kiaVar2 = new kia();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                kiaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    kiaVar2.b.add(new jia(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                kiaVar2.c = liaVar3.g.getInt("score" + (size2 + i), 0);
                                                liaVar3.c.add(kiaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    kiaVar.b.add(new jia((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                kiaVar.c = liaVar3.g.getInt("score" + liaVar3.c.size(), 0);
                                liaVar3.c.add(kiaVar);
                            }
                            if (liaVar3.h) {
                                split = string.split("\\|");
                                int size22 = liaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = liaVar;
    }

    public final void a(p11 p11Var, boolean z, tf9 tf9Var) {
        yf9 yf9Var;
        if (this.l) {
            zf9 zf9Var = this.a;
            if (zf9Var.getPainting().G || this.g == null) {
                return;
            }
            t11 currentBrush = p11Var == null ? zf9Var.getCurrentBrush() : p11Var;
            if ((currentBrush instanceof o11) || (currentBrush instanceof q11)) {
                currentBrush = new r11();
            }
            t11 t11Var = currentBrush;
            this.l = false;
            if (t11Var instanceof p11) {
                zf9Var.getPainting().E = false;
            }
            m28 painting = zf9Var.getPainting();
            painting.f.f(new j28(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (yf9Var = zf9Var.a) != null) {
                yf9Var.E();
            }
            gsa gsaVar = zf9Var.getPainting().g;
            bm8 bm8Var = this.g;
            float a = yze.a((float) bm8Var.a, (float) bm8Var.b, 0.0f, 0.0f);
            bm8 bm8Var2 = this.g;
            float max = Math.max(a, yze.a((float) bm8Var2.a, (float) bm8Var2.b, gsaVar.a, 0.0f));
            bm8 bm8Var3 = this.g;
            float a2 = yze.a((float) bm8Var3.a, (float) bm8Var3.b, 0.0f, gsaVar.b);
            bm8 bm8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, yze.a((float) bm8Var4.a, (float) bm8Var4.b, gsaVar.a, gsaVar.b))) / 0.84f;
            ValueAnimator valueAnimator = this.r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r = null;
            }
            ValueAnimator valueAnimator2 = this.x;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.x = null;
            }
            bm8 bm8Var5 = this.g;
            bm8 bm8Var6 = new bm8(bm8Var5.a, bm8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new tw1(this, bm8Var6, t11Var, max2));
            this.x.addListener(new ut5(this, bm8Var6, max2, t11Var, z, tf9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(j63.h);
            this.x.start();
            if (z) {
                vx0.h.a();
            }
        }
    }

    public final void b(j68 j68Var) {
        zf9 zf9Var = this.a;
        int currentColor = zf9Var.getCurrentColor();
        float currentWeight = zf9Var.getCurrentWeight();
        t11 currentBrush = zf9Var.getCurrentBrush();
        j68Var.c = currentColor;
        j68Var.d = currentWeight;
        j68Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        j68Var.a = this.i;
        m28 painting = zf9Var.getPainting();
        boolean z = this.f;
        tt5 tt5Var = new tt5(this, j68Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new j27(painting, j68Var, z, z2, tt5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        bm8[] bm8VarArr = this.m;
        if (i <= 2) {
            bm8[] bm8VarArr2 = new bm8[i];
            System.arraycopy(bm8VarArr, 0, bm8VarArr2, 0, i);
            b(new j68(bm8VarArr2));
            return;
        }
        Vector vector = new Vector();
        bm8 bm8Var = bm8VarArr[0];
        bm8 bm8Var2 = bm8VarArr[1];
        bm8 bm8Var3 = bm8VarArr[2];
        if (bm8Var3 == null || bm8Var2 == null || bm8Var == null) {
            return;
        }
        bm8 b = bm8Var2.b(bm8Var);
        bm8 b2 = bm8Var3.b(bm8Var2);
        float f2 = 1.0f;
        int min = (int) Math.min(48.0d, Math.max(Math.floor(b.a(b2) / 1.0f), 24.0d));
        float f3 = 1.0f / min;
        int i2 = 0;
        float f4 = 0.0f;
        while (i2 < min) {
            float f5 = f2 - f4;
            double d = f5;
            float f6 = f3;
            double pow = Math.pow(d, 2.0d);
            int i3 = i2;
            double d2 = f4 * f4;
            double d3 = f5 * f5;
            double d4 = f4;
            double d5 = (b2.a * d2) + (bm8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (bm8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double S1 = ((((b2.c * d2) + ((bm8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * ol.S1(f, 1.0f, zze.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            bm8 bm8Var4 = new bm8(d5, d6, S1);
            if (this.c) {
                bm8Var4.d = true;
                this.c = false;
            }
            vector.add(bm8Var4);
            this.p += S1;
            this.q += 1.0d;
            f4 += f6;
            f2 = 1.0f;
            f3 = f6;
            i2 = i3 + 1;
        }
        if (z) {
            b2.d = true;
        }
        vector.add(b2);
        bm8[] bm8VarArr3 = new bm8[vector.size()];
        vector.toArray(bm8VarArr3);
        b(new j68(bm8VarArr3));
        System.arraycopy(bm8VarArr, 1, bm8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
