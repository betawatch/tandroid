// default package

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xu3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public lt3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final vu3 I;
    public long J;
    public final vu3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final wu3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final dv3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public lt3 l;
    public b73 m;
    public boolean n;
    public jt3 o;
    public String p;
    public final HashMap q;
    public String r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public xu3(Context context, int i, long j, boolean z, wu3 wu3Var) {
        dv3 dv3Var = new dv3();
        this.g = dv3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new vu3(this, (byte) 0);
        this.K = new vu3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = wu3Var;
        dv3Var.g = new mf3((byte) 28);
    }

    public final String a() {
        if (this.u || !DictationAsr.M()) {
            return DictationAsr.d0(DictationLid.d, this.m);
        }
        String[] c0 = DictationAsr.c0();
        if (c0.length == 0) {
            return null;
        }
        return TextUtils.join(",", c0);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new dk3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        jt3 jt3Var = this.o;
        if (jt3Var != null) {
            jt3Var.p = true;
        }
        lt3 lt3Var = this.l;
        if (lt3Var != null) {
            lt3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        jt3 jt3Var = this.o;
        if (jt3Var != null) {
            jt3Var.p = true;
        }
        lt3 lt3Var = this.l;
        if (lt3Var != null) {
            lt3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = j19.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        tk4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        jt3 jt3Var = this.o;
        if (jt3Var != null) {
            jt3Var.s = new ou3(this, (byte) 1);
            jt3Var.o = true;
            return;
        }
        lt3 lt3Var = this.l;
        if (lt3Var != null) {
            lt3Var.d();
        }
        if (this.u) {
            return;
        }
        d(null);
    }

    public final void f(int i, String str) {
        boolean z;
        if (this.i) {
            return;
        }
        dv3 dv3Var = this.g;
        boolean g = dv3Var.g(i);
        StringBuilder k = xyb.k(i, "Dictation: session ", " final ");
        k.append(dv3.b(str));
        dg9.s(g ? "" : " (stale)", k);
        if (g) {
            if (dv3Var.g(i)) {
                String m = dv3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = dv3.n(trim);
                    ArrayList n2 = dv3.n(dv3Var.b);
                    if (n2.isEmpty() || !dv3.l(n, n2, Math.min(3, n2.size()))) {
                        dv3Var.a(trim, dv3Var.d);
                    } else {
                        dv3Var.b = "";
                        dv3Var.c = trim;
                    }
                }
                dv3Var.c("final");
                z = !m.equals(dv3Var.m());
            } else {
                StringBuilder k2 = xyb.k(i, "session ", " STALE final ignored (current ");
                k2.append(dv3Var.e);
                k2.append(", open ");
                k2.append(dv3Var.f);
                k2.append("): ");
                k2.append(dv3.b(str));
                dv3Var.i(k2.toString());
                z = false;
            }
            if (z) {
                this.d.i(dv3Var.m());
            }
            if (this.h) {
                d(null);
            }
        }
    }

    public final void g(int i, String str) {
        if (this.i) {
            return;
        }
        dv3 dv3Var = this.g;
        boolean z = false;
        if (dv3Var.g(i)) {
            String m = dv3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            dv3Var.a(trim, z);
            z = !m.equals(dv3Var.m());
        } else {
            StringBuilder k = xyb.k(i, "session ", " STALE partial ignored (current ");
            k.append(dv3Var.e);
            k.append(", open ");
            k.append(dv3Var.f);
            k.append("): ");
            k.append(dv3.b(str));
            dv3Var.i(k.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.i(dv3Var.m());
    }

    public final b73 h() {
        ft3 j0;
        ArrayList h = au3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new b73((Object) j0, (Object) language, (Object) this.k, (byte) 5);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (this.e || this.l != null || this.i) {
            return;
        }
        lt3 lt3Var = this.B;
        if (lt3Var != null) {
            this.l = lt3Var;
            lt3Var.g = new su3(this, (byte) 0);
            this.m = DictationAsr.w0(au3.f(this.a, this.b, this.c));
            return;
        }
        b73 w0 = DictationAsr.w0(au3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            lt3 lt3Var2 = new lt3();
            this.l = lt3Var2;
            su3 su3Var = new su3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, tf1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(tf1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                lt3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = lt3Var2.e;
            } catch (Exception e) {
                tk4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = lt3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                lt3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                lt3Var2.e = null;
                tk4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new dk3(lt3Var2, su3Var, (byte) 17), "DictationAudio");
            lt3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(b73 b73Var) {
        k(b73Var, this.A);
    }

    public final void k(final b73 b73Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = b73Var;
        final String str = ((ft3) b73Var.b).a + ":" + ((String) b73Var.c);
        DictationAsr.O0((ft3) b73Var.b, z, new gt3() { // from class: mu3
            @Override // gt3
            public final void a(boolean z2) {
                String str2;
                it3 it3Var;
                it3 it3Var2;
                xu3 xu3Var = xu3.this;
                int i2 = i;
                String str3 = str;
                b73 b73Var2 = b73Var;
                if (xu3Var.i || i2 != xu3Var.s) {
                    return;
                }
                if (!z2) {
                    xu3Var.d("speech model download failed");
                    return;
                }
                if (xu3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = xu3Var.p) != null && (it3Var = xu3Var.o.h) != null && ((it3Var2 = (it3) xu3Var.q.get(str2)) == null || it3Var.c >= it3Var2.c)) {
                        xu3Var.q.put(xu3Var.p, it3Var);
                    }
                    xu3Var.o.p = true;
                }
                it3 it3Var3 = !DictationAsr.P() ? (it3) xu3Var.q.get(str3) : null;
                xu3Var.p = str3;
                jt3 jt3Var = new jt3(xu3Var.l, b73Var2, it3Var3, new xg(xu3Var, i2, b73Var2, (byte) 4));
                xu3Var.o = jt3Var;
                jt3Var.t = DictationAsr.z(xu3Var.b, xu3Var.c, null);
                if (it3Var3 != null) {
                    StringBuilder p = j19.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(it3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(it3Var3.c / 32);
                    p.append(" ms");
                    tk4.b(p.toString());
                }
                jt3 jt3Var2 = xu3Var.o;
                int i3 = it3Var3 != null ? it3Var3.c : 0;
                jt3Var2.getClass();
                new Thread(new n53((Object) jt3Var2, i3, (byte) 2), "DictationAsr").start();
                if (xu3Var.h) {
                    xu3Var.e();
                }
            }
        });
    }

    public final void l(fu3 fu3Var) {
        String str = this.H;
        if (str == null || fu3Var == null || !str.equals(fu3Var.a) || fu3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(pq7.f1().getString("tinylid_lang", null))) {
            return;
        }
        pq7.f1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        ft3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new b73((Object) j0, (Object) str, (Object) this.k, (byte) 5), true);
    }

    public final void n(String str) {
        if (str == null || au3.i(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.o(str);
    }

    public final void o() {
        String str;
        boolean z;
        final byte b;
        long j;
        byte b2;
        final byte b3;
        StringBuilder sb = new StringBuilder("Dictation: start ");
        boolean z2 = this.e;
        sb.append(z2 ? "SIMULATED" : "real");
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.l != null) {
            str = " (captured " + (this.l.c() / 32) + " ms already)";
        } else {
            str = "";
        }
        dg9.s(str, sb);
        int i = 5;
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new wd((byte) 10), 500L);
            int i2 = 0;
            while (i2 < i) {
                final int i3 = i2 + 1;
                String[] strArr = O[i2];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: tu3
                    public final /* synthetic */ xu3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i4 = i3;
                        xu3 xu3Var = this.b;
                        switch (b6) {
                            case 0:
                                xu3Var.j = i4;
                                dv3 dv3Var = xu3Var.g;
                                if (dv3Var.f) {
                                    dv3Var.c("superseded");
                                }
                                dv3Var.e = i4;
                                dv3Var.f = true;
                                dv3Var.b = "";
                                dv3Var.c = "";
                                dv3Var.d = false;
                                dv3Var.i("session " + i4 + " begin");
                                tk4.b("Dictation: session " + i4 + " start (simulated)");
                                break;
                            default:
                                dv3 dv3Var2 = xu3Var.g;
                                if (!xu3Var.i) {
                                    if (!dv3Var2.g(i4) && i4 != xu3Var.j) {
                                        z3 = false;
                                    }
                                    dg9.s(z3 ? "" : " (stale, ignored)", xyb.k(i4, "Dictation: session ", " no match"));
                                    if (z3) {
                                        dv3Var2.f(i4, "no match");
                                        xu3Var.d.i(dv3Var2.m());
                                        if (xu3Var.h) {
                                            xu3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, i2 == 0 ? j2 : 140L);
                byte b6 = 3;
                if (i2 == 2) {
                    b(new ou3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: tu3
                        public final /* synthetic */ xu3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i4 = i3;
                            xu3 xu3Var = this.b;
                            switch (b62) {
                                case 0:
                                    xu3Var.j = i4;
                                    dv3 dv3Var = xu3Var.g;
                                    if (dv3Var.f) {
                                        dv3Var.c("superseded");
                                    }
                                    dv3Var.e = i4;
                                    dv3Var.f = true;
                                    dv3Var.b = "";
                                    dv3Var.c = "";
                                    dv3Var.d = false;
                                    dv3Var.i("session " + i4 + " begin");
                                    tk4.b("Dictation: session " + i4 + " start (simulated)");
                                    break;
                                default:
                                    dv3 dv3Var2 = xu3Var.g;
                                    if (!xu3Var.i) {
                                        if (!dv3Var2.g(i4) && i4 != xu3Var.j) {
                                            z3 = false;
                                        }
                                        dg9.s(z3 ? "" : " (stale, ignored)", xyb.k(i4, "Dictation: session ", " no match"));
                                        if (z3) {
                                            dv3Var2.f(i4, "no match");
                                            xu3Var.d.i(dv3Var2.m());
                                            if (xu3Var.h) {
                                                xu3Var.d(null);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                            }
                        }
                    }, 5000L);
                } else {
                    String[] split = str2.split(" \\| ");
                    int length = split.length;
                    int i4 = b4;
                    while (i4 < length) {
                        String[] split2 = split[i4].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i5 = b4;
                        while (i5 < split2.length) {
                            if (i5 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i5]);
                            final String sb3 = sb2.toString();
                            if (i2 == b6) {
                                j = split2[i5].equals("now") ? (byte) 300 : split2[i5].equals("text") ? (byte) 800 : split2[i5].equals("word") ? (byte) 1100 : split2[i5].equals("pause") ? (byte) 1500 : b4;
                            } else {
                                j = 0;
                            }
                            long length2 = (split2[i5].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                            if (split2[i5].equals("feature")) {
                                b2 = b4;
                            } else if (split2[i5].equals("office")) {
                                b2 = 0;
                            } else {
                                final byte b7 = 0;
                                b(new Runnable(this) { // from class: nu3
                                    public final /* synthetic */ xu3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i6 = i3;
                                        xu3 xu3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                xu3Var.g(i6, str4);
                                                break;
                                            case 1:
                                                xu3Var.f(i6, str4);
                                                break;
                                            case 2:
                                                xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                xu3Var.g(i6, str4);
                                                break;
                                            default:
                                                xu3Var.g(i6, str4);
                                                break;
                                        }
                                    }
                                }, length2);
                                b3 = 3;
                                i5++;
                                b6 = b3;
                                b4 = 0;
                                c = ' ';
                            }
                            final String concat = sb3.substring(b2, sb3.length() - split2[i5].length()).concat(split2[i5].equals("feature") ? "feet" : "offers");
                            final byte b8 = 2;
                            b(new Runnable(this) { // from class: nu3
                                public final /* synthetic */ xu3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i6 = i3;
                                    xu3 xu3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i6, str4);
                                            break;
                                        case 1:
                                            xu3Var.f(i6, str4);
                                            break;
                                        case 2:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i6, str4);
                                            break;
                                        default:
                                            xu3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: nu3
                                public final /* synthetic */ xu3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i6 = i3;
                                    xu3 xu3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i6, str4);
                                            break;
                                        case 1:
                                            xu3Var.f(i6, str4);
                                            break;
                                        case 2:
                                            xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            xu3Var.g(i6, str4);
                                            break;
                                        default:
                                            xu3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i5++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new wd((byte) 10), 650L);
                        i4++;
                        b6 = b6;
                        c = ' ';
                        b4 = 0;
                    }
                    if (str3.startsWith("!")) {
                        b = 1;
                        str3 = str3.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) { // from class: nu3
                        public final /* synthetic */ xu3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i6 = i3;
                            xu3 xu3Var = this.b;
                            switch (b82) {
                                case 0:
                                    xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    xu3Var.g(i6, str4);
                                    break;
                                case 1:
                                    xu3Var.f(i6, str4);
                                    break;
                                case 2:
                                    xu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    xu3Var.g(i6, str4);
                                    break;
                                default:
                                    xu3Var.g(i6, str4);
                                    break;
                            }
                        }
                    }, 900L);
                }
                i2 = i3;
                i = 5;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j2 = 0;
            }
            b(new ou3(this, (byte) 0), 1300L);
            return;
        }
        int i6 = 0;
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = au3.f(context, i7, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean M = DictationAsr.M();
        boolean R = DictationAsr.R();
        this.t = R;
        if (R) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.R()) {
                    ft3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length3) {
                            z = false;
                            break;
                        }
                        ft3 ft3Var = k0[i8];
                        if (DictationAsr.N(ft3Var) && DictationAsr.V(ft3Var)) {
                            z = true;
                            break;
                        }
                        i8++;
                    }
                    DictationLid.a(context, z, true);
                }
            } else if (context == null) {
                ExecutorService executorService2 = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
            if (M && DictationAsr.P()) {
                String string = pq7.f1().getString("tinylid_lang", null);
                b73 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = au3.h(context);
                int size = h.size();
                b73 b73Var = null;
                while (i6 < size) {
                    Object obj = h.get(i6);
                    i6++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (b73Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (b73Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = pq7.f1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        b73Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (b73Var == null) {
                    b73Var = new b73(r2.b, (Object) this.m.o(), this.m.d, (byte) 5);
                }
                this.m = b73Var;
            }
            handler.postDelayed(this.I, 700L);
        } else {
            n(this.m.o());
        }
        StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
        sb4.append(this.m);
        sb4.append(" (candidates ");
        sb4.append(this.k);
        sb4.append(", last sure ");
        ExecutorService executorService4 = DictationLid.a;
        sb4.append(pq7.f1().getString("tinylid_lang", null));
        sb4.append(")");
        tk4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((ft3) this.m.b) || DictationAsr.N((ft3) this.m.b)) {
            j(this.m);
        } else {
            dg9.s(((ft3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        b73 h;
        lt3 lt3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        tk4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new ou3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final fu3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (lt3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            lt3 lt3Var2 = this.l;
            if (lt3Var2 != null) {
                lt3Var2.d();
            }
            n(h.o());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        lt3Var.d();
        lt3 lt3Var3 = this.l;
        final byte[] b = lt3Var3.b(0, lt3Var3.c());
        final pu3 pu3Var = new pu3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new dk3(b, new kyc() { // from class: qu3
                @Override // kyc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    xu3 xu3Var = xu3.this;
                    if (xu3Var.i) {
                        return;
                    }
                    if (i == xu3Var.s) {
                        if (z && num.intValue() - xu3Var.E < 1000) {
                            xu3Var.l(n);
                            xu3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = xu3Var.E;
                        pu3 pu3Var2 = pu3Var;
                        if (intValue <= i3) {
                            pu3Var2.d(i3, 0L, xu3Var.G);
                        } else {
                            DictationLid.j(i2, pu3Var2, xu3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, pu3Var, a(), b);
        }
    }
}
