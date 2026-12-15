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
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zq3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public op3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final xq3 I;
    public long J;
    public final xq3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final yq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final fr3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public op3 l;
    public jp3 m;
    public boolean n;
    public mp3 o;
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

    public zq3(Context context, int i, long j, boolean z, yq3 yq3Var) {
        fr3 fr3Var = new fr3();
        this.g = fr3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new xq3(this, (byte) 0);
        this.K = new xq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = yq3Var;
        fr3Var.g = new yc3((byte) 23);
    }

    public final String a() {
        if (!this.u && DictationAsr.A()) {
            String[] Q = DictationAsr.Q();
            if (Q.length == 0) {
                return null;
            }
            return TextUtils.join(",", Q);
        }
        String[] strArr = DictationLid.d;
        jp3 jp3Var = this.m;
        hp3[] hp3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((ArrayList) jp3Var.d) != null && DictationAsr.A()) {
            linkedHashSet.addAll((ArrayList) jp3Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.V(str, jp3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new uj3(this, runnable, (byte) 19), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mp3 mp3Var = this.o;
        if (mp3Var != null) {
            mp3Var.p = true;
        }
        op3 op3Var = this.l;
        if (op3Var != null) {
            op3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mp3 mp3Var = this.o;
        if (mp3Var != null) {
            mp3Var.p = true;
        }
        op3 op3Var = this.l;
        if (op3Var != null) {
            op3Var.d();
            this.l = null;
        }
        String m = this.n ? this.r : this.g.m();
        StringBuilder p = zs8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        zf4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        mp3 mp3Var = this.o;
        if (mp3Var != null) {
            mp3Var.s = new qq3(this, (byte) 1);
            mp3Var.o = true;
            return;
        }
        op3 op3Var = this.l;
        if (op3Var != null) {
            op3Var.d();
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
        fr3 fr3Var = this.g;
        boolean g = fr3Var.g(i);
        StringBuilder l = ms9.l(i, "Dictation: session ", " final ");
        l.append(fr3.b(str));
        ms9.r(g ? "" : " (stale)", l);
        if (g) {
            if (fr3Var.g(i)) {
                String m = fr3Var.m();
                String trim = str.trim();
                if (!trim.isEmpty()) {
                    ArrayList n = fr3.n(trim);
                    ArrayList n2 = fr3.n(fr3Var.b);
                    if (n2.isEmpty() || !fr3.l(n, n2, Math.min(3, n2.size()))) {
                        fr3Var.a(trim, fr3Var.d);
                    } else {
                        fr3Var.b = "";
                        fr3Var.c = trim;
                    }
                }
                fr3Var.c("final");
                z = !m.equals(fr3Var.m());
            } else {
                StringBuilder l2 = ms9.l(i, "session ", " STALE final ignored (current ");
                l2.append(fr3Var.e);
                l2.append(", open ");
                l2.append(fr3Var.f);
                l2.append("): ");
                l2.append(fr3.b(str));
                fr3Var.i(l2.toString());
                z = false;
            }
            if (z) {
                this.d.f(fr3Var.m());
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
        fr3 fr3Var = this.g;
        boolean z = false;
        if (fr3Var.g(i)) {
            String m = fr3Var.m();
            String trim = str.trim();
            if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                z = true;
            }
            fr3Var.a(trim, z);
            z = !m.equals(fr3Var.m());
        } else {
            StringBuilder l = ms9.l(i, "session ", " STALE partial ignored (current ");
            l.append(fr3Var.e);
            l.append(", open ");
            l.append(fr3Var.f);
            l.append("): ");
            l.append(fr3.b(str));
            fr3Var.i(l.toString());
        }
        if (!z || this.h) {
            return;
        }
        this.d.f(fr3Var.m());
    }

    public final jp3 h() {
        hp3 W;
        ArrayList f = dq3.f(this.a);
        int size = f.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj = f.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (W = DictationAsr.W(language)) != null) {
                return new jp3(W, language, this.k, b);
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
        op3 op3Var = this.B;
        if (op3Var != null) {
            this.l = op3Var;
            op3Var.g = new uq3(this, (byte) 0);
            this.m = DictationAsr.i0(dq3.d(this.a, this.b, this.c));
            return;
        }
        jp3 i0 = DictationAsr.i0(dq3.d(this.a, this.b, this.c));
        this.m = i0;
        if (i0 != null) {
            op3 op3Var2 = new op3();
            this.l = op3Var2;
            uq3 uq3Var = new uq3(this, (byte) 1);
            try {
                AudioRecord audioRecord2 = new AudioRecord(6, ce1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2, Math.max(AudioRecord.getMinBufferSize(ce1.AUDIO_CONTENT_SAMPLING_RATE, 16, 2), 12800));
                op3Var2.e = audioRecord2;
                state = audioRecord2.getState();
                audioRecord = op3Var2.e;
            } catch (Exception e) {
                zf4.e("Dictation: audio capture", e);
                AudioRecord audioRecord3 = op3Var2.e;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                op3Var2.e = null;
            }
            if (state != 1) {
                audioRecord.release();
                op3Var2.e = null;
                zf4.b("Dictation: own audio capture unavailable");
                this.l = null;
                return;
            }
            audioRecord.startRecording();
            Thread thread = new Thread(new uj3(op3Var2, uq3Var, (byte) 14), "DictationAudio");
            op3Var2.f = thread;
            thread.start();
        }
    }

    public final void j(jp3 jp3Var) {
        k(jp3Var, this.A);
    }

    public final void k(final jp3 jp3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = jp3Var;
        final String str = ((hp3) jp3Var.b).a + ":" + ((String) jp3Var.c);
        DictationAsr.z0((hp3) jp3Var.b, z, new ip3() { // from class: oq3
            @Override // ip3
            public final void a(boolean z2) {
                String str2;
                lp3 lp3Var;
                lp3 lp3Var2;
                zq3 zq3Var = zq3.this;
                int i2 = i;
                String str3 = str;
                jp3 jp3Var2 = jp3Var;
                if (zq3Var.i || i2 != zq3Var.s) {
                    return;
                }
                if (!z2) {
                    zq3Var.d("speech model download failed");
                    return;
                }
                if (zq3Var.o != null) {
                    if (!DictationAsr.D() && (str2 = zq3Var.p) != null && (lp3Var = zq3Var.o.h) != null && ((lp3Var2 = (lp3) zq3Var.q.get(str2)) == null || lp3Var.c >= lp3Var2.c)) {
                        zq3Var.q.put(zq3Var.p, lp3Var);
                    }
                    zq3Var.o.p = true;
                }
                lp3 lp3Var3 = !DictationAsr.D() ? (lp3) zq3Var.q.get(str3) : null;
                zq3Var.p = str3;
                zq3Var.o = new mp3(zq3Var.l, jp3Var2, lp3Var3, new wf(zq3Var, i2, jp3Var2, (byte) 4));
                if (lp3Var3 != null) {
                    StringBuilder p = zs8.p("Dictation: tinyasr: restored ", str3, " (");
                    p.append(lp3Var3.a.length());
                    p.append(" chars) from ");
                    p.append(lp3Var3.c / 32);
                    p.append(" ms");
                    zf4.b(p.toString());
                }
                mp3 mp3Var = zq3Var.o;
                int i3 = lp3Var3 != null ? lp3Var3.c : 0;
                mp3Var.getClass();
                new Thread(new f33((Object) mp3Var, i3, (byte) 2), "DictationAsr").start();
                if (zq3Var.h) {
                    zq3Var.e();
                }
            }
        });
    }

    public final void l(hq3 hq3Var) {
        String str = this.H;
        if (str == null || hq3Var == null || !str.equals(hq3Var.a) || hq3Var.b < 0.6f) {
            return;
        }
        String str2 = this.H;
        ExecutorService executorService = DictationLid.a;
        if (str2 == null || str2.equals(ij7.e1().getString("tinylid_lang", null))) {
            return;
        }
        ij7.e1().edit().putString("tinylid_lang", str2).apply();
    }

    public final void m(String str) {
        hp3 W;
        if (this.i || !this.n || this.l == null || (W = DictationAsr.W(str)) == null) {
            return;
        }
        this.t = false;
        this.f.removeCallbacks(this.I);
        n(str);
        k(new jp3((Object) W, (Object) str, (Object) this.k, (byte) 0), true);
    }

    public final void n(String str) {
        if (str == null || dq3.g(str, this.C)) {
            return;
        }
        this.C = str;
        this.d.j(str);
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
        ms9.r(str, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j2 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new vc((byte) 10), 500L);
            int i = 0;
            while (i < 5) {
                final int i2 = i + 1;
                String[] strArr = O[i];
                String str2 = strArr[b4];
                final String str3 = strArr[b5];
                b(new Runnable(this) { // from class: vq3
                    public final /* synthetic */ zq3 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b6 = b4;
                        boolean z3 = true;
                        int i3 = i2;
                        zq3 zq3Var = this.b;
                        switch (b6) {
                            case 0:
                                zq3Var.j = i3;
                                fr3 fr3Var = zq3Var.g;
                                if (fr3Var.f) {
                                    fr3Var.c("superseded");
                                }
                                fr3Var.e = i3;
                                fr3Var.f = true;
                                fr3Var.b = "";
                                fr3Var.c = "";
                                fr3Var.d = false;
                                fr3Var.i("session " + i3 + " begin");
                                zf4.b("Dictation: session " + i3 + " start (simulated)");
                                break;
                            default:
                                fr3 fr3Var2 = zq3Var.g;
                                if (!zq3Var.i) {
                                    if (!fr3Var2.g(i3) && i3 != zq3Var.j) {
                                        z3 = false;
                                    }
                                    ms9.r(z3 ? "" : " (stale, ignored)", ms9.l(i3, "Dictation: session ", " no match"));
                                    if (z3) {
                                        fr3Var2.f(i3, "no match");
                                        zq3Var.d.f(fr3Var2.m());
                                        if (zq3Var.h) {
                                            zq3Var.d(null);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, i == 0 ? j2 : 140L);
                byte b6 = 3;
                if (i == 2) {
                    b(new qq3(this, (byte) 3), 60L);
                }
                if (str2.equals("~")) {
                    b(new Runnable(this) { // from class: vq3
                        public final /* synthetic */ zq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b62 = b5;
                            boolean z3 = true;
                            int i3 = i2;
                            zq3 zq3Var = this.b;
                            switch (b62) {
                                case 0:
                                    zq3Var.j = i3;
                                    fr3 fr3Var = zq3Var.g;
                                    if (fr3Var.f) {
                                        fr3Var.c("superseded");
                                    }
                                    fr3Var.e = i3;
                                    fr3Var.f = true;
                                    fr3Var.b = "";
                                    fr3Var.c = "";
                                    fr3Var.d = false;
                                    fr3Var.i("session " + i3 + " begin");
                                    zf4.b("Dictation: session " + i3 + " start (simulated)");
                                    break;
                                default:
                                    fr3 fr3Var2 = zq3Var.g;
                                    if (!zq3Var.i) {
                                        if (!fr3Var2.g(i3) && i3 != zq3Var.j) {
                                            z3 = false;
                                        }
                                        ms9.r(z3 ? "" : " (stale, ignored)", ms9.l(i3, "Dictation: session ", " no match"));
                                        if (z3) {
                                            fr3Var2.f(i3, "no match");
                                            zq3Var.d.f(fr3Var2.m());
                                            if (zq3Var.h) {
                                                zq3Var.d(null);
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
                    int i3 = b4;
                    while (i3 < length) {
                        String[] split2 = split[i3].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i4 = b4;
                        while (i4 < split2.length) {
                            if (i4 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i4]);
                            final String sb3 = sb2.toString();
                            if (i == b6) {
                                j = split2[i4].equals("now") ? (byte) 300 : split2[i4].equals("text") ? (byte) 800 : split2[i4].equals("word") ? (byte) 1100 : split2[i4].equals("pause") ? (byte) 1500 : b4;
                            } else {
                                j = 0;
                            }
                            long length2 = (split2[i4].length() * 24) + j + 170 + ((long) (Math.random() * 60.0d));
                            if (split2[i4].equals("feature")) {
                                b2 = b4;
                            } else if (split2[i4].equals("office")) {
                                b2 = 0;
                            } else {
                                final byte b7 = 0;
                                b(new Runnable(this) { // from class: pq3
                                    public final /* synthetic */ zq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b8 = b7;
                                        String str4 = sb3;
                                        int i5 = i2;
                                        zq3 zq3Var = this.b;
                                        switch (b8) {
                                            case 0:
                                                zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                zq3Var.g(i5, str4);
                                                break;
                                            case 1:
                                                zq3Var.f(i5, str4);
                                                break;
                                            case 2:
                                                zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                zq3Var.g(i5, str4);
                                                break;
                                            default:
                                                zq3Var.g(i5, str4);
                                                break;
                                        }
                                    }
                                }, length2);
                                b3 = 3;
                                i4++;
                                b6 = b3;
                                b4 = 0;
                                c = ' ';
                            }
                            final String concat = sb3.substring(b2, sb3.length() - split2[i4].length()).concat(split2[i4].equals("feature") ? "feet" : "offers");
                            final byte b8 = 2;
                            b(new Runnable(this) { // from class: pq3
                                public final /* synthetic */ zq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    String str4 = concat;
                                    int i5 = i2;
                                    zq3 zq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            zq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i5, str4);
                                            break;
                                        default:
                                            zq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, length2);
                            b3 = 3;
                            b(new Runnable(this) { // from class: pq3
                                public final /* synthetic */ zq3 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b3;
                                    String str4 = sb3;
                                    int i5 = i2;
                                    zq3 zq3Var = this.b;
                                    switch (b82) {
                                        case 0:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i5, str4);
                                            break;
                                        case 1:
                                            zq3Var.f(i5, str4);
                                            break;
                                        case 2:
                                            zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                            zq3Var.g(i5, str4);
                                            break;
                                        default:
                                            zq3Var.g(i5, str4);
                                            break;
                                    }
                                }
                            }, 180L);
                            i4++;
                            b6 = b3;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new vc((byte) 10), 650L);
                        i3++;
                        b4 = 0;
                        c = ' ';
                    }
                    if (str3.startsWith("!")) {
                        b = 1;
                        str3 = str3.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) { // from class: pq3
                        public final /* synthetic */ zq3 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b82 = b;
                            String str4 = str3;
                            int i5 = i2;
                            zq3 zq3Var = this.b;
                            switch (b82) {
                                case 0:
                                    zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    zq3Var.g(i5, str4);
                                    break;
                                case 1:
                                    zq3Var.f(i5, str4);
                                    break;
                                case 2:
                                    zq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    zq3Var.g(i5, str4);
                                    break;
                                default:
                                    zq3Var.g(i5, str4);
                                    break;
                            }
                        }
                    }, 900L);
                }
                i = i2;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j2 = 0;
            }
            b(new qq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i5 = this.b;
        long j3 = this.c;
        Context context = this.a;
        this.k = dq3.d(context, i5, j3);
        if (this.m == null) {
            d("speech recognition unavailable");
            return;
        }
        if (this.l == null) {
            d("microphone error");
            return;
        }
        this.n = true;
        boolean A = DictationAsr.A();
        boolean F = DictationAsr.F();
        this.t = F;
        if (F) {
            if (!this.A) {
                ExecutorService executorService = DictationLid.a;
                if (DictationAsr.F()) {
                    hp3[] X = DictationAsr.X();
                    int length3 = X.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z = false;
                            break;
                        }
                        hp3 hp3Var = X[i6];
                        if (DictationAsr.B(hp3Var) && DictationAsr.J(hp3Var)) {
                            z = true;
                            break;
                        }
                        i6++;
                    }
                    DictationLid.a(context, z, true);
                }
            } else if (context == null) {
                ExecutorService executorService2 = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
            if (A && DictationAsr.D()) {
                String string = ij7.e1().getString("tinylid_lang", null);
                jp3 l0 = string != null ? DictationAsr.l0(string, this.m) : null;
                if (l0 != null) {
                    this.m = l0;
                }
            } else {
                ArrayList f = dq3.f(context);
                int size = f.size();
                jp3 jp3Var = null;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = f.get(i7);
                    i7++;
                    String language = Locale.forLanguageTag((String) obj).getLanguage();
                    if (!TextUtils.isEmpty(language) && (jp3Var = DictationAsr.l0(language, this.m)) != null) {
                        break;
                    }
                }
                if (jp3Var == null) {
                    ExecutorService executorService3 = DictationLid.a;
                    String string2 = ij7.e1().getString("tinylid_lang", null);
                    if (string2 != null) {
                        jp3Var = DictationAsr.l0(string2, this.m);
                    }
                }
                if (jp3Var == null) {
                    jp3Var = new jp3(r2.b, (Object) this.m.s(), this.m.d, (byte) 0);
                }
                this.m = jp3Var;
            }
            handler.postDelayed(this.I, 700L);
        } else {
            n(this.m.s());
        }
        StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
        sb4.append(this.m);
        sb4.append(" (candidates ");
        sb4.append(this.k);
        sb4.append(", last sure ");
        ExecutorService executorService4 = DictationLid.a;
        sb4.append(ij7.e1().getString("tinylid_lang", null));
        sb4.append(")");
        zf4.b(sb4.toString());
        if (!this.t || !A || DictationAsr.G((hp3) this.m.b) || DictationAsr.B((hp3) this.m.b)) {
            j(this.m);
        } else {
            ms9.r(((hp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
        }
    }

    public final void p() {
        jp3 h;
        op3 op3Var;
        if (this.i) {
            return;
        }
        this.h = true;
        zf4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.f(this.g.m());
            handler.postDelayed(new qq3(this, (byte) 2), 350L);
            return;
        }
        if (!this.n) {
            d(null);
            return;
        }
        final boolean z = this.w;
        final hq3 l = DictationLid.l(0.0f, this.G);
        boolean z2 = !z || (l != null && l.b < 0.8f);
        if (!this.t || !z2 || this.x || DictationLid.c == 0 || (op3Var = this.l) == null) {
            if (z) {
                l(l);
            }
            if (this.u || (h = h()) == null) {
                e();
                return;
            }
            op3 op3Var2 = this.l;
            if (op3Var2 != null) {
                op3Var2.d();
            }
            n(h.s());
            j(h);
            return;
        }
        this.x = true;
        final int i = this.s;
        op3Var.d();
        op3 op3Var3 = this.l;
        final byte[] b = op3Var3.b(0, op3Var3.c());
        final rq3 rq3Var = new rq3(i, this, z);
        final int i2 = this.u ? 500 : 1000;
        if (this.G != null) {
            DictationLid.a.execute(new uj3(b, new qmc() { // from class: sq3
                @Override // qmc
                public final void a(Object obj) {
                    Integer num = (Integer) obj;
                    zq3 zq3Var = zq3.this;
                    if (zq3Var.i) {
                        return;
                    }
                    if (i == zq3Var.s) {
                        if (z && num.intValue() - zq3Var.E < 1000) {
                            zq3Var.l(l);
                            zq3Var.e();
                            return;
                        }
                        int intValue = num.intValue();
                        int i3 = zq3Var.E;
                        rq3 rq3Var2 = rq3Var;
                        if (intValue <= i3) {
                            rq3Var2.a(zq3Var.G, 0L, i3);
                        } else {
                            DictationLid.i(i2, rq3Var2, zq3Var.a(), b);
                        }
                    }
                }
            }, (byte) 18));
        } else {
            DictationLid.i(i2, rq3Var, a(), b);
        }
    }
}
