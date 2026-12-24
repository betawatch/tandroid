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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xw5 {
    public static final a73 B = new a73(0.0d, 0.5d, 0.0d, 1.0d);
    public b21 A;
    public final ml9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public ir8 g;
    public ir8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final goa s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final ir8[] m = new ir8[3];
    public final float[] u = new float[2];
    public final uw5 y = new uw5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [doa] */
    public xw5(ml9 ml9Var) {
        final byte b = 1;
        this.a = ml9Var;
        Context context = ml9Var.getContext();
        zh3 zh3Var = new zh3(this, (byte) 21);
        final goa goaVar = new goa();
        goaVar.b = new ArrayList();
        goaVar.c = new ArrayList();
        goaVar.i = null;
        final byte b2 = 0;
        goaVar.j = new AtomicBoolean(false);
        goaVar.k = new AtomicBoolean(false);
        goaVar.l = new Runnable() { // from class: doa
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                coa coaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        goa goaVar2 = goaVar;
                        if (goaVar2.j.get()) {
                            return;
                        }
                        goaVar2.k.set(false);
                        goaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (goaVar2) {
                            if (goaVar2.b.size() < 8) {
                                goaVar2.j.set(false);
                            } else {
                                ArrayList f = goa.f(goaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((eoa) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    eoa eoaVar = (eoa) f.get(i2 - 1);
                                    eoa eoaVar2 = (eoa) f.get(i2);
                                    eoaVar.getClass();
                                    d2 += eoaVar.a(eoaVar2.a, eoaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    eoa eoaVar3 = (eoa) f.get(i4);
                                    eoa eoaVar4 = (eoa) f.get(i3);
                                    eoaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = eoaVar3.a(eoaVar4.a, eoaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        eoa eoaVar5 = new eoa(((((eoa) f.get(i3)).a - ((eoa) f.get(i4)).a) * d6) + ((eoa) f.get(i4)).a, ((((eoa) f.get(i3)).b - ((eoa) f.get(i4)).b) * d6) + ((eoa) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(eoaVar5);
                                        f.add(i3, eoaVar5);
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
                                    arrayList4.add((eoa) o40.h(1, f));
                                }
                                ArrayList f2 = goa.f(arrayList4);
                                eoa b3 = goa.b(f2);
                                double atan2 = Math.atan2(b3.b - ((eoa) f2.get(0)).b, b3.a - ((eoa) f2.get(0)).a);
                                eoa b4 = goa.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    eoa eoaVar6 = (eoa) f2.get(i5);
                                    double d7 = eoaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = eoaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    eoaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    eoaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                eoa b5 = goa.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    eoa eoaVar7 = (eoa) f2.get(i6);
                                    eoaVar7.a += d14;
                                    eoaVar7.b += d15;
                                }
                                r66 a2 = goa.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    eoa eoaVar8 = (eoa) f2.get(i7);
                                    eoaVar8.a = (250.0d / d16) * eoaVar8.a;
                                    eoaVar8.b = (250.0d / d17) * eoaVar8.b;
                                }
                                eoa b6 = goa.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < goaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((foa) goaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = goa.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = goa.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = goa.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = goa.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((foa) goaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / goa.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < a21.c.size() && arrayList4.size() >= 1) {
                                    coa coaVar2 = new coa(a21.o(i11));
                                    if (i11 == 4) {
                                        int e2 = goa.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            eoa eoaVar9 = (eoa) arrayList4.get(e2);
                                            eoa eoaVar10 = (eoa) arrayList4.get(e2 / 2);
                                            eoa eoaVar11 = (eoa) arrayList4.get(0);
                                            coaVar2.b = (float) eoaVar9.a;
                                            coaVar2.c = (float) eoaVar9.b;
                                            coaVar2.i = (float) eoaVar10.a;
                                            coaVar2.j = (float) eoaVar10.b;
                                            coaVar2.d = (float) eoaVar11.a;
                                            coaVar2.e = (float) eoaVar11.b;
                                            coaVar2.k = 16.0f;
                                        }
                                    } else {
                                        eoa b7 = goa.b(arrayList4);
                                        coaVar2.b = (float) b7.a;
                                        coaVar2.c = (float) b7.b;
                                        r66 a3 = goa.a(arrayList4);
                                        coaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        coaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = goa.e(1, arrayList4)) > 0) {
                                            eoa eoaVar12 = (eoa) arrayList4.get(e);
                                            coaVar2.h = (float) Math.atan2(eoaVar12.b - coaVar2.c, eoaVar12.a - coaVar2.b);
                                        }
                                    }
                                    coaVar = coaVar2;
                                    if (l21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(coaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(coaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.g3(new cb6(goaVar2, coaVar, i9, f2));
                                    goaVar2.j.set(false);
                                }
                                coaVar = null;
                                if (l21.a) {
                                }
                                bm.g3(new cb6(goaVar2, coaVar, i9, f2));
                                goaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        goa goaVar3 = goaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                foa foaVar = new foa();
                                foaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (goaVar3.h && (string = goaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = goaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            foa foaVar2 = new foa();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                foaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    foaVar2.b.add(new eoa(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                foaVar2.c = goaVar3.g.getInt("score" + (size + i), 0);
                                                goaVar3.c.add(foaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    foaVar.b.add(new eoa((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                foaVar.c = goaVar3.g.getInt("score" + goaVar3.c.size(), 0);
                                goaVar3.c.add(foaVar);
                            }
                            if (goaVar3.h) {
                                split = string.split("\\|");
                                int size2 = goaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                }
            }
        };
        goaVar.f = context;
        goaVar.e = zh3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        goaVar.g = sharedPreferences;
        goaVar.h = sharedPreferences.getBoolean("learning", false);
        goaVar.a = sharedPreferences.getInt("scoreall", 0);
        goa.m.postRunnable(new Runnable() { // from class: doa
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                coa coaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        goa goaVar2 = goaVar;
                        if (goaVar2.j.get()) {
                            return;
                        }
                        goaVar2.k.set(false);
                        goaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (goaVar2) {
                            if (goaVar2.b.size() < 8) {
                                goaVar2.j.set(false);
                            } else {
                                ArrayList f = goa.f(goaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((eoa) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    eoa eoaVar = (eoa) f.get(i2 - 1);
                                    eoa eoaVar2 = (eoa) f.get(i2);
                                    eoaVar.getClass();
                                    d2 += eoaVar.a(eoaVar2.a, eoaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    eoa eoaVar3 = (eoa) f.get(i4);
                                    eoa eoaVar4 = (eoa) f.get(i3);
                                    eoaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = eoaVar3.a(eoaVar4.a, eoaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        eoa eoaVar5 = new eoa(((((eoa) f.get(i3)).a - ((eoa) f.get(i4)).a) * d6) + ((eoa) f.get(i4)).a, ((((eoa) f.get(i3)).b - ((eoa) f.get(i4)).b) * d6) + ((eoa) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(eoaVar5);
                                        f.add(i3, eoaVar5);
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
                                    arrayList4.add((eoa) o40.h(1, f));
                                }
                                ArrayList f2 = goa.f(arrayList4);
                                eoa b3 = goa.b(f2);
                                double atan2 = Math.atan2(b3.b - ((eoa) f2.get(0)).b, b3.a - ((eoa) f2.get(0)).a);
                                eoa b4 = goa.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    eoa eoaVar6 = (eoa) f2.get(i5);
                                    double d7 = eoaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = eoaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    eoaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    eoaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                eoa b5 = goa.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    eoa eoaVar7 = (eoa) f2.get(i6);
                                    eoaVar7.a += d14;
                                    eoaVar7.b += d15;
                                }
                                r66 a2 = goa.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    eoa eoaVar8 = (eoa) f2.get(i7);
                                    eoaVar8.a = (250.0d / d16) * eoaVar8.a;
                                    eoaVar8.b = (250.0d / d17) * eoaVar8.b;
                                }
                                eoa b6 = goa.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < goaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((foa) goaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = goa.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = goa.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = goa.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = goa.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((foa) goaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / goa.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < a21.c.size() && arrayList4.size() >= 1) {
                                    coa coaVar2 = new coa(a21.o(i11));
                                    if (i11 == 4) {
                                        int e2 = goa.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            eoa eoaVar9 = (eoa) arrayList4.get(e2);
                                            eoa eoaVar10 = (eoa) arrayList4.get(e2 / 2);
                                            eoa eoaVar11 = (eoa) arrayList4.get(0);
                                            coaVar2.b = (float) eoaVar9.a;
                                            coaVar2.c = (float) eoaVar9.b;
                                            coaVar2.i = (float) eoaVar10.a;
                                            coaVar2.j = (float) eoaVar10.b;
                                            coaVar2.d = (float) eoaVar11.a;
                                            coaVar2.e = (float) eoaVar11.b;
                                            coaVar2.k = 16.0f;
                                        }
                                    } else {
                                        eoa b7 = goa.b(arrayList4);
                                        coaVar2.b = (float) b7.a;
                                        coaVar2.c = (float) b7.b;
                                        r66 a3 = goa.a(arrayList4);
                                        coaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        coaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = goa.e(1, arrayList4)) > 0) {
                                            eoa eoaVar12 = (eoa) arrayList4.get(e);
                                            coaVar2.h = (float) Math.atan2(eoaVar12.b - coaVar2.c, eoaVar12.a - coaVar2.b);
                                        }
                                    }
                                    coaVar = coaVar2;
                                    if (l21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(coaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(coaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    bm.g3(new cb6(goaVar2, coaVar, i9, f2));
                                    goaVar2.j.set(false);
                                }
                                coaVar = null;
                                if (l21.a) {
                                }
                                bm.g3(new cb6(goaVar2, coaVar, i9, f2));
                                goaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        goa goaVar3 = goaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                foa foaVar = new foa();
                                foaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (goaVar3.h && (string = goaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = goaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            foa foaVar2 = new foa();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                foaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    foaVar2.b.add(new eoa(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                foaVar2.c = goaVar3.g.getInt("score" + (size2 + i), 0);
                                                goaVar3.c.add(foaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    foaVar.b.add(new eoa((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                foaVar.c = goaVar3.g.getInt("score" + goaVar3.c.size(), 0);
                                goaVar3.c.add(foaVar);
                            }
                            if (goaVar3.h) {
                                split = string.split("\\|");
                                int size22 = goaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            zf4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = goaVar;
    }

    public final void a(x11 x11Var, boolean z, gl9 gl9Var) {
        ll9 ll9Var;
        if (this.l) {
            ml9 ml9Var = this.a;
            if (ml9Var.getPainting().G || this.g == null) {
                return;
            }
            b21 currentBrush = x11Var == null ? ml9Var.getCurrentBrush() : x11Var;
            if ((currentBrush instanceof w11) || (currentBrush instanceof y11)) {
                currentBrush = new z11();
            }
            b21 b21Var = currentBrush;
            this.l = false;
            if (b21Var instanceof x11) {
                ml9Var.getPainting().E = false;
            }
            v78 painting = ml9Var.getPainting();
            painting.f.f(new s78(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (ll9Var = ml9Var.a) != null) {
                ll9Var.v0();
            }
            jya jyaVar = ml9Var.getPainting().g;
            ir8 ir8Var = this.g;
            float a = s7f.a((float) ir8Var.a, (float) ir8Var.b, 0.0f, 0.0f);
            ir8 ir8Var2 = this.g;
            float max = Math.max(a, s7f.a((float) ir8Var2.a, (float) ir8Var2.b, jyaVar.a, 0.0f));
            ir8 ir8Var3 = this.g;
            float a2 = s7f.a((float) ir8Var3.a, (float) ir8Var3.b, 0.0f, jyaVar.b);
            ir8 ir8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, s7f.a((float) ir8Var4.a, (float) ir8Var4.b, jyaVar.a, jyaVar.b))) / 0.84f;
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
            ir8 ir8Var5 = this.g;
            ir8 ir8Var6 = new ir8(ir8Var5.a, ir8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new tw1(this, ir8Var6, b21Var, max2));
            this.x.addListener(new ww5(this, ir8Var6, max2, b21Var, z, gl9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(a73.h);
            this.x.start();
            if (z) {
                cy0.h.a();
            }
        }
    }

    public final void b(rb8 rb8Var) {
        ml9 ml9Var = this.a;
        int currentColor = ml9Var.getCurrentColor();
        float currentWeight = ml9Var.getCurrentWeight();
        b21 currentBrush = ml9Var.getCurrentBrush();
        rb8Var.c = currentColor;
        rb8Var.d = currentWeight;
        rb8Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        rb8Var.a = this.i;
        v78 painting = ml9Var.getPainting();
        boolean z = this.f;
        vw5 vw5Var = new vw5(this, rb8Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new w57(painting, rb8Var, z, z2, vw5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        ir8[] ir8VarArr = this.m;
        if (i <= 2) {
            ir8[] ir8VarArr2 = new ir8[i];
            System.arraycopy(ir8VarArr, 0, ir8VarArr2, 0, i);
            b(new rb8(ir8VarArr2));
            return;
        }
        Vector vector = new Vector();
        ir8 ir8Var = ir8VarArr[0];
        ir8 ir8Var2 = ir8VarArr[1];
        ir8 ir8Var3 = ir8VarArr[2];
        if (ir8Var3 == null || ir8Var2 == null || ir8Var == null) {
            return;
        }
        ir8 b = ir8Var2.b(ir8Var);
        ir8 b2 = ir8Var3.b(ir8Var2);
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
            double d5 = (b2.a * d2) + (ir8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (ir8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double V1 = ((((b2.c * d2) + ((ir8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * bm.V1(f, 1.0f, t7f.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            ir8 ir8Var4 = new ir8(d5, d6, V1);
            if (this.c) {
                ir8Var4.d = true;
                this.c = false;
            }
            vector.add(ir8Var4);
            this.p += V1;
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
        ir8[] ir8VarArr3 = new ir8[vector.size()];
        vector.toArray(ir8VarArr3);
        b(new rb8(ir8VarArr3));
        System.arraycopy(ir8VarArr, 1, ir8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
