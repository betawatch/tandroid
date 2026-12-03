// default package

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class vtc implements cq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public final rtc I;
    public String[] J;
    public boolean K;
    public ntc L;
    public long O;
    public long P;
    public boolean U;
    public dq3 V;
    public final rtc X;
    public l7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public so3 d;
    public int d0;
    public bqb e;
    public dq3 f;
    public String g0;
    public ytc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public final otc l0;
    public String n0;
    public final otc o0;
    public long r;
    public long s;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final rtc m0 = new rtc(this, 2);

    public vtc(Context context, c cVar) {
        byte b = 0;
        this.I = new rtc(this, b);
        byte b2 = 1;
        this.X = new rtc(this, b2);
        this.l0 = new otc(this, b);
        this.o0 = new otc(this, b2);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, pic picVar) {
        pic picVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            lo3 R = DictationAsr.R(str);
            String[] d = R != null ? R.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                picVar2 = picVar;
            } else {
                String q02 = DictationAsr.q0(R, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(cp3.R(d[i4]));
                    if (!z && DictationAsr.C(str) && d[i4].equals(q02)) {
                        i3 = i4;
                    }
                }
                picVar2 = picVar;
                arrayList.add(new stc(cp3.S(q02), arrayList2, i3, new pq2((Object) str, (Object) d, (Object) picVar2, i2, (byte) 8)));
            }
            picVar = picVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override // cq3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = np8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            ue4.b(p.toString());
            this.f = null;
            if (m9f.a == this) {
                m9f.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            ytc ytcVar = this.h;
            if (isEmpty) {
                if (ytcVar != null) {
                    ytcVar.m();
                }
            } else if (ytcVar != null) {
                ytcVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void c() {
        String l0 = DictationAsr.l0();
        if (l0 != null) {
            String L = cp3.L(l0);
            ytc ytcVar = this.h;
            if (ytcVar != null) {
                ytcVar.setLanguage(L);
            }
            ntc ntcVar = this.L;
            if (ntcVar == null || !this.K) {
                return;
            }
            this.n0 = L;
            ntcVar.setLanguage(L);
        }
    }

    @Override // cq3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                ntc ntcVar = this.L;
                if (ntcVar != null) {
                    ntcVar.setLevel(f);
                    return;
                }
                return;
            }
            ytc ytcVar = this.h;
            if (ytcVar != null) {
                ytcVar.setLevel(f);
            }
        }
    }

    @Override // cq3
    public final void f(String str) {
        h(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override // cq3
    public final void h(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            ytc ytcVar = this.h;
            if (ytcVar != null) {
                ytcVar.t(i, str);
            }
        }
    }

    @Override // cq3
    public final void i(String str) {
        String L = str == null ? null : cp3.L(str);
        ytc ytcVar = this.h;
        if (ytcVar != null && this.c == 2) {
            ytcVar.setLanguage(L);
        }
        ntc ntcVar = this.L;
        if (ntcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            ntcVar.setLanguage(L);
        }
    }

    public final boolean[] j(ArrayList arrayList, float f, float f2) {
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.P;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = j;
                long j2 = (long) (f * f3);
                long j3 = (long) (f2 * f3);
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((utc) arrayList.get(i)).b;
                    long max = ((((utc) arrayList.get(i)).c >= 0 ? ((utc) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    public final void k(String str, boolean z) {
        ytc ytcVar;
        ntc ntcVar;
        ntc ntcVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.L == null) {
            return;
        }
        boolean z2 = this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.K && this.c != 0 && !z2) {
            q0.remove(r());
        }
        if (this.c != 0) {
            StringBuilder p = np8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            z00.q(this.y, p);
        }
        this.c = (byte) 0;
        this.H = null;
        ol.r(this.X);
        dq3 dq3Var = this.V;
        if (dq3Var != null) {
            dq3Var.c();
            this.V = null;
        }
        l(true);
        if (z2) {
            if (this.V == null) {
                g();
            }
            ttc ttcVar = new ttc();
            ArrayList arrayList = ttcVar.a;
            ArrayList arrayList2 = this.M;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                utc utcVar = (utc) obj;
                utc utcVar2 = new utc(utcVar.a, utcVar.b);
                utcVar2.c = utcVar.c;
                arrayList.add(utcVar2);
            }
            ArrayList arrayList3 = this.N;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                utc utcVar3 = (utc) obj2;
                utc utcVar4 = new utc(utcVar3.a, utcVar3.b);
                utcVar4.c = utcVar3.c;
                arrayList.add(utcVar4);
            }
            ttcVar.b = this.P;
            ttcVar.c = this.Q;
            ttcVar.d = this.R;
            ttcVar.e = this.g0;
            ttcVar.g = this.h0;
            ttcVar.f = this.i0;
            ttcVar.h = this.j0;
            ttcVar.i = this.n0;
            q0.put(r(), ttcVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.g0 != null ? ", styled / edited" : "");
            sb.append(")");
            ue4.b(sb.toString());
        }
        this.g0 = null;
        this.i0 = null;
        this.k0 = false;
        if (!z || (ntcVar2 = this.L) == null || !ntcVar2.R) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (ntcVar = this.L) != null && ntcVar.R) {
            ntcVar.R = false;
            ntcVar.f0 = -1;
            ntcVar.invalidate();
        }
        ol.r(this.I);
        DictationAsr.a0(this.o0);
        ol.r(this.m0);
        ol.r(this.l0);
        if (m9f.a == this) {
            m9f.a = null;
        }
        dq3 dq3Var2 = this.f;
        if (dq3Var2 != null) {
            dq3Var2.c();
            this.f = null;
        }
        so3 so3Var = this.d;
        if (so3Var != null) {
            so3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (ytcVar = this.h) == null) {
            return;
        }
        ytcVar.m();
    }

    public final void l(boolean z) {
        l7 l7Var = this.Y;
        if (l7Var == null) {
            return;
        }
        this.Y = null;
        String obj = l7Var.getText() == null ? this.n : l7Var.getText().toString();
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.D(arrayList, null, false);
        }
        if (l7Var.hasFocus()) {
            ol.u1(l7Var);
        }
        ol.C2(l7Var);
    }

    public final void m(Object obj) {
        if (obj == null || this.k0 || this.L == null) {
            return;
        }
        if (this.Y != null) {
            l(false);
        }
        String str = this.i0;
        if (str == null) {
            str = this.n.trim();
            this.i0 = str;
            this.j0 = this.g0 != null;
        }
        if (str.isEmpty()) {
            return;
        }
        this.k0 = true;
        this.L.setBusy(true);
        StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
        c cVar = this.b;
        cVar.getClass();
        sb.append(obj instanceof zn3 ? ((zn3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        ue4.b(sb.toString());
        cVar.f(obj, str, new f14(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(ByteBuffer byteBuffer, int i, int i2, int i3) {
        so3 so3Var = this.d;
        bqb bqbVar = this.e;
        if (so3Var == null || bqbVar == null) {
            return;
        }
        this.E = i2;
        this.F = i3;
        this.y++;
        this.w += i;
        int c = bqbVar.c(byteBuffer, i, i2);
        if (bqbVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            ue4.l("VoiceLive: recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) bqbVar.g;
            if (c > 0) {
                synchronized (so3Var.a) {
                    if (so3Var.d) {
                        return;
                    }
                    so3Var.a(c, bArr);
                    int i4 = c / 2;
                    for (int i5 = 0; i5 < i4; i5++) {
                        int i6 = i5 << 1;
                        double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                        so3Var.h = (d * d) + so3Var.h;
                    }
                    int i7 = so3Var.i + i4;
                    so3Var.i = i7;
                    if (i7 >= 1600) {
                        double sqrt = Math.sqrt(so3Var.h / Math.max(1, i7));
                        so3Var.h = 0.0d;
                        so3Var.i = 0;
                        yp3 yp3Var = so3Var.g;
                        if (yp3Var != null) {
                            yp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void o(dq3 dq3Var, String str, int i) {
        if (dq3Var == this.f || dq3Var == this.V) {
            if (!this.K) {
                h(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                v(dq3Var, str);
                p();
            }
        }
    }

    public final void p() {
        String str;
        int i;
        ArrayList b = b();
        l7 l7Var = this.Y;
        int i2 = 0;
        if (l7Var != null) {
            Editable text = l7Var.getText();
            if (text != null) {
                int i3 = this.a0;
                if (i3 < 0 || this.c0.length() + i3 != text.length() || !text.toString().substring(this.a0).equals(this.c0)) {
                    this.Z = Math.min(this.d0, b.size());
                    this.a0 = text.length();
                    this.c0 = "";
                }
                if (this.Z > b.size()) {
                    this.Z = b.size();
                }
                this.d0 = b.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.Z; i4 < b.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((utc) b.get(i4)).a);
                }
                if (sb.length() == 0 && this.c0.isEmpty()) {
                    return;
                }
                if (sb.length() > 0 && (i = this.a0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                    i2 = 1;
                }
                if (sb.length() != 0) {
                    str = (i2 != 0 ? " " : "") + ((Object) sb);
                }
                if (str.equals(this.c0)) {
                    return;
                }
                text.replace(this.a0, text.length(), str);
                this.c0 = str;
                return;
            }
            return;
        }
        if (this.g0 != null) {
            if (this.h0 > b.size()) {
                this.h0 = b.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.g0);
            StringBuilder sb2 = new StringBuilder(this.g0);
            for (int i5 = this.h0; i5 < b.size(); i5++) {
                arrayList.add(((utc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((utc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            ntc ntcVar = this.L;
            if (ntcVar != null) {
                ntcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] j = j(b, this.Q, this.R);
        boolean[] j2 = this.U ? j(b, this.S, this.T) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (j2 == null || !j2[i2] || !j[i2]) {
                arrayList2.add(((utc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((utc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        ntc ntcVar2 = this.L;
        if (ntcVar2 != null) {
            ntcVar2.D(arrayList2, Arrays.copyOf(zArr, i6), this.U);
        }
    }

    public final void q() {
        c cVar = this.b;
        osa osaVar = cVar.a.b2;
        if (osaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new ntc(this.a, cVar.a.K4, new c5d(this, osaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != osaVar) {
            ol.C2(this.L);
            int indexOfChild = (a == null || a.getParent() != osaVar) ? -1 : osaVar.indexOfChild(a);
            ntc ntcVar = this.L;
            if (indexOfChild >= 0) {
                osaVar.addView(ntcVar, indexOfChild, sye.c(-1.0f, -1));
            } else {
                osaVar.addView(ntcVar, sye.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        ue4.b("VoiceLive: field shown");
    }

    public final String r() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void s() {
        String[] strArr = DictationAsr.H() ? cp3.K0 : null;
        this.J = strArr;
        ytc ytcVar = this.h;
        if (ytcVar != null) {
            ytcVar.setDetected(strArr);
        }
        ntc ntcVar = this.L;
        if (ntcVar != null) {
            ntcVar.setDetected(this.J);
        }
        pib pibVar = new pib(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        dq3 dq3Var = new dq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, pibVar);
        pibVar.b = dq3Var;
        this.f = dq3Var;
        dq3Var.B = this.d;
        dq3Var.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        float f;
        byte b;
        String str;
        long j;
        long j2;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z = true;
            if (b2 == 0 && yg7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                ttc ttcVar = (ttc) q0.get(r());
                if (ttcVar != null) {
                    rtc rtcVar = this.m0;
                    rtc rtcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = ttcVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        utc utcVar = (utc) obj;
                        utc utcVar2 = new utc(utcVar.a, utcVar.b);
                        utcVar2.c = utcVar.c;
                        arrayList.add(utcVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.N.clear();
                    this.P = ttcVar.b;
                    this.g0 = ttcVar.e;
                    this.h0 = Math.min(ttcVar.g, arrayList.size());
                    this.i0 = ttcVar.f;
                    this.j0 = ttcVar.h;
                    this.n0 = ttcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    Object[] objArr = (ttcVar.c > 0.001f || ttcVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.P > 0) {
                        float f2 = ttcVar.c;
                        this.Q = f2;
                        float f3 = ttcVar.d;
                        this.R = f3;
                        boolean[] j4 = j(arrayList, f2, f3);
                        float f4 = this.Q;
                        float f5 = this.P;
                        long j5 = (long) (f4 * f5);
                        long j6 = (long) (this.R * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (j4[i2]) {
                                j2 = j6;
                            } else {
                                utc utcVar3 = (utc) arrayList.get(i2);
                                j2 = j6;
                                long j7 = j3;
                                utcVar3.b = Math.max(j7, utcVar3.b - j5);
                                long j8 = utcVar3.c;
                                if (j8 >= j7) {
                                    utcVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(utcVar3);
                            }
                            i2++;
                            j6 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j6 - j5);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != false) {
                        this.Q = fArr[0];
                        this.R = fArr[z3 ? 1 : 0];
                    }
                    ue4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    ntc ntcVar = this.L;
                    if (ntcVar != null) {
                        ntcVar.setListening(false);
                        this.L.setPaused(z3);
                        this.L.setRevertShown(this.i0 != null);
                        ntc ntcVar2 = this.L;
                        ntcVar2.F();
                        ntcVar2.W = 1.0f;
                        boolean z4 = ntcVar2.T;
                        ntcVar2.a0 = z4 ? 1.0f : 0.0f;
                        ntcVar2.U0 = z4 ? 1.0f : 0.0f;
                        ntcVar2.b0 = 0.0f;
                        ntcVar2.F0 = -1.0f;
                        ntcVar2.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    ol.r(rtcVar2);
                    ol.e3(rtcVar2, 50L);
                    ol.r(rtcVar);
                    ol.e3(rtcVar, 250L);
                    return;
                }
            } else {
                f = 0.999f;
            }
            byte b3 = this.c;
            c cVar = this.b;
            byte b4 = 2;
            if (b3 == 4) {
                if (!cVar.d()) {
                    if (this.b.c()) {
                        return;
                    }
                    k("draft gone", true);
                    return;
                }
                ol.r(this.X);
                dq3 dq3Var = this.V;
                if (dq3Var != null) {
                    this.V = null;
                    dq3Var.c();
                    g();
                }
                g();
                float f6 = this.Q;
                long j9 = this.P;
                float f7 = j9;
                long j10 = (long) (f6 * f7);
                float f8 = this.R;
                long j11 = (long) (f7 * f8);
                if (j9 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.O = j9;
                    ue4.b("VoiceLive: field: resumed at " + this.O + " ms");
                } else {
                    boolean[] j12 = j(this.M, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.M.size()) {
                        if (j12[i3]) {
                            j = j11;
                        } else {
                            utc utcVar4 = (utc) this.M.get(i3);
                            j = j11;
                            utcVar4.b = Math.max(0L, utcVar4.b - j10);
                            long j13 = utcVar4.c;
                            if (j13 >= 0) {
                                utcVar4.c = Math.max(0L, j13 - j10);
                            }
                            arrayList4.add(utcVar4);
                        }
                        i3++;
                        j11 = j;
                    }
                    long j14 = j11;
                    this.M.clear();
                    this.M.addAll(arrayList4);
                    this.O = Math.max(0L, j14 - j10);
                    StringBuilder o = np8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j14);
                    o.append(" ms, ");
                    o.append(this.M.size());
                    o.append(" words kept");
                    ue4.b(o.toString());
                }
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                if (this.g0 != null) {
                    this.h0 = this.M.size();
                }
                if (this.Y != null) {
                    int size2 = this.M.size();
                    this.d0 = size2;
                    this.Z = size2;
                    this.a0 = this.Y.length();
                    this.c0 = "";
                }
                this.d = new so3();
                this.e = new bqb((byte) 1);
                m9f.a = this;
                this.c = (byte) 2;
                s();
                ntc ntcVar3 = this.L;
                if (ntcVar3 != null) {
                    ntcVar3.setPaused(false);
                    this.L.setListening(true);
                }
                c();
                DictationAsr.a0(this.o0);
                DictationAsr.i(this.o0);
                u();
                p();
                ol.r(this.m0);
                ol.e3(this.m0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!l9f.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().I() || cVar2.a.Q3 != null) && this.b.c()) {
                        rtc rtcVar3 = this.X;
                        this.c = (byte) 4;
                        ol.r(this.l0);
                        this.P = this.O + (this.d != null ? r2.c() / 32 : 0L);
                        if (m9f.a == this) {
                            m9f.a = null;
                        }
                        dq3 dq3Var2 = this.f;
                        if (dq3Var2 != null) {
                            this.V = dq3Var2;
                            this.f = null;
                            so3 so3Var = this.d;
                            if (so3Var != null) {
                                so3Var.d();
                            }
                            this.V.o();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        ue4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        ntc ntcVar4 = this.L;
                        if (ntcVar4 != null) {
                            ntcVar4.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        ol.r(rtcVar3);
                        ol.e3(rtcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    k("not recording", true);
                    return;
                }
                return;
            }
            byte b5 = 1;
            if (this.c == 0) {
                if (p0) {
                    b = 2;
                } else {
                    p0 = true;
                    StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                    StringBuilder sb2 = new StringBuilder();
                    int[] iArr = {1000, 12000};
                    int i4 = 0;
                    while (i4 < b4) {
                        int i5 = iArr[i4];
                        bqb bqbVar = new bqb((byte) 1);
                        ByteBuffer allocate = ByteBuffer.allocate(19200);
                        int i6 = 0;
                        while (i6 < 9600) {
                            byte b6 = b4;
                            short sin = (short) (Math.sin(((i5 * 6.283185307179586d) * i6) / 48000.0d) * 16000.0d);
                            int i7 = i6 << 1;
                            allocate.put(i7, (byte) sin);
                            allocate.put(i7 + 1, (byte) (sin >> 8));
                            i6++;
                            b4 = b6;
                        }
                        byte b7 = b4;
                        int c = bqbVar.c(allocate, 19200, 48000);
                        byte[] bArr = (byte[]) bqbVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = ds7.d3; i9 < c / 2; i9++) {
                            int i10 = i9 << 1;
                            double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                            d += d2 * d2;
                            i8++;
                        }
                        double log10 = Math.log10(Math.max(1.0E-9d, Math.sqrt(d / Math.max(1, i8)) / 11313.708498984759d)) * 20.0d;
                        sb2.append(i5);
                        sb2.append("Hz=");
                        sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(log10)));
                        sb2.append("dB ");
                        i4++;
                        b4 = b7;
                    }
                    b = b4;
                    sb.append(sb2.toString().trim());
                    ue4.b(sb.toString());
                }
                this.d = new so3();
                this.e = new bqb((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                this.K = yg7.e1().getBoolean("design_voice_live_field", true);
                this.M.clear();
                this.N.clear();
                this.O = 0L;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                m9f.a = this;
                ol.r(this.m0);
                ol.e3(this.m0, 250L);
                ue4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5 && this.b.a.W0()) {
                this.c = b;
                this.n0 = null;
                this.s = SystemClock.elapsedRealtime();
                StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                sb3.append((this.d.c() * 1000) / 32000);
                sb3.append(" ms, chunks=");
                sb3.append(this.y);
                sb3.append(" rate=");
                sb3.append((int) this.E);
                sb3.append(" source=");
                byte b8 = this.F;
                sb3.append(b8 == 1 ? "MediaController" : b8 == 2 ? "AudioRecorderV2" : "none");
                sb3.append(" (");
                sb3.append(this.s - this.r);
                sb3.append(" ms since start)");
                ue4.b(sb3.toString());
                s();
                if (this.K) {
                    q();
                } else {
                    c cVar3 = this.b;
                    osa osaVar = cVar3.a.b2;
                    if (osaVar != null) {
                        if (this.h == null) {
                            this.h = new ytc(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != osaVar) ? -1 : osaVar.indexOfChild(a);
                        if (this.h.getParent() != osaVar || (indexOfChild >= 0 && osaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            ol.C2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != osaVar) ? -1 : osaVar.indexOfChild(a);
                            ytc ytcVar = this.h;
                            if (indexOfChild2 >= 0) {
                                osaVar.addView(ytcVar, indexOfChild2, sye.e(-1, -1, 80));
                            } else {
                                osaVar.addView(ytcVar, sye.e(-1, -1, 80));
                                ue4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        ytc ytcVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = wtb.Pe;
                        int i12 = ChatActivityEnterView.Y7;
                        ytcVar2.setAccent(chatActivityEnterView2.J0(i11) | (-16777216));
                        ytc ytcVar3 = this.h;
                        TextPaint textPaint = ytcVar3.d;
                        TextPaint textPaint2 = ytcVar3.c;
                        int i13 = wtb.d6;
                        rtb rtbVar = ytcVar3.b;
                        ytcVar3.j0 = ol.B(wtb.v0(i13, rtbVar)) < 0.5f;
                        int v0 = wtb.v0(wtb.G6, rtbVar) | (-16777216);
                        ytcVar3.k0 = v0;
                        textPaint2.setColor(v0);
                        int i14 = ytcVar3.k0;
                        ytc.b2 = i14;
                        boolean z5 = ytcVar3.j0;
                        int i15 = ytcVar3.l0;
                        ytc.a2 = z5 ? lo2.f(0.12f, i15, -1) : lo2.f(0.32f, i15, i14);
                        ytc.c2 = ol.M(7.0f);
                        textPaint.setColor(wtb.p1(ytcVar3.j0 ? 0.42f : 0.36f, ytcVar3.k0));
                        ytcVar3.m0 = Build.VERSION.SDK_INT >= 31 && lka.o() != 0;
                        ytcVar3.r = 0;
                        ytcVar3.s.setColor(ytcVar3.j0 ? 0 : 335544320);
                        ytcVar3.n0 = "";
                        ytcVar3.B1 = -1;
                        ytcVar3.o0 = null;
                        ytcVar3.r0.clear();
                        ytcVar3.X0 = true;
                        ytcVar3.G0 = 0.0f;
                        ytcVar3.F0 = 0.0f;
                        ytcVar3.H0 = 0.0f;
                        ytcVar3.I0 = 0.0f;
                        ytcVar3.K0 = -1.0f;
                        ytcVar3.J0 = -1.0f;
                        ytcVar3.M0 = -1.0f;
                        ytcVar3.O0 = false;
                        ytcVar3.setStyleIcon(null);
                        ytcVar3.P0 = false;
                        ytcVar3.S0 = false;
                        ytcVar3.A1 = null;
                        ytcVar3.S1 = false;
                        ytcVar3.C1 = false;
                        ytcVar3.G1 = null;
                        ytcVar3.H1.clear();
                        textPaint2.setShader(null);
                        ytcVar3.V0 = 0L;
                        ytcVar3.W0 = 0.0f;
                        ytcVar3.D0 = true;
                        ytcVar3.a1 = 0.0f;
                        ytcVar3.b1 = 0.0f;
                        ytcVar3.c1 = true;
                        ytcVar3.d1 = 1.0f;
                        ytcVar3.e1 = 0.0f;
                        ytcVar3.o1 = -1;
                        Arrays.fill(ytcVar3.p1, 0.0f);
                        ytcVar3.Q = null;
                        ytcVar3.R = 0.0f;
                        ytcVar3.S = 0.0f;
                        ytcVar3.b0 = false;
                        ytcVar3.T.setEmpty();
                        ytcVar3.N = null;
                        dy dyVar = ytcVar3.O;
                        if (dyVar == null) {
                            dyVar = new dy(ytcVar3, textPaint.getTextSize());
                            ytcVar3.O = dyVar;
                        }
                        dyVar.i(ytcVar3.L, false);
                        ytcVar3.s0 = true;
                        ytcVar3.u0 = SystemClock.uptimeMillis();
                        ytcVar3.w0 = 0L;
                        ytcVar3.i0 = 0L;
                        ytcVar3.setVisibility(0);
                        ytcVar3.invalidate();
                        ue4.b("VoiceLive: overlay shown at index " + osaVar.indexOfChild(this.h) + "/" + osaVar.getChildCount());
                    }
                }
                ytc ytcVar4 = this.h;
                if (ytcVar4 != null) {
                    ytcVar4.setDetected(this.J);
                }
                ntc ntcVar5 = this.L;
                if (ntcVar5 != null) {
                    ntcVar5.setDetected(this.J);
                }
                ntc ntcVar6 = this.L;
                if (ntcVar6 != null && this.K && (str = this.n0) != null) {
                    ntcVar6.setLanguage(str);
                }
                c();
                DictationAsr.a0(this.o0);
                DictationAsr.i(this.o0);
                u();
                ol.e3(this.l0, 1500L);
            }
        }
    }

    public final void u() {
        String a0 = DictationAsr.P(new long[2]) ? of6.a0(null, null, 2131744967, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        ytc ytcVar = this.h;
        if (ytcVar != null) {
            ytcVar.setPlaceholder(a0);
        }
        ntc ntcVar = this.L;
        if (ntcVar == null || !this.K) {
            return;
        }
        ntcVar.setPlaceholder(a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[LOOP:1: B:23:0x0086->B:25:0x008e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(dq3 dq3Var, String str) {
        int i;
        int min;
        long j;
        long max;
        int length;
        int i2;
        int[] iArr;
        long j2;
        long j3;
        int i3;
        long j4;
        int i4;
        String[] split = str == null ? new String[0] : str.trim().split("\\s+");
        int i5 = 0;
        for (String str2 : split) {
            if (!str2.isEmpty()) {
                i5++;
            }
        }
        qo3 qo3Var = dq3Var.o;
        int i6 = qo3Var != null ? qo3Var.o : -1;
        if (i6 < 0) {
            so3 so3Var = this.d;
            if (so3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.O;
                min = Math.min(this.N.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((utc) this.N.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.M.isEmpty();
                    long j5 = this.O;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((utc) z00.g(1, this.M)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.N.size() > i5) {
                    ig4.v(1, this.N);
                }
                length = split.length;
                i2 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i2 < length) {
                    String str3 = split[i2];
                    if (str3.isEmpty()) {
                        j4 = max2;
                        j3 = j;
                        i3 = i10;
                        i4 = length;
                    } else {
                        j3 = j;
                        if (i9 < min) {
                            ((utc) this.N.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.N.add(new utc(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
                        }
                        i9++;
                    }
                    i2++;
                    length = i4;
                    max2 = j4;
                    i7 = 1;
                    i10 = i3;
                    j = j3;
                }
                long j6 = j;
                qo3 qo3Var2 = dq3Var.o;
                iArr = qo3Var2 == null ? qo3Var2.g : null;
                if (iArr != null || iArr.length < 4 || str == null) {
                    return;
                }
                int length2 = split.length;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (i11 < length2) {
                    String str4 = split[i11];
                    if (str4.isEmpty()) {
                        j2 = j6;
                    } else {
                        int indexOf = str.indexOf(str4, i12);
                        if (indexOf < 0) {
                            return;
                        }
                        int length3 = str4.length() + indexOf;
                        long j7 = -1;
                        long j8 = -1;
                        while (true) {
                            int i15 = i14 + 3;
                            if (i15 >= iArr.length || iArr[i14 + 1] > length3) {
                                break;
                            }
                            if (iArr[i14] >= indexOf) {
                                if (j8 < j6) {
                                    j8 = iArr[i14 + 2];
                                }
                                j7 = iArr[i15];
                            }
                            i14 += 4;
                        }
                        if (j7 < j6 || i13 >= this.N.size()) {
                            j2 = j6;
                        } else {
                            utc utcVar = (utc) this.N.get(i13);
                            long j9 = this.O;
                            utcVar.b = j7 + j9;
                            j2 = j6;
                            utcVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = so3Var.c();
        }
        i = i6 / 32;
        long max22 = Math.max(0L, i - 350) + this.O;
        min = Math.min(this.N.size(), i5);
        int i72 = 1;
        if (min <= 0) {
        }
        int i82 = i5 - min;
        while (this.N.size() > i5) {
        }
        length = split.length;
        i2 = 0;
        int i92 = 0;
        int i102 = 0;
        while (i2 < length) {
        }
        long j62 = j;
        qo3 qo3Var22 = dq3Var.o;
        if (qo3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // cq3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
