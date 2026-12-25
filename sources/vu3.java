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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vu3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public jt3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final tu3 I;
    public long J;
    public final tu3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final uu3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final bv3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public jt3 l;
    public z63 m;
    public boolean n;
    public ht3 o;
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

    public vu3(Context context, int i, long j, boolean z, uu3 uu3Var) {
        bv3 bv3Var = new bv3();
        this.g = bv3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new tu3(this, (byte) 0);
        this.K = new tu3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = uu3Var;
        bv3Var.g = new kf3((byte) 28);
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
        this.f.postAtTime(new bk3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ht3 ht3Var = this.o;
        if (ht3Var != null) {
            ht3Var.p = true;
        }
        jt3 jt3Var = this.l;
        if (jt3Var != null) {
            jt3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        ht3 ht3Var = this.o;
        if (ht3Var != null) {
            ht3Var.p = true;
        }
        jt3 jt3Var = this.l;
        if (jt3Var != null) {
            jt3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = k09.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        rk4.b(p.toString());
        this.d.e(m, str);
    }

    public final void e() {
        ht3 ht3Var = this.o;
        if (ht3Var != null) {
            ht3Var.s = new mu3(this, (byte) 1);
            ht3Var.o = true;
            return;
        }
        jt3 jt3Var = this.l;
        if (jt3Var != null) {
            jt3Var.d();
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
        bv3 bv3Var = this.g;
        boolean g = bv3Var.g(i);
        StringBuilder l = bxb.l(i, "Dictation: session ", " final ");
        l.append(bv3.b(str));
        hd9.r(g ? "" : " (stale)", l);
        if (g) {
            if (bv3Var.g(i)) {
                String m = bv3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = bv3.n(trim);
                    ArrayList n2 = bv3.n(bv3Var.b);
                    if (n2.isEmpty() || !bv3.l(n, n2, Math.min(3, n2.size()))) {
                        bv3Var.a(trim, bv3Var.d);
                    } else {
                        bv3Var.b = "";
                        bv3Var.c = trim;
                    }
                }
                bv3Var.c("final");
                z = !m.equals(bv3Var.m());
            } else {
                StringBuilder l2 = bxb.l(i, "session ", " STALE final ignored (current ");
                l2.append(bv3Var.e);
                l2.append(", open ");
                l2.append(bv3Var.f);
                l2.append("): ");
                l2.append(bv3.b(str));
                bv3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.d.i(bv3Var.m());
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
        bv3 bv3Var = this.g;
        boolean z = false;
        if (bv3Var.g(i)) {
            String m = bv3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            bv3Var.a(trim, z);
            z = !m.equals(bv3Var.m());
        } else {
            StringBuilder l = bxb.l(i, "session ", " STALE partial ignored (current ");
            l.append(bv3Var.e);
            l.append(", open ");
            l.append(bv3Var.f);
            l.append("): ");
            l.append(bv3.b(str));
            bv3Var.i(l.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.i(bv3Var.m());
    }

    public final z63 h() {
        dt3 j0;
        ArrayList h = yt3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new z63((Object) j0, (Object) language, (Object) this.k, (byte) 5);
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
        jt3 jt3Var = this.B;
        if (jt3Var != null) {
            this.l = jt3Var;
            jt3Var.g = new qu3(this, (byte) 0);
            this.m = DictationAsr.w0(yt3.f(this.a, this.b, this.c));
            return;
        }
        z63 w0 = DictationAsr.w0(yt3.f(this.a, this.b, this.c));
        this.m = w0;
        if (w0 != null) {
            jt3 jt3Var2 = new jt3();
            this.l = jt3Var2;
            qu3 qu3Var = new qu3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, rf1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(rf1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                jt3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = jt3Var2.e;
            } catch (Exception e) {
                rk4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = jt3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                jt3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                jt3Var2.e = null;
                rk4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new bk3(jt3Var2, qu3Var, (byte) 17), "DictationAudio");
            jt3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(z63 z63Var) {
        k(z63Var, this.A);
    }

    public final void k(final z63 z63Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = z63Var;
        final String str = ((dt3) z63Var.b).a + ":" + ((String) z63Var.c);
        DictationAsr.O0((dt3) z63Var.b, z, new et3() { // from class: ku3
            @Override // et3
            public final void a(boolean z2) {
                String str2;
                gt3 gt3Var;
                gt3 gt3Var2;
                vu3 vu3Var = vu3.this;
                int i2 = i;
                String str3 = str;
                z63 z63Var2 = z63Var;
                if (vu3Var.i || i2 != vu3Var.s) {
                    return;
                }
                if (!z2) {
                    vu3Var.d("speech model download failed");
                    return;
                }
                if (vu3Var.o != null) {
                    if (!DictationAsr.P() && (str2 = vu3Var.p) != null && (gt3Var = vu3Var.o.h) != null && ((gt3Var2 = (gt3) vu3Var.q.get(str2)) == null || gt3Var.c >= gt3Var2.c)) {
                        vu3Var.q.put(vu3Var.p, gt3Var);
                    }
                    vu3Var.o.p = true;
                }
                gt3 gt3Var3 = !DictationAsr.P() ? (gt3) vu3Var.q.get(str3) : null;
                vu3Var.p = str3;
                ht3 ht3Var = new ht3(vu3Var.l, z63Var2, gt3Var3, new xg(vu3Var, i2, z63Var2, (byte) 4));
                vu3Var.o = ht3Var;
                ht3Var.t = DictationAsr.z(vu3Var.b, vu3Var.c, null);
                if (gt3Var3 != null) {
                    StringBuilder p = k09.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(gt3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(gt3Var3.c / 32);
                    p.append(" ms");
                    rk4.b(p.toString());
                }
                ht3 ht3Var2 = vu3Var.o;
                int i3 = gt3Var3 != null ? gt3Var3.c : 0;
                ht3Var2.getClass();
                new Thread(new l53((Object) ht3Var2, i3, (byte) 2), "DictationAsr").start();
                if (vu3Var.h) {
                    vu3Var.e();
                }
            }
        });
    }

    public final void l(du3 du3Var) {
        String str = this.H;
        if (str == null || du3Var == null || !str.equals(du3Var.a) || du3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(cq7.g1().getString("tinylid_lang", null))) {
            return;
        }
        cq7.g1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        dt3 j0;
        if (this.i || !this.n || this.l == null || (j0 = DictationAsr.j0(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new z63((Object) j0, (Object) str, (Object) this.k, (byte) 5), true);
    }

    public final void n(String str) {
        if (str == null || yt3.i(str, this.C)) {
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
        hd9.r(str, sb);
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
                b(new Runnable(this) { // from class: ru3
                    public final /* synthetic */ vu3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i4 = i3;
                        vu3 vu3Var = this.b;
                        switch (b6) {
                            case 0:
                                vu3Var.j = i4;
                                bv3 bv3Var = vu3Var.g;
                                if (bv3Var.f) {
                                    bv3Var.c("superseded");
                                }
                                bv3Var.e = i4;
                                bv3Var.f = true;
                                bv3Var.b = "";
                                bv3Var.c = "";
                                bv3Var.d = false;
                                bv3Var.i("session " + i4 + " begin");
                                rk4.b("Dictation: session " + i4 + " start (simulated)");
                                break;
                            default:
                                bv3 bv3Var2 = vu3Var.g;
                                if (!vu3Var.i) {
                                    if (!bv3Var2.g(i4) && i4 != vu3Var.j) {
                                        z3 = false;
                                    }
                                    hd9.r(z3 ? "" : " (stale, ignored)", bxb.l(i4, "Dictation: session ", " no match"));
                                    if (z3) {
                                        bv3Var2.f(i4, "no match");
                                        vu3Var.d.i(bv3Var2.m());
                                        if (vu3Var.h) {
                                            vu3Var.d(null);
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
                    b(new mu3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: ru3
                        public final /* synthetic */ vu3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i4 = i3;
                            vu3 vu3Var = this.b;
                            switch (b62) {
                                case 0:
                                    vu3Var.j = i4;
                                    bv3 bv3Var = vu3Var.g;
                                    if (bv3Var.f) {
                                        bv3Var.c("superseded");
                                    }
                                    bv3Var.e = i4;
                                    bv3Var.f = true;
                                    bv3Var.b = "";
                                    bv3Var.c = "";
                                    bv3Var.d = false;
                                    bv3Var.i("session " + i4 + " begin");
                                    rk4.b("Dictation: session " + i4 + " start (simulated)");
                                    break;
                                default:
                                    bv3 bv3Var2 = vu3Var.g;
                                    if (!vu3Var.i) {
                                        if (!bv3Var2.g(i4) && i4 != vu3Var.j) {
                                            z3 = false;
                                        }
                                        hd9.r(z3 ? "" : " (stale, ignored)", bxb.l(i4, "Dictation: session ", " no match"));
                                        if (z3) {
                                            bv3Var2.f(i4, "no match");
                                            vu3Var.d.i(bv3Var2.m());
                                            if (vu3Var.h) {
                                                vu3Var.d(null);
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
                                b(new Runnable(this) { // from class: lu3
                                    public final /* synthetic */ vu3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i6 = i3;
                                        vu3 vu3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                vu3Var.g(i6, str4);
                                                break;
                                            case 1:
                                                vu3Var.f(i6, str4);
                                                break;
                                            case 2:
                                                vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                                vu3Var.g(i6, str4);
                                                break;
                                            default:
                                                vu3Var.g(i6, str4);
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
                            b(new Runnable(this) { // from class: lu3
                                public final /* synthetic */ vu3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i6 = i3;
                                    vu3 vu3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i6, str4);
                                            break;
                                        case 1:
                                            vu3Var.f(i6, str4);
                                            break;
                                        case 2:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i6, str4);
                                            break;
                                        default:
                                            vu3Var.g(i6, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: lu3
                                public final /* synthetic */ vu3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i6 = i3;
                                    vu3 vu3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i6, str4);
                                            break;
                                        case 1:
                                            vu3Var.f(i6, str4);
                                            break;
                                        case 2:
                                            vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                            vu3Var.g(i6, str4);
                                            break;
                                        default:
                                            vu3Var.g(i6, str4);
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
                    b(new Runnable(this) { // from class: lu3
                        public final /* synthetic */ vu3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i6 = i3;
                            vu3 vu3Var = this.b;
                            switch (b82) {
                                case 0:
                                    vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    vu3Var.g(i6, str4);
                                    break;
                                case 1:
                                    vu3Var.f(i6, str4);
                                    break;
                                case 2:
                                    vu3Var.J = SystemClock.elapsedRealtime() + 400;
                                    vu3Var.g(i6, str4);
                                    break;
                                default:
                                    vu3Var.g(i6, str4);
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
            b(new mu3(this, (byte) 0), 1300L);
            return;
        }
        int i6 = 0;
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = yt3.f(context, i7, j3);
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
                    dt3[] k0 = DictationAsr.k0();
                    int length3 = k0.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length3) {
                            z = false;
                            break;
                        }
                        dt3 dt3Var = k0[i8];
                        if (DictationAsr.N(dt3Var) && DictationAsr.V(dt3Var)) {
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
                String string = cq7.g1().getString("tinylid_lang", null);
                z63 z0 = string != null ? DictationAsr.z0(string, this.m) : null;
                if (z0 != null) {
                    this.m = z0;
                }
            } else {
                ArrayList h = yt3.h(context);
                int size = h.size();
                z63 z63Var = null;
                while (i6 < size) {
                    Object obj = h.get(i6);
                    i6++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (z63Var = DictationAsr.z0(language, this.m)) != null) {
                        break;
                    }
                }
                if (z63Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = cq7.g1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        z63Var = DictationAsr.z0(string2, this.m);
                    }
                }
                if (z63Var == null) {
                    z63Var = new z63(r2.b, (Object) this.m.o(), this.m.d, (byte) 5);
                }
                this.m = z63Var;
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
        sb4.append(cq7.g1().getString("tinylid_lang", null));
        sb4.append(")");
        rk4.b(sb4.toString());
        if (!this.t || !M || DictationAsr.S((dt3) this.m.b) || DictationAsr.N((dt3) this.m.b)) {
            j(this.m);
        } else {
            hd9.r(((dt3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        z63 h;
        jt3 jt3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        rk4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new mu3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final du3 n = DictationLid.n(0.0f, this.G);
        boolean z2 = !z || (n != null && n.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (jt3Var = this.l) == null) {
            if (z) {
                l(n);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            jt3 jt3Var2 = this.l;
            if (jt3Var2 != null) {
                jt3Var2.d();
            }
            n(h.o());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        jt3Var.d();
        jt3 jt3Var3 = this.l;
        final byte[] b = jt3Var3.b(0, jt3Var3.c());
        final nu3 nu3Var = new nu3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new bk3(b, new cxc() { // from class: ou3
                @Override // cxc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    vu3 vu3Var = vu3.this;
                    if (vu3Var.i) {
                        return;
                    }
                    if (i == vu3Var.s) {
                        if (z && num.intValue() - vu3Var.E < 1000) {
                            vu3Var.l(n);
                            vu3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = vu3Var.E;
                        nu3 nu3Var2 = nu3Var;
                        if (intValue <= i3) {
                            nu3Var2.d(i3, 0L, vu3Var.G);
                        } else {
                            DictationLid.j(i2, nu3Var2, vu3Var.a(), b);
                        }
                    }
                }
            }, (byte) 21));
        } else {
            DictationLid.j(i2, nu3Var, a(), b);
        }
    }
}
