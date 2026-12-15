// default package

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class wxc implements yq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public final sxc I;
    public String[] J;
    public boolean K;
    public nxc L;
    public long O;
    public long P;
    public boolean U;
    public zq3 V;
    public final sxc X;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public op3 d;
    public int d0;
    public bub e;
    public zq3 f;
    public String g0;
    public zxc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public final oxc l0;
    public String n0;
    public final oxc o0;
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
    public final sxc m0 = new sxc(this, 2);

    public wxc(Context context, c cVar) {
        byte b = 0;
        this.I = new sxc(this, b);
        byte b2 = 1;
        this.X = new sxc(this, b2);
        this.l0 = new oxc(this, b);
        this.o0 = new oxc(this, b2);
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList x(String[] strArr, boolean z, qmc qmcVar) {
        qmc qmcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            hp3 W = DictationAsr.W(str);
            String[] d = W != null ? W.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                qmcVar2 = qmcVar;
            } else {
                String x0 = DictationAsr.x0(W, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(xp3.R(d[i4]));
                    if (!z && DictationAsr.E(str) && d[i4].equals(x0)) {
                        i3 = i4;
                    }
                }
                qmcVar2 = qmcVar;
                arrayList.add(new txc(xp3.S(x0), arrayList2, i3, new kr2((Object) str, (Object) d, (Object) qmcVar2, i2, (byte) 8)));
            }
            qmcVar = qmcVar2;
            i = i2;
        }
        return arrayList;
    }

    public static String y(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (Character.isLetterOrDigit(codePointAt)) {
                sb.appendCodePoint(Character.toLowerCase(codePointAt));
            }
            i += Character.charCount(codePointAt);
        }
        return sb.length() == 0 ? str : sb.toString();
    }

    @Override // yq3
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = zs8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            zf4.b(p.toString());
            this.f = null;
            if (rdf.a == this) {
                rdf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            zxc zxcVar = this.h;
            if (isEmpty) {
                if (zxcVar != null) {
                    zxcVar.m();
                }
            } else if (zxcVar != null) {
                zxcVar.setText(this.n);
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
        String s0 = DictationAsr.s0();
        if (s0 != null) {
            String L = xp3.L(s0);
            zxc zxcVar = this.h;
            if (zxcVar != null) {
                zxcVar.setLanguage(L);
            }
            nxc nxcVar = this.L;
            if (nxcVar == null || !this.K) {
                return;
            }
            this.n0 = L;
            nxcVar.setLanguage(L);
        }
    }

    @Override // yq3
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                nxc nxcVar = this.L;
                if (nxcVar != null) {
                    nxcVar.setLevel(f);
                    return;
                }
                return;
            }
            zxc zxcVar = this.h;
            if (zxcVar != null) {
                zxcVar.setLevel(f);
            }
        }
    }

    @Override // yq3
    public final void f(String str) {
        i(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] h(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((vxc) arrayList.get(i)).b;
                    long max = ((((vxc) arrayList.get(i)).c >= 0 ? ((vxc) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override // yq3
    public final void i(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            zxc zxcVar = this.h;
            if (zxcVar != null) {
                zxcVar.t(i, str);
            }
        }
    }

    @Override // yq3
    public final void j(String str) {
        String L = str == null ? null : xp3.L(str);
        zxc zxcVar = this.h;
        if (zxcVar != null && this.c == 2) {
            zxcVar.setLanguage(L);
        }
        nxc nxcVar = this.L;
        if (nxcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            nxcVar.setLanguage(L);
        }
    }

    public final void k(String str, boolean z) {
        zxc zxcVar;
        nxc nxcVar;
        nxc nxcVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.L == null) {
            return;
        }
        boolean z2 = this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.K && this.c != 0 && !z2) {
            q0.remove(r());
        }
        if (this.c != 0) {
            StringBuilder p = zs8.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            o40.q(this.y, p);
        }
        this.c = (byte) 0;
        this.H = null;
        bm.r(this.X);
        zq3 zq3Var = this.V;
        if (zq3Var != null) {
            zq3Var.c();
            this.V = null;
        }
        l(true);
        if (z2) {
            if (this.V == null) {
                g();
            }
            uxc uxcVar = new uxc();
            ArrayList arrayList = uxcVar.a;
            ArrayList arrayList2 = this.M;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                vxc vxcVar = (vxc) obj;
                vxc vxcVar2 = new vxc(vxcVar.a, vxcVar.b);
                vxcVar2.c = vxcVar.c;
                arrayList.add(vxcVar2);
            }
            ArrayList arrayList3 = this.N;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                vxc vxcVar3 = (vxc) obj2;
                vxc vxcVar4 = new vxc(vxcVar3.a, vxcVar3.b);
                vxcVar4.c = vxcVar3.c;
                arrayList.add(vxcVar4);
            }
            uxcVar.b = this.P;
            uxcVar.c = this.Q;
            uxcVar.d = this.R;
            uxcVar.e = this.g0;
            uxcVar.g = this.h0;
            uxcVar.f = this.i0;
            uxcVar.h = this.j0;
            uxcVar.i = this.n0;
            q0.put(r(), uxcVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.g0 != null ? ", styled / edited" : "");
            sb.append(")");
            zf4.b(sb.toString());
        }
        this.g0 = null;
        this.i0 = null;
        this.k0 = false;
        if (!z || (nxcVar2 = this.L) == null || !nxcVar2.Q) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (nxcVar = this.L) != null && nxcVar.Q) {
            nxcVar.Q = false;
            nxcVar.e0 = -1;
            nxcVar.invalidate();
        }
        bm.r(this.I);
        DictationAsr.f0(this.o0);
        bm.r(this.m0);
        bm.r(this.l0);
        if (rdf.a == this) {
            rdf.a = null;
        }
        zq3 zq3Var2 = this.f;
        if (zq3Var2 != null) {
            zq3Var2.c();
            this.f = null;
        }
        op3 op3Var = this.d;
        if (op3Var != null) {
            op3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (zxcVar = this.h) == null) {
            return;
        }
        zxcVar.m();
    }

    public final void l(boolean z) {
        n7 n7Var = this.Y;
        if (n7Var == null) {
            return;
        }
        this.Y = null;
        String obj = n7Var.getText() == null ? this.n : n7Var.getText().toString();
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            bm.w1(n7Var);
        }
        bm.E2(n7Var);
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
        sb.append(obj instanceof uo3 ? ((uo3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        zf4.b(sb.toString());
        cVar.f(obj, str, new a24(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    public final void n(int i, ByteBuffer byteBuffer) {
        op3 op3Var = this.d;
        bub bubVar = this.e;
        if (op3Var == null || bubVar == null) {
            return;
        }
        this.E = (char) 48000;
        this.F = (byte) 2;
        this.y++;
        this.w += i;
        int c = bubVar.c(i, byteBuffer);
        if (bubVar.b <= 0) {
            if (this.G) {
                return;
            }
            this.G = true;
            zf4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) bubVar.g;
            if (c > 0) {
                synchronized (op3Var.a) {
                    if (op3Var.d) {
                        return;
                    }
                    op3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        op3Var.h = (d * d) + op3Var.h;
                    }
                    int i5 = op3Var.i + i2;
                    op3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(op3Var.h / Math.max(1, i5));
                        op3Var.h = 0.0d;
                        op3Var.i = 0;
                        uq3 uq3Var = op3Var.g;
                        if (uq3Var != null) {
                            uq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void o(zq3 zq3Var, String str, int i) {
        if (zq3Var == this.f || zq3Var == this.V) {
            if (!this.K) {
                i(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                w(zq3Var, str);
                p();
            }
        }
    }

    public final void p() {
        String str;
        int i;
        ArrayList b = b();
        n7 n7Var = this.Y;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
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
                    sb.append(((vxc) b.get(i4)).a);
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
                arrayList.add(((vxc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((vxc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            nxc nxcVar = this.L;
            if (nxcVar != null) {
                nxcVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] h = h(b, this.Q, this.R);
        boolean[] h2 = this.U ? h(b, this.S, this.T) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (h2 == null || !h2[i2] || !h[i2]) {
                arrayList2.add(((vxc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = h[i2];
                if (!h[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((vxc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        nxc nxcVar2 = this.L;
        if (nxcVar2 != null) {
            nxcVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.U);
        }
    }

    public final void q() {
        c cVar = this.b;
        jwa jwaVar = cVar.a.b2;
        if (jwaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new nxc(this.a, cVar.a.K4, new wha(this, jwaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != jwaVar) {
            bm.E2(this.L);
            int indexOfChild = (a == null || a.getParent() != jwaVar) ? -1 : jwaVar.indexOfChild(a);
            nxc nxcVar = this.L;
            if (indexOfChild >= 0) {
                jwaVar.addView(nxcVar, indexOfChild, x2f.c(-1.0f, -1));
            } else {
                jwaVar.addView(nxcVar, x2f.c(-1.0f, -1));
            }
        }
        this.L.L();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.G();
        zf4.b("VoiceLive: field shown");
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
        String[] strArr = DictationAsr.M() ? xp3.K0 : null;
        this.J = strArr;
        zxc zxcVar = this.h;
        if (zxcVar != null) {
            zxcVar.setDetected(strArr);
        }
        nxc nxcVar = this.L;
        if (nxcVar != null) {
            nxcVar.setDetected(this.J);
        }
        jgc jgcVar = new jgc(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        zq3 zq3Var = new zq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, jgcVar);
        jgcVar.b = zq3Var;
        this.f = zq3Var;
        zq3Var.B = this.d;
        zq3Var.o();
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
            if (b2 == 0 && ij7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                uxc uxcVar = (uxc) q0.get(r());
                if (uxcVar != null) {
                    sxc sxcVar = this.m0;
                    sxc sxcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = uxcVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        vxc vxcVar = (vxc) obj;
                        vxc vxcVar2 = new vxc(vxcVar.a, vxcVar.b);
                        vxcVar2.c = vxcVar.c;
                        arrayList.add(vxcVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.N.clear();
                    this.P = uxcVar.b;
                    this.g0 = uxcVar.e;
                    this.h0 = Math.min(uxcVar.g, arrayList.size());
                    this.i0 = uxcVar.f;
                    this.j0 = uxcVar.h;
                    this.n0 = uxcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    Object[] objArr = (uxcVar.c > 0.001f || uxcVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.P > 0) {
                        float f2 = uxcVar.c;
                        this.Q = f2;
                        float f3 = uxcVar.d;
                        this.R = f3;
                        boolean[] h = h(arrayList, f2, f3);
                        float f4 = this.Q;
                        float f5 = this.P;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.R * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (h[i2]) {
                                j2 = j5;
                            } else {
                                vxc vxcVar3 = (vxc) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                vxcVar3.b = Math.max(j6, vxcVar3.b - j4);
                                long j7 = vxcVar3.c;
                                if (j7 >= j6) {
                                    vxcVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(vxcVar3);
                            }
                            i2++;
                            j5 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j5 - j4);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != false) {
                        this.Q = fArr[0];
                        this.R = fArr[z3 ? 1 : 0];
                    }
                    zf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    nxc nxcVar = this.L;
                    if (nxcVar != null) {
                        nxcVar.setListening(false);
                        this.L.setPaused(z3);
                        this.L.setRevertShown(this.i0 != null);
                        nxc nxcVar2 = this.L;
                        wha whaVar = nxcVar2.a;
                        nxcVar2.G();
                        nxcVar2.V = 1.0f;
                        boolean z4 = nxcVar2.S;
                        nxcVar2.W = z4 ? 1.0f : 0.0f;
                        nxcVar2.T0 = (z4 && whaVar.i()) ? 1.0f : 0.0f;
                        whaVar.getClass();
                        nxcVar2.U0 = ij7.e1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        nxcVar2.a0 = 0.0f;
                        nxcVar2.E0 = -1.0f;
                        nxcVar2.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    bm.r(sxcVar2);
                    bm.g3(sxcVar2, 50L);
                    bm.r(sxcVar);
                    bm.g3(sxcVar, 250L);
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
                bm.r(this.X);
                zq3 zq3Var = this.V;
                if (zq3Var != null) {
                    this.V = null;
                    zq3Var.c();
                    g();
                }
                g();
                float f6 = this.Q;
                long j8 = this.P;
                float f7 = j8;
                long j9 = (long) (f6 * f7);
                float f8 = this.R;
                long j10 = (long) (f7 * f8);
                if (j8 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.O = j8;
                    zf4.b("VoiceLive: field: resumed at " + this.O + " ms");
                } else {
                    boolean[] h2 = h(this.M, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.M.size()) {
                        if (h2[i3]) {
                            j = j10;
                        } else {
                            vxc vxcVar4 = (vxc) this.M.get(i3);
                            j = j10;
                            vxcVar4.b = Math.max(0L, vxcVar4.b - j9);
                            long j11 = vxcVar4.c;
                            if (j11 >= 0) {
                                vxcVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(vxcVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.M.clear();
                    this.M.addAll(arrayList4);
                    this.O = Math.max(0L, j12 - j9);
                    StringBuilder o = zs8.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.M.size());
                    o.append(" words kept");
                    zf4.b(o.toString());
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
                this.d = new op3();
                this.e = new bub((byte) 1);
                rdf.a = this;
                this.c = (byte) 2;
                s();
                nxc nxcVar3 = this.L;
                if (nxcVar3 != null) {
                    nxcVar3.setPaused(false);
                    this.L.setListening(true);
                }
                c();
                DictationAsr.f0(this.o0);
                DictationAsr.j(this.o0);
                v();
                p();
                bm.r(this.m0);
                bm.g3(this.m0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!qdf.a()) {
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
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        sxc sxcVar3 = this.X;
                        this.c = (byte) 4;
                        bm.r(this.l0);
                        this.P = this.O + (this.d != null ? r2.c() / 32 : 0L);
                        if (rdf.a == this) {
                            rdf.a = null;
                        }
                        zq3 zq3Var2 = this.f;
                        if (zq3Var2 != null) {
                            this.V = zq3Var2;
                            this.f = null;
                            op3 op3Var = this.d;
                            if (op3Var != null) {
                                op3Var.d();
                            }
                            this.V.p();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        zf4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        nxc nxcVar4 = this.L;
                        if (nxcVar4 != null) {
                            nxcVar4.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        bm.r(sxcVar3);
                        bm.g3(sxcVar3, 50L);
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
                        bub bubVar = new bub((byte) 1);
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
                        int c = bubVar.c(19200, allocate);
                        byte[] bArr = (byte[]) bubVar.g;
                        double d = 0.0d;
                        int i8 = 0;
                        for (int i9 = ov7.d3; i9 < c / 2; i9++) {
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
                    zf4.b(sb.toString());
                }
                this.d = new op3();
                this.e = new bub((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.E = (char) 0;
                this.F = (byte) 0;
                this.G = false;
                this.n = "";
                this.K = ij7.e1().getBoolean("design_voice_live_field", true);
                this.M.clear();
                this.N.clear();
                this.O = 0L;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                rdf.a = this;
                bm.r(this.m0);
                bm.g3(this.m0, 250L);
                zf4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5 && this.b.a.V0()) {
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
                sb3.append(this.F == 2 ? "AudioRecorderV2" : "none");
                sb3.append(" (");
                sb3.append(this.s - this.r);
                sb3.append(" ms since start)");
                zf4.b(sb3.toString());
                s();
                if (this.K) {
                    q();
                } else {
                    c cVar3 = this.b;
                    jwa jwaVar = cVar3.a.b2;
                    if (jwaVar != null) {
                        if (this.h == null) {
                            this.h = new zxc(this.a, cVar3.a.K4, this);
                        }
                        View a = cVar3.a();
                        int indexOfChild = (a == null || a.getParent() != jwaVar) ? -1 : jwaVar.indexOfChild(a);
                        if (this.h.getParent() != jwaVar || (indexOfChild >= 0 && jwaVar.indexOfChild(this.h) != indexOfChild - 1)) {
                            bm.E2(this.h);
                            int indexOfChild2 = (a == null || a.getParent() != jwaVar) ? -1 : jwaVar.indexOfChild(a);
                            zxc zxcVar = this.h;
                            if (indexOfChild2 >= 0) {
                                jwaVar.addView(zxcVar, indexOfChild2, x2f.e(-1, -1, 80));
                            } else {
                                jwaVar.addView(zxcVar, x2f.e(-1, -1, 80));
                                zf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                            }
                        }
                        zxc zxcVar2 = this.h;
                        ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                        int i11 = vxb.Je;
                        int i12 = ChatActivityEnterView.U7;
                        zxcVar2.setAccent(chatActivityEnterView2.I0(i11) | (-16777216));
                        zxc zxcVar3 = this.h;
                        TextPaint textPaint = zxcVar3.d;
                        TextPaint textPaint2 = zxcVar3.c;
                        int i13 = vxb.X5;
                        rxb rxbVar = zxcVar3.b;
                        zxcVar3.j0 = bm.B(vxb.u0(i13, rxbVar)) < 0.5f;
                        int u0 = vxb.u0(vxb.A6, rxbVar) | (-16777216);
                        zxcVar3.k0 = u0;
                        textPaint2.setColor(u0);
                        int i14 = zxcVar3.k0;
                        zxc.b2 = i14;
                        boolean z5 = zxcVar3.j0;
                        int i15 = zxcVar3.l0;
                        zxc.a2 = z5 ? hp2.f(0.12f, i15, -1) : hp2.f(0.32f, i15, i14);
                        zxc.c2 = bm.M(7.0f);
                        textPaint.setColor(vxb.p1(zxcVar3.j0 ? 0.42f : 0.36f, zxcVar3.k0));
                        zxcVar3.m0 = Build.VERSION.SDK_INT >= 31 && doa.o() != 0;
                        zxcVar3.r = 0;
                        zxcVar3.s.setColor(zxcVar3.j0 ? 0 : 335544320);
                        zxcVar3.n0 = "";
                        zxcVar3.B1 = -1;
                        zxcVar3.o0 = null;
                        zxcVar3.r0.clear();
                        zxcVar3.X0 = true;
                        zxcVar3.G0 = 0.0f;
                        zxcVar3.F0 = 0.0f;
                        zxcVar3.H0 = 0.0f;
                        zxcVar3.I0 = 0.0f;
                        zxcVar3.K0 = -1.0f;
                        zxcVar3.J0 = -1.0f;
                        zxcVar3.M0 = -1.0f;
                        zxcVar3.O0 = false;
                        zxcVar3.setStyleIcon(null);
                        zxcVar3.P0 = false;
                        zxcVar3.S0 = false;
                        zxcVar3.A1 = null;
                        zxcVar3.S1 = false;
                        zxcVar3.C1 = false;
                        zxcVar3.G1 = null;
                        zxcVar3.H1.clear();
                        textPaint2.setShader(null);
                        zxcVar3.V0 = 0L;
                        zxcVar3.W0 = 0.0f;
                        zxcVar3.D0 = true;
                        zxcVar3.a1 = 0.0f;
                        zxcVar3.b1 = 0.0f;
                        zxcVar3.c1 = true;
                        zxcVar3.d1 = 1.0f;
                        zxcVar3.e1 = 0.0f;
                        zxcVar3.o1 = -1;
                        Arrays.fill(zxcVar3.p1, 0.0f);
                        zxcVar3.Q = null;
                        zxcVar3.R = 0.0f;
                        zxcVar3.S = 0.0f;
                        zxcVar3.b0 = false;
                        zxcVar3.T.setEmpty();
                        zxcVar3.N = null;
                        oy oyVar = zxcVar3.O;
                        if (oyVar == null) {
                            oyVar = new oy(zxcVar3, textPaint.getTextSize());
                            zxcVar3.O = oyVar;
                        }
                        oyVar.i(zxcVar3.L, false);
                        zxcVar3.s0 = true;
                        zxcVar3.u0 = SystemClock.uptimeMillis();
                        zxcVar3.w0 = 0L;
                        zxcVar3.i0 = 0L;
                        zxcVar3.setVisibility(0);
                        zxcVar3.invalidate();
                        zf4.b("VoiceLive: overlay shown at index " + jwaVar.indexOfChild(this.h) + "/" + jwaVar.getChildCount());
                    }
                }
                zxc zxcVar4 = this.h;
                if (zxcVar4 != null) {
                    zxcVar4.setDetected(this.J);
                }
                nxc nxcVar5 = this.L;
                if (nxcVar5 != null) {
                    nxcVar5.setDetected(this.J);
                }
                nxc nxcVar6 = this.L;
                if (nxcVar6 != null && this.K && (str = this.n0) != null) {
                    nxcVar6.setLanguage(str);
                }
                c();
                DictationAsr.f0(this.o0);
                DictationAsr.j(this.o0);
                v();
                bm.g3(this.l0, 1500L);
            }
        }
    }

    public final int[] u(long j, long j2, String str) {
        ArrayList b = b();
        boolean[] h = h(b, this.Q, this.R);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < b.size(); i++) {
            vxc vxcVar = (vxc) b.get(i);
            long j4 = vxcVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, vxcVar.b - 900);
            }
            j3 = vxcVar.b;
            if (!h[i]) {
                arrayList.add(y(vxcVar.a));
                arrayList2.add(Long.valueOf(j4));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            while (i2 < str.length() && Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            int i3 = i2;
            while (i3 < str.length() && !Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            if (i3 > i2) {
                arrayList3.add(y(str.substring(i2, i3)));
                arrayList4.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        int size = arrayList3.size();
        int size2 = arrayList.size();
        if (size == 0 || size2 == 0 || size * size2 > 4000000) {
            return null;
        }
        int[] iArr = new int[size];
        Arrays.fill(iArr, -1);
        char c = 2;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, size + 1, size2 + 1);
        for (int i4 = size - 1; i4 >= 0; i4--) {
            int i5 = size2 - 1;
            while (i5 >= 0) {
                char c2 = c;
                sArr[i4][i5] = (short) (((String) arrayList3.get(i4)).equals(arrayList.get(i5)) ? sArr[i4 + 1][i5 + 1] + 1 : Math.max((int) sArr[i4 + 1][i5], (int) sArr[i4][i5 + 1]));
                i5--;
                c = c2;
            }
        }
        int i6 = 0;
        int i7 = 0;
        while (i6 < size && i7 < size2) {
            if (((String) arrayList3.get(i6)).equals(arrayList.get(i7))) {
                iArr[i6] = i7;
                i6++;
                i7++;
            } else {
                int i8 = i6 + 1;
                int i9 = i7 + 1;
                if (sArr[i8][i7] >= sArr[i6][i9]) {
                    i6 = i8;
                } else {
                    i7 = i9;
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        long j5 = -1;
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = iArr[i10];
            if (i11 >= 0) {
                long longValue = ((Long) arrayList2.get(i11)).longValue() - j;
                if (j2 > j) {
                    longValue = Math.min(longValue, j2 - j);
                }
                long max = Math.max(0L, longValue);
                if (max >= j5) {
                    arrayList5.add((Integer) arrayList4.get(i10));
                    arrayList5.add(Integer.valueOf((int) max));
                    j5 = max;
                }
            }
        }
        if (arrayList5.isEmpty()) {
            return null;
        }
        int size3 = arrayList5.size() / 2;
        int i12 = (size3 + 2047) / 2048;
        int[] iArr2 = new int[(((size3 + i12) - 1) / i12) << 1];
        int i13 = 0;
        for (int i14 = 0; i14 < size3; i14 += i12) {
            int i15 = i13 + 1;
            int i16 = i14 << 1;
            iArr2[i13] = ((Integer) arrayList5.get(i16)).intValue();
            i13 += 2;
            iArr2[i15] = ((Integer) arrayList5.get(i16 + 1)).intValue();
        }
        return iArr2;
    }

    public final void v() {
        String a0 = DictationAsr.U(new long[2]) ? fi6.a0(null, null, 2131744886, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        zxc zxcVar = this.h;
        if (zxcVar != null) {
            zxcVar.setPlaceholder(a0);
        }
        nxc nxcVar = this.L;
        if (nxcVar == null || !this.K) {
            return;
        }
        nxcVar.setPlaceholder(a0);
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
    public final void w(zq3 zq3Var, String str) {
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
        mp3 mp3Var = zq3Var.o;
        int i6 = mp3Var != null ? mp3Var.q : -1;
        if (i6 < 0) {
            op3 op3Var = this.d;
            if (op3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.O;
                min = Math.min(this.N.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((vxc) this.N.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.M.isEmpty();
                    long j5 = this.O;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((vxc) o40.h(1, this.M)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.N.size() > i5) {
                    go4.v(1, this.N);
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
                            ((vxc) this.N.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.N.add(new vxc(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                mp3 mp3Var2 = zq3Var.o;
                iArr = mp3Var2 == null ? mp3Var2.g : null;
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
                            vxc vxcVar = (vxc) this.N.get(i13);
                            long j9 = this.O;
                            vxcVar.b = j7 + j9;
                            j2 = j6;
                            vxcVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = op3Var.c();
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
        mp3 mp3Var22 = zq3Var.o;
        if (mp3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // yq3
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
