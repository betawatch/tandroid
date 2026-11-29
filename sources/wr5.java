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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wr5 {
    public static final r53 B = new r53(0.0d, 0.5d, 0.0d, 1.0d);
    public v11 A;
    public final hd9 a;
    public boolean b;
    public boolean c;
    public long d;
    public boolean e;
    public boolean f;
    public hj8 g;
    public hj8 h;
    public double i;
    public boolean j;
    public float k;
    public boolean l;
    public int n;
    public int o;
    public double p;
    public double q;
    public ValueAnimator r;
    public final qfa s;
    public Matrix t;
    public long v;
    public float w;
    public ValueAnimator x;
    public boolean z;
    public final hj8[] m = new hj8[3];
    public final float[] u = new float[2];
    public final tr5 y = new tr5(this, (byte) 1);

    /* JADX WARN: Type inference failed for: r3v6, types: [nfa] */
    public wr5(hd9 hd9Var) {
        final byte b = 1;
        this.a = hd9Var;
        Context context = hd9Var.getContext();
        gl3 gl3Var = new gl3(this, (byte) 19);
        final qfa qfaVar = new qfa();
        qfaVar.b = new ArrayList();
        qfaVar.c = new ArrayList();
        qfaVar.i = null;
        final byte b2 = 0;
        qfaVar.j = new AtomicBoolean(false);
        qfaVar.k = new AtomicBoolean(false);
        qfaVar.l = new Runnable() { // from class: nfa
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                mfa mfaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b2) {
                    case 0:
                        qfa qfaVar2 = qfaVar;
                        if (qfaVar2.j.get()) {
                            return;
                        }
                        qfaVar2.k.set(false);
                        qfaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (qfaVar2) {
                            if (qfaVar2.b.size() < 8) {
                                qfaVar2.j.set(false);
                            } else {
                                ArrayList f = qfa.f(qfaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((ofa) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    ofa ofaVar = (ofa) f.get(i2 - 1);
                                    ofa ofaVar2 = (ofa) f.get(i2);
                                    ofaVar.getClass();
                                    d2 += ofaVar.a(ofaVar2.a, ofaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    ofa ofaVar3 = (ofa) f.get(i4);
                                    ofa ofaVar4 = (ofa) f.get(i3);
                                    ofaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = ofaVar3.a(ofaVar4.a, ofaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        ofa ofaVar5 = new ofa(((((ofa) f.get(i3)).a - ((ofa) f.get(i4)).a) * d6) + ((ofa) f.get(i4)).a, ((((ofa) f.get(i3)).b - ((ofa) f.get(i4)).b) * d6) + ((ofa) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(ofaVar5);
                                        f.add(i3, ofaVar5);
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
                                    arrayList4.add((ofa) b10.g(1, f));
                                }
                                ArrayList f2 = qfa.f(arrayList4);
                                ofa b3 = qfa.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ofa) f2.get(0)).b, b3.a - ((ofa) f2.get(0)).a);
                                ofa b4 = qfa.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    ofa ofaVar6 = (ofa) f2.get(i5);
                                    double d7 = ofaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = ofaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    ofaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    ofaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                ofa b5 = qfa.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    ofa ofaVar7 = (ofa) f2.get(i6);
                                    ofaVar7.a += d14;
                                    ofaVar7.b += d15;
                                }
                                m16 a2 = qfa.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    ofa ofaVar8 = (ofa) f2.get(i7);
                                    ofaVar8.a = (250.0d / d16) * ofaVar8.a;
                                    ofaVar8.b = (250.0d / d17) * ofaVar8.b;
                                }
                                ofa b6 = qfa.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < qfaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((pfa) qfaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = qfa.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = qfa.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = qfa.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = qfa.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((pfa) qfaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / qfa.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < u11.c.size() && arrayList4.size() >= 1) {
                                    mfa mfaVar2 = new mfa(u11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = qfa.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ofa ofaVar9 = (ofa) arrayList4.get(e2);
                                            ofa ofaVar10 = (ofa) arrayList4.get(e2 / 2);
                                            ofa ofaVar11 = (ofa) arrayList4.get(0);
                                            mfaVar2.b = (float) ofaVar9.a;
                                            mfaVar2.c = (float) ofaVar9.b;
                                            mfaVar2.i = (float) ofaVar10.a;
                                            mfaVar2.j = (float) ofaVar10.b;
                                            mfaVar2.d = (float) ofaVar11.a;
                                            mfaVar2.e = (float) ofaVar11.b;
                                            mfaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ofa b7 = qfa.b(arrayList4);
                                        mfaVar2.b = (float) b7.a;
                                        mfaVar2.c = (float) b7.b;
                                        m16 a3 = qfa.a(arrayList4);
                                        mfaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        mfaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = qfa.e(1, arrayList4)) > 0) {
                                            ofa ofaVar12 = (ofa) arrayList4.get(e);
                                            mfaVar2.h = (float) Math.atan2(ofaVar12.b - mfaVar2.c, ofaVar12.a - mfaVar2.b);
                                        }
                                    }
                                    mfaVar = mfaVar2;
                                    if (f21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(mfaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(mfaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    hm.c3(new v56(qfaVar2, mfaVar, i9, f2));
                                    qfaVar2.j.set(false);
                                }
                                mfaVar = null;
                                if (f21.a) {
                                }
                                hm.c3(new v56(qfaVar2, mfaVar, i9, f2));
                                qfaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        qfa qfaVar3 = qfaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                pfa pfaVar = new pfa();
                                pfaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (qfaVar3.h && (string = qfaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size = qfaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            pfa pfaVar2 = new pfa();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                pfaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    pfaVar2.b.add(new ofa(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                pfaVar2.c = qfaVar3.g.getInt("score" + (size + i), 0);
                                                qfaVar3.c.add(pfaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    pfaVar.b.add(new ofa((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                pfaVar.c = qfaVar3.g.getInt("score" + qfaVar3.c.size(), 0);
                                qfaVar3.c.add(pfaVar);
                            }
                            if (qfaVar3.h) {
                                split = string.split("\\|");
                                int size2 = qfaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                            return;
                        }
                }
            }
        };
        qfaVar.f = context;
        qfaVar.e = gl3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("shapedetector_conf", 0);
        qfaVar.g = sharedPreferences;
        qfaVar.h = sharedPreferences.getBoolean("learning", false);
        qfaVar.a = sharedPreferences.getInt("scoreall", 0);
        qfa.m.postRunnable(new Runnable() { // from class: nfa
            /* JADX WARN: Removed duplicated region for block: B:133:0x042c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: Exception -> 0x0101, TryCatch #1 {Exception -> 0x0101, blocks: (B:5:0x000c, B:6:0x0018, B:8:0x001f, B:12:0x0045, B:14:0x0062, B:16:0x0085, B:18:0x0089, B:20:0x0094, B:21:0x00a1, B:23:0x00a4, B:25:0x00b5, B:26:0x00be, B:28:0x00c1, B:30:0x00dc, B:32:0x00fa, B:35:0x00fd), top: B:4:0x000c }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                mfa mfaVar;
                int e;
                double d;
                long j;
                ArrayList arrayList;
                String string;
                String[] split;
                int i;
                switch (b) {
                    case 0:
                        qfa qfaVar2 = qfaVar;
                        if (qfaVar2.j.get()) {
                            return;
                        }
                        qfaVar2.k.set(false);
                        qfaVar2.j.set(true);
                        long currentTimeMillis = System.currentTimeMillis();
                        synchronized (qfaVar2) {
                            if (qfaVar2.b.size() < 8) {
                                qfaVar2.j.set(false);
                            } else {
                                ArrayList f = qfa.f(qfaVar2.b);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add((ofa) f.get(0));
                                double d2 = 0.0d;
                                for (int i2 = 1; i2 < f.size(); i2++) {
                                    ofa ofaVar = (ofa) f.get(i2 - 1);
                                    ofa ofaVar2 = (ofa) f.get(i2);
                                    ofaVar.getClass();
                                    d2 += ofaVar.a(ofaVar2.a, ofaVar2.b);
                                }
                                double d3 = d2 / 47.0d;
                                int i3 = 1;
                                double d4 = 0.0d;
                                while (i3 < f.size()) {
                                    int i4 = i3 - 1;
                                    ofa ofaVar3 = (ofa) f.get(i4);
                                    ofa ofaVar4 = (ofa) f.get(i3);
                                    ofaVar3.getClass();
                                    ArrayList arrayList3 = arrayList2;
                                    double a = ofaVar3.a(ofaVar4.a, ofaVar4.b);
                                    double d5 = d4 + a;
                                    if (d5 >= d3) {
                                        double d6 = (d3 - d4) / a;
                                        j = currentTimeMillis;
                                        ofa ofaVar5 = new ofa(((((ofa) f.get(i3)).a - ((ofa) f.get(i4)).a) * d6) + ((ofa) f.get(i4)).a, ((((ofa) f.get(i3)).b - ((ofa) f.get(i4)).b) * d6) + ((ofa) f.get(i4)).b);
                                        arrayList = arrayList3;
                                        arrayList.add(ofaVar5);
                                        f.add(i3, ofaVar5);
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
                                    arrayList4.add((ofa) b10.g(1, f));
                                }
                                ArrayList f2 = qfa.f(arrayList4);
                                ofa b3 = qfa.b(f2);
                                double atan2 = Math.atan2(b3.b - ((ofa) f2.get(0)).b, b3.a - ((ofa) f2.get(0)).a);
                                ofa b4 = qfa.b(f2);
                                double cos = Math.cos(atan2);
                                double sin = Math.sin(atan2);
                                int i5 = 0;
                                while (i5 < f2.size()) {
                                    ofa ofaVar6 = (ofa) f2.get(i5);
                                    double d7 = ofaVar6.a;
                                    double d8 = b4.a;
                                    double d9 = d7 - d8;
                                    double d10 = sin;
                                    double d11 = ofaVar6.b;
                                    double d12 = b4.b;
                                    double d13 = d11 - d12;
                                    ofaVar6.b = (d13 * cos) + (d9 * d10) + d12;
                                    ofaVar6.a = ((d9 * cos) - (d13 * d10)) + d8;
                                    i5++;
                                    sin = d10;
                                }
                                ofa b5 = qfa.b(f2);
                                double d14 = -b5.a;
                                double d15 = -b5.b;
                                for (int i6 = 0; i6 < f2.size(); i6++) {
                                    ofa ofaVar7 = (ofa) f2.get(i6);
                                    ofaVar7.a += d14;
                                    ofaVar7.b += d15;
                                }
                                m16 a2 = qfa.a(f2);
                                double d16 = a2.d - a2.b;
                                double d17 = a2.e - a2.c;
                                for (int i7 = 0; i7 < f2.size(); i7++) {
                                    ofa ofaVar8 = (ofa) f2.get(i7);
                                    ofaVar8.a = (250.0d / d16) * ofaVar8.a;
                                    ofaVar8.b = (250.0d / d17) * ofaVar8.b;
                                }
                                ofa b6 = qfa.b(f2);
                                double d18 = Double.MAX_VALUE;
                                int i8 = -1;
                                int i9 = -1;
                                for (int i10 = 0; i10 < qfaVar2.c.size(); i10++) {
                                    ArrayList arrayList5 = ((pfa) qfaVar2.c.get(i10)).b;
                                    double d19 = -0.37081471193057003d;
                                    double d20 = qfa.d(f2, b6, arrayList5, -0.37081471193057003d);
                                    double d21 = d18;
                                    double d22 = -1.5707963267948966d;
                                    double d23 = 1.5707963267948966d;
                                    double d24 = 0.37081471193057003d;
                                    double d25 = qfa.d(f2, b6, arrayList5, 0.37081471193057003d);
                                    while (Math.abs(d23 - d22) > 0.06981317007977318d) {
                                        if (d20 < d25) {
                                            double d26 = (0.3819660112501051d * d24) + (0.6180339887498949d * d22);
                                            double d27 = qfa.d(f2, b6, arrayList5, d26);
                                            d = d19;
                                            d19 = d26;
                                            d25 = d20;
                                            d20 = d27;
                                            d23 = d24;
                                        } else {
                                            double d28 = (0.6180339887498949d * d23) + (0.3819660112501051d * d19);
                                            double d29 = qfa.d(f2, b6, arrayList5, d28);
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
                                        i8 = ((pfa) qfaVar2.c.get(i10)).a;
                                        d18 = min;
                                        i9 = i10;
                                    } else {
                                        d18 = d21;
                                    }
                                }
                                int i11 = 1.0d - (d18 / qfa.n) < 0.8d ? -1 : i8;
                                if (i11 >= 0 && i11 < u11.c.size() && arrayList4.size() >= 1) {
                                    mfa mfaVar2 = new mfa(u11.o(i11));
                                    if (i11 == 4) {
                                        int e2 = qfa.e(0, arrayList4);
                                        if (e2 > 0) {
                                            if (e2 > 10) {
                                                e2 -= 2;
                                            }
                                            ofa ofaVar9 = (ofa) arrayList4.get(e2);
                                            ofa ofaVar10 = (ofa) arrayList4.get(e2 / 2);
                                            ofa ofaVar11 = (ofa) arrayList4.get(0);
                                            mfaVar2.b = (float) ofaVar9.a;
                                            mfaVar2.c = (float) ofaVar9.b;
                                            mfaVar2.i = (float) ofaVar10.a;
                                            mfaVar2.j = (float) ofaVar10.b;
                                            mfaVar2.d = (float) ofaVar11.a;
                                            mfaVar2.e = (float) ofaVar11.b;
                                            mfaVar2.k = 16.0f;
                                        }
                                    } else {
                                        ofa b7 = qfa.b(arrayList4);
                                        mfaVar2.b = (float) b7.a;
                                        mfaVar2.c = (float) b7.b;
                                        m16 a3 = qfa.a(arrayList4);
                                        mfaVar2.d = ((float) (a3.d - a3.b)) / 2.0f;
                                        mfaVar2.e = ((float) (a3.e - a3.c)) / 2.0f;
                                        if (i11 == 2 && (e = qfa.e(1, arrayList4)) > 0) {
                                            ofa ofaVar12 = (ofa) arrayList4.get(e);
                                            mfaVar2.h = (float) Math.atan2(ofaVar12.b - mfaVar2.c, ofaVar12.a - mfaVar2.b);
                                        }
                                    }
                                    mfaVar = mfaVar2;
                                    if (f21.a) {
                                        StringBuilder sb = new StringBuilder("took ");
                                        sb.append(System.currentTimeMillis() - j2);
                                        sb.append("ms to ");
                                        sb.append(mfaVar != null ? "" : "not ");
                                        sb.append("detect a shape");
                                        sb.append(mfaVar != null ? " (template#" + i9 + " shape#" + i11 + ")" : "");
                                        Log.i("shapedetector", sb.toString());
                                    }
                                    hm.c3(new v56(qfaVar2, mfaVar, i9, f2));
                                    qfaVar2.j.set(false);
                                }
                                mfaVar = null;
                                if (f21.a) {
                                }
                                hm.c3(new v56(qfaVar2, mfaVar, i9, f2));
                                qfaVar2.j.set(false);
                            }
                        }
                        return;
                    default:
                        qfa qfaVar3 = qfaVar;
                        try {
                            InputStream open = a.b.getAssets().open("shapes.dat");
                            while (open.available() > 5) {
                                pfa pfaVar = new pfa();
                                pfaVar.a = open.read();
                                int read = open.read();
                                int read2 = open.read() - 64;
                                int read3 = open.read() - 64;
                                if (open.available() < (read << 1)) {
                                    if (qfaVar3.h && (string = qfaVar3.g.getString("moretemplates", null)) != null) {
                                        split = string.split("\\|");
                                        int size2 = qfaVar3.c.size();
                                        for (i = 0; i < split.length; i++) {
                                            pfa pfaVar2 = new pfa();
                                            String[] split2 = split[i].split(",");
                                            if (split2.length > 1) {
                                                pfaVar2.a = Integer.parseInt(split2[0]);
                                                for (int i12 = 1; i12 < split2.length; i12 += 2) {
                                                    pfaVar2.b.add(new ofa(Double.parseDouble(split2[i12]), Double.parseDouble(split2[i12 + 1])));
                                                }
                                                pfaVar2.c = qfaVar3.g.getInt("score" + (size2 + i), 0);
                                                qfaVar3.c.add(pfaVar2);
                                            }
                                        }
                                    }
                                    open.close();
                                    return;
                                }
                                for (int i13 = 0; i13 < read; i13++) {
                                    pfaVar.b.add(new ofa((open.read() - read2) - 127, (open.read() - read3) - 127));
                                }
                                pfaVar.c = qfaVar3.g.getInt("score" + qfaVar3.c.size(), 0);
                                qfaVar3.c.add(pfaVar);
                            }
                            if (qfaVar3.h) {
                                split = string.split("\\|");
                                int size22 = qfaVar3.c.size();
                                while (i < split.length) {
                                }
                            }
                            open.close();
                            return;
                        } catch (Exception e3) {
                            fd4.g(e3, true);
                            return;
                        }
                }
            }
        });
        this.s = qfaVar;
    }

    public final void a(r11 r11Var, boolean z, bd9 bd9Var) {
        gd9 gd9Var;
        if (this.l) {
            hd9 hd9Var = this.a;
            if (hd9Var.getPainting().G || this.g == null) {
                return;
            }
            v11 currentBrush = r11Var == null ? hd9Var.getCurrentBrush() : r11Var;
            if ((currentBrush instanceof q11) || (currentBrush instanceof s11)) {
                currentBrush = new t11();
            }
            v11 v11Var = currentBrush;
            this.l = false;
            if (v11Var instanceof r11) {
                hd9Var.getPainting().E = false;
            }
            wz7 painting = hd9Var.getPainting();
            painting.f.f(new tz7(painting, (byte) 1));
            this.n = 0;
            this.o = 0;
            this.j = false;
            this.b = false;
            if (z && (gd9Var = hd9Var.a) != null) {
                gd9Var.B();
            }
            kpa kpaVar = hd9Var.getPainting().g;
            hj8 hj8Var = this.g;
            float a = nwe.a((float) hj8Var.a, (float) hj8Var.b, 0.0f, 0.0f);
            hj8 hj8Var2 = this.g;
            float max = Math.max(a, nwe.a((float) hj8Var2.a, (float) hj8Var2.b, kpaVar.a, 0.0f));
            hj8 hj8Var3 = this.g;
            float a2 = nwe.a((float) hj8Var3.a, (float) hj8Var3.b, 0.0f, kpaVar.b);
            hj8 hj8Var4 = this.g;
            float max2 = Math.max(max, Math.max(a2, nwe.a((float) hj8Var4.a, (float) hj8Var4.b, kpaVar.a, kpaVar.b))) / 0.84f;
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
            hj8 hj8Var5 = this.g;
            hj8 hj8Var6 = new hj8(hj8Var5.a, hj8Var5.b, 1.0d);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(new uw1(this, hj8Var6, v11Var, max2));
            this.x.addListener(new vr5(this, hj8Var6, max2, v11Var, z, bd9Var));
            this.x.setDuration(450L);
            this.x.setInterpolator(r53.h);
            this.x.start();
            if (z) {
                xx0.h.a();
            }
        }
    }

    public final void b(r38 r38Var) {
        hd9 hd9Var = this.a;
        int currentColor = hd9Var.getCurrentColor();
        float currentWeight = hd9Var.getCurrentWeight();
        v11 currentBrush = hd9Var.getCurrentBrush();
        r38Var.c = currentColor;
        r38Var.d = currentWeight;
        r38Var.e = currentBrush;
        if (this.f) {
            this.i = 0.0d;
        }
        r38Var.a = this.i;
        wz7 painting = hd9Var.getPainting();
        boolean z = this.f;
        ur5 ur5Var = new ur5(this, r38Var, (byte) 0);
        boolean z2 = false;
        if (painting.L == null) {
            painting.f.f(new j07(painting, r38Var, z, z2, ur5Var, (byte) 1));
        }
        this.f = false;
    }

    public final void c(boolean z, float f) {
        int i = this.n;
        hj8[] hj8VarArr = this.m;
        if (i <= 2) {
            hj8[] hj8VarArr2 = new hj8[i];
            System.arraycopy(hj8VarArr, 0, hj8VarArr2, 0, i);
            b(new r38(hj8VarArr2));
            return;
        }
        Vector vector = new Vector();
        hj8 hj8Var = hj8VarArr[0];
        hj8 hj8Var2 = hj8VarArr[1];
        hj8 hj8Var3 = hj8VarArr[2];
        if (hj8Var3 == null || hj8Var2 == null || hj8Var == null) {
            return;
        }
        hj8 b = hj8Var2.b(hj8Var);
        hj8 b2 = hj8Var3.b(hj8Var2);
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
            double d5 = (b2.a * d2) + (hj8Var2.a * 2.0d * d4 * d) + (b.a * d3);
            double d6 = (b2.b * d2) + (hj8Var2.b * 2.0d * d4 * d) + (b.b * d3);
            double R1 = ((((b2.c * d2) + ((hj8Var2.c * ((2.0f * f5) * f4)) + (b.c * pow))) - 1.0d) * hm.R1(f, 1.0f, owe.a(this.o / 16.0f, 0.0f, 1.0f))) + 1.0d;
            hj8 hj8Var4 = new hj8(d5, d6, R1);
            if (this.c) {
                hj8Var4.d = true;
                this.c = false;
            }
            vector.add(hj8Var4);
            this.p += R1;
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
        hj8[] hj8VarArr3 = new hj8[vector.size()];
        vector.toArray(hj8VarArr3);
        b(new r38(hj8VarArr3));
        System.arraycopy(hj8VarArr, 1, hj8VarArr, 0, 2);
        if (z) {
            this.n = 0;
        } else {
            this.n = 2;
        }
    }
}
