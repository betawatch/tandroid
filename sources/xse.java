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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class xse implements pu3 {
    public static boolean v0;
    public static final HashMap w0 = new HashMap();
    public volatile char H;
    public volatile byte I;
    public volatile boolean J;
    public qu3 K;
    public xi2 L;
    public final nse M;
    public String N;
    public final rse O;
    public String[] P;
    public boolean Q;
    public mse R;
    public long U;
    public long V;
    public final Context a;
    public boolean a0;
    public final c b;
    public qu3 b0;
    public dt3 d;
    public final rse d0;
    public imd e;
    public n7 e0;
    public qu3 f;
    public int f0;
    public int g0;
    public ate h;
    public float h0;
    public int j0;
    public String m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public long r;
    public final nse r0;
    public long s;
    public final rse s0;
    public String t0;
    public final nse u0;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final ArrayList S = new ArrayList();
    public final ArrayList T = new ArrayList();
    public float W = 0.0f;
    public float X = 1.0f;
    public float Y = 0.0f;
    public float Z = 1.0f;
    public final float[] c0 = new float[3];
    public String i0 = "";
    public final int[] k0 = new int[2];
    public final int[] l0 = new int[2];

    public xse(Context context, c cVar) {
        byte b = 0;
        this.M = new nse(this, b);
        this.O = new rse(this, b);
        byte b2 = 1;
        this.d0 = new rse(this, b2);
        byte b3 = 2;
        this.r0 = new nse(this, b2);
        this.s0 = new rse(this, b3);
        this.u0 = new nse(this, b3);
        this.a = context;
        this.b = cVar;
    }

    public static String A(String str) {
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

    public static ArrayList z(String[] strArr, boolean z, ege egeVar) {
        ege egeVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            xs3 j0 = DictationAsr.j0(str);
            String[] d = j0 != null ? j0.d(str) : new String[0];
            if (d.length < 2) {
                arrayList.add(null);
                egeVar2 = egeVar;
            } else {
                String M0 = DictationAsr.M0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < d.length; i4++) {
                    arrayList2.add(mt3.R(d[i4]));
                    if (!z && DictationAsr.Q(str) && d[i4].equals(M0)) {
                        i3 = i4;
                    }
                }
                egeVar2 = egeVar;
                arrayList.add(new tse(mt3.S(M0), arrayList2, i3, new jt2((Object) str, (Object) d, (Object) egeVar2, i2, (byte) 12)));
            }
            egeVar = egeVar2;
            i = i2;
        }
        return arrayList;
    }

    public final ArrayList a() {
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        ArrayList arrayList2 = this.T;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void b() {
        String G0 = DictationAsr.G0();
        if (G0 != null) {
            String L = mt3.L(G0);
            ate ateVar = this.h;
            if (ateVar != null) {
                ateVar.setLanguage(L);
            }
            mse mseVar = this.R;
            if (mseVar == null || !this.Q) {
                return;
            }
            this.t0 = L;
            mseVar.setLanguage(L);
        }
    }

    public final void c() {
        ArrayList arrayList = this.S;
        ArrayList arrayList2 = this.T;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] d(ArrayList arrayList, float f, float f2) {
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.V;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = j;
                long j2 = (long) (f * f3);
                long j3 = (long) (f2 * f3);
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((wse) arrayList.get(i)).b;
                    long max = ((((wse) arrayList.get(i)).c >= 0 ? ((wse) arrayList.get(i)).c : Math.max(j4, j5 - 900)) + j5) / 2;
                    zArr[i] = max < j2 || max > j3;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override // pu3
    public final void e(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = g09.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            lk4.b(p.toString());
            this.f = null;
            if (o9h.a == this) {
                o9h.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            ate ateVar = this.h;
            if (isEmpty) {
                if (ateVar != null) {
                    ateVar.m();
                }
            } else if (ateVar != null) {
                ateVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    @Override // pu3
    public final void g(float f) {
        if (this.c == 2) {
            if (this.Q) {
                mse mseVar = this.R;
                if (mseVar != null) {
                    mseVar.setLevel(f);
                    return;
                }
                return;
            }
            ate ateVar = this.h;
            if (ateVar != null) {
                ateVar.setLevel(f);
            }
        }
    }

    public final void h(boolean z) {
        an.r(this.M);
        xi2 xi2Var = this.L;
        qu3 qu3Var = this.K;
        this.L = null;
        this.K = null;
        if (xi2Var == null) {
            return;
        }
        if (z && qu3Var != null) {
            lk4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            qu3Var.c();
        }
        c();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wse wseVar = (wse) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(wseVar.a);
        }
        xi2Var.a(o(0L, -1L, sb.toString()));
    }

    @Override // pu3
    public final void i(String str) {
        j(-1, str);
    }

    @Override // pu3
    public final void j(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            ate ateVar = this.h;
            if (ateVar != null) {
                ateVar.t(i, str);
            }
        }
    }

    public final void k(String str, boolean z) {
        ate ateVar;
        mse mseVar;
        mse mseVar2;
        byte b = this.c;
        if (b == 0 && this.h == null && this.R == null) {
            return;
        }
        boolean z2 = this.Q && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str));
        if (this.Q && this.c != 0 && !z2) {
            w0.remove(t());
        }
        if (this.c != 0) {
            StringBuilder p = g09.p("VoiceLive: dispose (", str, ") state=");
            byte b2 = this.c;
            p.append(b2 == 2 ? "live" : b2 == 3 ? "review" : b2 == 4 ? "paused" : "buffering");
            p.append(" chars=");
            p.append(this.n.length());
            p.append(" chunks=");
            w50.q(this.y, p);
        }
        this.c = (byte) 0;
        this.N = null;
        an.r(this.d0);
        qu3 qu3Var = this.b0;
        if (qu3Var != null) {
            qu3Var.c();
            this.b0 = null;
        }
        l(true);
        if (z2) {
            if (this.b0 == null) {
                c();
            }
            use useVar = new use();
            ArrayList arrayList = useVar.a;
            ArrayList arrayList2 = this.S;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                wse wseVar = (wse) obj;
                wse wseVar2 = new wse(wseVar.a, wseVar.b);
                wseVar2.c = wseVar.c;
                arrayList.add(wseVar2);
            }
            ArrayList arrayList3 = this.T;
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                wse wseVar3 = (wse) obj2;
                wse wseVar4 = new wse(wseVar3.a, wseVar3.b);
                wseVar4.c = wseVar3.c;
                arrayList.add(wseVar4);
            }
            useVar.b = this.V;
            useVar.c = this.W;
            useVar.d = this.X;
            useVar.e = this.m0;
            useVar.g = this.n0;
            useVar.f = this.o0;
            useVar.h = this.p0;
            useVar.i = this.t0;
            w0.put(t(), useVar);
            StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
            sb.append(arrayList.size());
            sb.append(" words");
            sb.append(this.m0 != null ? ", styled / edited" : "");
            sb.append(")");
            lk4.b(sb.toString());
        }
        this.m0 = null;
        this.o0 = null;
        this.q0 = false;
        if (!z || (mseVar2 = this.R) == null || !mseVar2.T) {
            this.b.g(Float.NaN, 0.0f);
        }
        if (z && (mseVar = this.R) != null && mseVar.T) {
            mseVar.T = false;
            mseVar.h0 = -1;
            mseVar.invalidate();
        }
        an.r(this.O);
        DictationAsr.t0(this.u0);
        an.r(this.s0);
        an.r(this.r0);
        if (o9h.a == this) {
            o9h.a = null;
        }
        qu3 qu3Var2 = this.f;
        if (qu3Var2 != null) {
            qu3Var2.c();
            this.f = null;
        }
        dt3 dt3Var = this.d;
        if (dt3Var != null) {
            dt3Var.d();
            this.d = null;
        }
        this.e = null;
        if (!z || (ateVar = this.h) == null) {
            return;
        }
        ateVar.m();
    }

    public final void l(boolean z) {
        n7 n7Var = this.e0;
        if (n7Var == null) {
            return;
        }
        this.e0 = null;
        String obj = n7Var.getText() == null ? this.n : n7Var.getText().toString();
        this.n = obj;
        this.m0 = obj.trim();
        this.n0 = a().size();
        if (z && this.R != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.R.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            an.x1(n7Var);
        }
        an.F2(n7Var);
    }

    @Override // pu3
    public final void m(String str) {
        String L = str == null ? null : mt3.L(str);
        ate ateVar = this.h;
        if (ateVar != null && this.c == 2) {
            ateVar.setLanguage(L);
        }
        mse mseVar = this.R;
        if (mseVar != null && this.Q && this.c == 2) {
            this.t0 = L;
            mseVar.setLanguage(L);
        }
    }

    public final void n(Object obj) {
        if (obj == null || this.q0 || this.R == null) {
            return;
        }
        if (this.e0 != null) {
            l(false);
        }
        String str = this.o0;
        if (str == null) {
            str = this.n.trim();
            this.o0 = str;
            this.p0 = this.m0 != null;
        }
        if (str.isEmpty()) {
            return;
        }
        this.q0 = true;
        this.R.setBusy(true);
        StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
        c cVar = this.b;
        cVar.getClass();
        sb.append(obj instanceof gs3 ? ((gs3) obj).a() : null);
        sb.append(" in place on ");
        sb.append(str.length());
        sb.append(" chars");
        lk4.b(sb.toString());
        cVar.f(obj, str, new y54(this, SystemClock.uptimeMillis(), (byte) 3));
    }

    public final vse o(long j, long j2, String str) {
        String trim = str == null ? "" : str.trim();
        int[] iArr = null;
        if (trim.isEmpty() || trim.length() > 8192) {
            return null;
        }
        try {
            iArr = w(Math.max(0L, j), j2, trim);
        } catch (Exception e) {
            lk4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(trim.length());
        sb.append(" chars, ");
        sb.append(iArr == null ? 0 : iArr.length / 2);
        sb.append(" timestamps)");
        lk4.b(sb.toString());
        return new vse(trim, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        dt3 dt3Var = this.d;
        imd imdVar = this.e;
        if (dt3Var == null || imdVar == null) {
            return;
        }
        this.H = (char) 48000;
        this.I = (byte) 2;
        this.y++;
        this.w += i;
        int c = imdVar.c(i, byteBuffer);
        if (imdVar.b <= 0) {
            if (this.J) {
                return;
            }
            this.J = true;
            lk4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
            return;
        }
        if (c > 0) {
            this.x += c;
            byte[] bArr = (byte[]) imdVar.g;
            if (c > 0) {
                synchronized (dt3Var.a) {
                    if (dt3Var.d) {
                        return;
                    }
                    dt3Var.a(c, bArr);
                    int i2 = c / 2;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = i3 << 1;
                        double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                        dt3Var.h = (d * d) + dt3Var.h;
                    }
                    int i5 = dt3Var.i + i2;
                    dt3Var.i = i5;
                    if (i5 >= 1600) {
                        double sqrt = Math.sqrt(dt3Var.h / Math.max(1, i5));
                        dt3Var.h = 0.0d;
                        dt3Var.i = 0;
                        lu3 lu3Var = dt3Var.g;
                        if (lu3Var != null) {
                            lu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                        }
                    }
                }
            }
        }
    }

    public final void q(qu3 qu3Var, String str, int i) {
        if (qu3Var != null && qu3Var == this.K) {
            y(qu3Var, str);
            return;
        }
        if (qu3Var == this.f || qu3Var == this.b0) {
            if (!this.Q) {
                j(i, str);
                return;
            }
            byte b = this.c;
            if (b == 2 || b == 4) {
                y(qu3Var, str);
                r();
            }
        }
    }

    public final void r() {
        String str;
        int i;
        ArrayList a = a();
        n7 n7Var = this.e0;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.g0;
                if (i3 < 0 || this.i0.length() + i3 != text.length() || !text.toString().substring(this.g0).equals(this.i0)) {
                    this.f0 = Math.min(this.j0, a.size());
                    this.g0 = text.length();
                    this.i0 = "";
                }
                if (this.f0 > a.size()) {
                    this.f0 = a.size();
                }
                this.j0 = a.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.f0; i4 < a.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((wse) a.get(i4)).a);
                }
                if (sb.length() == 0 && this.i0.isEmpty()) {
                    return;
                }
                if (sb.length() > 0 && (i = this.g0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                    i2 = 1;
                }
                if (sb.length() != 0) {
                    str = (i2 != 0 ? " " : "") + ((Object) sb);
                }
                if (str.equals(this.i0)) {
                    return;
                }
                text.replace(this.g0, text.length(), str);
                this.i0 = str;
                return;
            }
            return;
        }
        if (this.m0 != null) {
            if (this.n0 > a.size()) {
                this.n0 = a.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.m0);
            StringBuilder sb2 = new StringBuilder(this.m0);
            for (int i5 = this.n0; i5 < a.size(); i5++) {
                arrayList.add(((wse) a.get(i5)).a);
                sb2.append(' ');
                sb2.append(((wse) a.get(i5)).a);
            }
            this.n = sb2.toString();
            mse mseVar = this.R;
            if (mseVar != null) {
                mseVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] d = d(a, this.W, this.X);
        boolean[] d2 = this.a0 ? d(a, this.Y, this.Z) : null;
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(a.size());
        boolean[] zArr = new boolean[a.size()];
        int i6 = 0;
        while (i2 < a.size()) {
            if (d2 == null || !d2[i2] || !d[i2]) {
                arrayList2.add(((wse) a.get(i2)).a);
                int i7 = i6 + 1;
                zArr[i6] = d[i2];
                if (!d[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((wse) a.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        mse mseVar2 = this.R;
        if (mseVar2 != null) {
            mseVar2.E(arrayList2, Arrays.copyOf(zArr, i6), this.a0);
        }
    }

    public final void s() {
        c cVar = this.b;
        c5b c5bVar = cVar.a.e2;
        if (c5bVar == null) {
            return;
        }
        if (this.R == null) {
            this.R = new mse(this.a, cVar.a.N4, new e4f(this, c5bVar));
        }
        View a = cVar.a();
        if (this.R.getParent() != c5bVar) {
            an.F2(this.R);
            int indexOfChild = (a == null || a.getParent() != c5bVar) ? -1 : c5bVar.indexOfChild(a);
            mse mseVar = this.R;
            if (indexOfChild >= 0) {
                c5bVar.addView(mseVar, indexOfChild, hyg.c(-1.0f, -1));
            } else {
                c5bVar.addView(mseVar, hyg.c(-1.0f, -1));
            }
        }
        this.R.L();
        this.R.setPaused(false);
        this.R.setListening(true);
        r();
        this.R.G();
        lk4.b("VoiceLive: field shown");
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.U);
        sb.append(":");
        sb.append(cVar.a.I3);
        return sb.toString();
    }

    public final void u() {
        String[] strArr = DictationAsr.Y() ? mt3.O0 : null;
        this.P = strArr;
        ate ateVar = this.h;
        if (ateVar != null) {
            ateVar.setDetected(strArr);
        }
        mse mseVar = this.R;
        if (mseVar != null) {
            mseVar.setDetected(this.P);
        }
        m7b m7bVar = new m7b(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        qu3 qu3Var = new qu3(this.a, chatActivityEnterView.U, chatActivityEnterView.I3, false, m7bVar);
        m7bVar.b = qu3Var;
        this.f = qu3Var;
        qu3Var.B = this.d;
        qu3Var.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v() {
        float f;
        byte b;
        String str;
        long j;
        long j2;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z = true;
            if (b2 == 0 && wp7.g1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                use useVar = (use) w0.get(t());
                if (useVar != null) {
                    rse rseVar = this.s0;
                    rse rseVar2 = this.d0;
                    float[] fArr = this.c0;
                    this.Q = true;
                    ArrayList arrayList = this.S;
                    arrayList.clear();
                    ArrayList arrayList2 = useVar.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        boolean z2 = z;
                        wse wseVar = (wse) obj;
                        wse wseVar2 = new wse(wseVar.a, wseVar.b);
                        wseVar2.c = wseVar.c;
                        arrayList.add(wseVar2);
                        z = z2;
                    }
                    boolean z3 = z;
                    long j3 = 0;
                    this.T.clear();
                    this.V = useVar.b;
                    this.m0 = useVar.e;
                    this.n0 = Math.min(useVar.g, arrayList.size());
                    this.o0 = useVar.f;
                    this.p0 = useVar.h;
                    this.t0 = useVar.i;
                    this.c = (byte) 4;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    Object[] objArr = (useVar.c > 0.001f || useVar.d < 0.999f) ? z3 ? 1 : 0 : false;
                    Object[] objArr2 = (!this.b.b(fArr) || (fArr[0] <= 0.001f && fArr[z3 ? 1 : 0] >= 0.999f)) ? false : z3 ? 1 : 0;
                    if (objArr == true && objArr2 != true && this.V > 0) {
                        float f2 = useVar.c;
                        this.W = f2;
                        float f3 = useVar.d;
                        this.X = f3;
                        boolean[] d = d(arrayList, f2, f3);
                        float f4 = this.W;
                        float f5 = this.V;
                        long j4 = (long) (f4 * f5);
                        long j5 = (long) (this.X * f5);
                        ArrayList arrayList3 = new ArrayList();
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            if (d[i2]) {
                                j2 = j5;
                            } else {
                                wse wseVar3 = (wse) arrayList.get(i2);
                                j2 = j5;
                                long j6 = j3;
                                wseVar3.b = Math.max(j6, wseVar3.b - j4);
                                long j7 = wseVar3.c;
                                if (j7 >= j6) {
                                    wseVar3.c = Math.max(j6, j7 - j4);
                                }
                                arrayList3.add(wseVar3);
                            }
                            i2++;
                            j5 = j2;
                            j3 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.V = Math.max(0L, j5 - j4);
                        this.W = 0.0f;
                        this.X = 1.0f;
                    } else if (objArr2 != false) {
                        this.W = fArr[0];
                        this.X = fArr[z3 ? 1 : 0];
                    }
                    lk4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.V + " ms)");
                    s();
                    mse mseVar = this.R;
                    if (mseVar != null) {
                        mseVar.setListening(false);
                        this.R.setPaused(z3);
                        this.R.setRevertShown(this.o0 != null);
                        mse mseVar2 = this.R;
                        e4f e4fVar = mseVar2.a;
                        mseVar2.G();
                        mseVar2.b0 = 1.0f;
                        boolean z4 = mseVar2.V;
                        mseVar2.c0 = z4 ? 1.0f : 0.0f;
                        mseVar2.W0 = (z4 && e4fVar.g()) ? 1.0f : 0.0f;
                        e4fVar.getClass();
                        mseVar2.X0 = wp7.g1().getBoolean("voice_field_save_text", true) ? 1.0f : 0.0f;
                        mseVar2.d0 = 0.0f;
                        mseVar2.H0 = -1.0f;
                        mseVar2.invalidate();
                        this.R.setLanguage(this.t0);
                        b();
                    }
                    r();
                    an.r(rseVar2);
                    an.i3(rseVar2, 50L);
                    an.r(rseVar);
                    an.i3(rseVar, 250L);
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
                an.r(this.d0);
                qu3 qu3Var = this.b0;
                if (qu3Var != null) {
                    this.b0 = null;
                    qu3Var.c();
                    c();
                }
                c();
                float f6 = this.W;
                long j8 = this.V;
                float f7 = j8;
                long j9 = (long) (f6 * f7);
                float f8 = this.X;
                long j10 = (long) (f7 * f8);
                if (j8 <= 0 || (f6 <= 0.001f && f8 >= f)) {
                    this.U = j8;
                    lk4.b("VoiceLive: field: resumed at " + this.U + " ms");
                } else {
                    boolean[] d2 = d(this.S, f6, f8);
                    ArrayList arrayList4 = new ArrayList();
                    int i3 = 0;
                    while (i3 < this.S.size()) {
                        if (d2[i3]) {
                            j = j10;
                        } else {
                            wse wseVar4 = (wse) this.S.get(i3);
                            j = j10;
                            wseVar4.b = Math.max(0L, wseVar4.b - j9);
                            long j11 = wseVar4.c;
                            if (j11 >= 0) {
                                wseVar4.c = Math.max(0L, j11 - j9);
                            }
                            arrayList4.add(wseVar4);
                        }
                        i3++;
                        j10 = j;
                    }
                    long j12 = j10;
                    this.S.clear();
                    this.S.addAll(arrayList4);
                    this.U = Math.max(0L, j12 - j9);
                    StringBuilder o = g09.o(j9, "VoiceLive: field: resumed after a trim ", "..");
                    o.append(j12);
                    o.append(" ms, ");
                    o.append(this.S.size());
                    o.append(" words kept");
                    lk4.b(o.toString());
                }
                this.W = 0.0f;
                this.X = 1.0f;
                this.a0 = false;
                if (this.m0 != null) {
                    this.n0 = this.S.size();
                }
                if (this.e0 != null) {
                    int size2 = this.S.size();
                    this.j0 = size2;
                    this.f0 = size2;
                    this.g0 = this.e0.length();
                    this.i0 = "";
                }
                this.d = new dt3();
                this.e = new imd((byte) 1);
                o9h.a = this;
                this.c = (byte) 2;
                u();
                mse mseVar3 = this.R;
                if (mseVar3 != null) {
                    mseVar3.setPaused(false);
                    this.R.setListening(true);
                }
                b();
                DictationAsr.t0(this.u0);
                DictationAsr.p(this.u0);
                x();
                r();
                an.r(this.s0);
                an.i3(this.s0, 250L);
                return;
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!k9h.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                    return;
                }
                return;
            }
            if (!this.b.d()) {
                if (this.Q && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.x().J() || cVar2.a.T3 != null) && this.b.c()) {
                        rse rseVar3 = this.d0;
                        this.c = (byte) 4;
                        an.r(this.r0);
                        this.V = this.U + (this.d != null ? r2.c() / 32 : 0L);
                        if (o9h.a == this) {
                            o9h.a = null;
                        }
                        qu3 qu3Var2 = this.f;
                        if (qu3Var2 != null) {
                            this.b0 = qu3Var2;
                            this.f = null;
                            dt3 dt3Var = this.d;
                            if (dt3Var != null) {
                                dt3Var.d();
                            }
                            this.b0.p();
                        } else {
                            c();
                        }
                        this.d = null;
                        this.e = null;
                        this.W = 0.0f;
                        this.X = 1.0f;
                        this.a0 = false;
                        lk4.b("VoiceLive: field: paused at " + this.V + " ms, " + (this.T.size() + this.S.size()) + " words");
                        mse mseVar4 = this.R;
                        if (mseVar4 != null) {
                            mseVar4.setListening(false);
                            this.R.setPaused(true);
                        }
                        r();
                        an.r(rseVar3);
                        an.i3(rseVar3, 50L);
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
                if (v0) {
                    b = 2;
                } else {
                    v0 = true;
                    StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                    StringBuilder sb2 = new StringBuilder();
                    int[] iArr = {1000, 12000};
                    int i4 = 0;
                    while (i4 < b4) {
                        int i5 = iArr[i4];
                        imd imdVar = new imd((byte) 1);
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
                        int c = imdVar.c(19200, allocate);
                        byte[] bArr = (byte[]) imdVar.g;
                        double d3 = 0.0d;
                        int i8 = 0;
                        for (int i9 = q28.d3; i9 < c / 2; i9++) {
                            int i10 = i9 << 1;
                            double d4 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                            d3 += d4 * d4;
                            i8++;
                        }
                        double log10 = Math.log10(Math.max(1.0E-9d, Math.sqrt(d3 / Math.max(1, i8)) / 11313.708498984759d)) * 20.0d;
                        sb2.append(i5);
                        sb2.append("Hz=");
                        sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(log10)));
                        sb2.append("dB ");
                        i4++;
                        b4 = b7;
                    }
                    b = b4;
                    sb.append(sb2.toString().trim());
                    lk4.b(sb.toString());
                }
                this.d = new dt3();
                this.e = new imd((byte) 1);
                this.x = 0L;
                this.w = 0L;
                this.y = 0;
                this.H = (char) 0;
                this.I = (byte) 0;
                this.J = false;
                this.n = "";
                if (this.L != null) {
                    h(true);
                }
                this.Q = wp7.g1().getBoolean("design_voice_live_field", true);
                this.S.clear();
                this.T.clear();
                this.U = 0L;
                this.W = 0.0f;
                this.X = 1.0f;
                this.a0 = false;
                this.r = SystemClock.elapsedRealtime();
                b5 = 1;
                this.c = (byte) 1;
                o9h.a = this;
                an.r(this.s0);
                an.i3(this.s0, 250L);
                lk4.b("VoiceLive: buffering: recorder tap on");
            } else {
                b = 2;
            }
            if (this.c == b5) {
                ChatActivityEnterView chatActivityEnterView2 = this.b.a;
                if (chatActivityEnterView2.b1() || (chatActivityEnterView2.x3 && chatActivityEnterView2.V0())) {
                    this.c = b;
                    this.t0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.H);
                    sb3.append(" source=");
                    sb3.append(this.I == 2 ? "AudioRecorderV2" : "none");
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    lk4.b(sb3.toString());
                    u();
                    if (this.Q) {
                        s();
                    } else {
                        c cVar3 = this.b;
                        c5b c5bVar = cVar3.a.e2;
                        if (c5bVar != null) {
                            if (this.h == null) {
                                this.h = new ate(this.a, cVar3.a.N4, this);
                            }
                            View a = cVar3.a();
                            int indexOfChild = (a == null || a.getParent() != c5bVar) ? -1 : c5bVar.indexOfChild(a);
                            if (this.h.getParent() != c5bVar || (indexOfChild >= 0 && c5bVar.indexOfChild(this.h) != indexOfChild - 1)) {
                                an.F2(this.h);
                                int indexOfChild2 = (a == null || a.getParent() != c5bVar) ? -1 : c5bVar.indexOfChild(a);
                                ate ateVar = this.h;
                                if (indexOfChild2 >= 0) {
                                    c5bVar.addView(ateVar, indexOfChild2, hyg.e(-1, -1, 80));
                                } else {
                                    c5bVar.addView(ateVar, hyg.e(-1, -1, 80));
                                    lk4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            ate ateVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView3 = cVar3.a;
                            int i11 = fqd.Je;
                            float f9 = ChatActivityEnterView.s9;
                            ateVar2.setAccent(chatActivityEnterView3.M0(i11) | (-16777216));
                            ate ateVar3 = this.h;
                            TextPaint textPaint = ateVar3.d;
                            TextPaint textPaint2 = ateVar3.c;
                            int i12 = fqd.X5;
                            bqd bqdVar = ateVar3.b;
                            ateVar3.m0 = an.B(fqd.u0(i12, bqdVar)) < 0.5f;
                            int u0 = fqd.u0(fqd.A6, bqdVar) | (-16777216);
                            ateVar3.n0 = u0;
                            textPaint2.setColor(u0);
                            int i13 = ateVar3.n0;
                            ate.e2 = i13;
                            boolean z5 = ateVar3.m0;
                            int i14 = ateVar3.o0;
                            ate.d2 = z5 ? fr2.f(0.12f, i14, -1) : fr2.f(0.32f, i14, i13);
                            ate.f2 = an.M(7.0f);
                            textPaint.setColor(fqd.q1(ateVar3.m0 ? 0.42f : 0.36f, ateVar3.n0));
                            ateVar3.p0 = Build.VERSION.SDK_INT >= 31 && pwa.o() != 0;
                            ateVar3.r = 0;
                            ateVar3.s.setColor(ateVar3.m0 ? 0 : 335544320);
                            ateVar3.q0 = "";
                            ateVar3.E1 = -1;
                            ateVar3.r0 = null;
                            ateVar3.u0.clear();
                            ateVar3.a1 = true;
                            ateVar3.J0 = 0.0f;
                            ateVar3.I0 = 0.0f;
                            ateVar3.K0 = 0.0f;
                            ateVar3.L0 = 0.0f;
                            ateVar3.N0 = -1.0f;
                            ateVar3.M0 = -1.0f;
                            ateVar3.P0 = -1.0f;
                            ateVar3.R0 = false;
                            ateVar3.setStyleIcon(null);
                            ateVar3.S0 = false;
                            ateVar3.V0 = false;
                            ateVar3.D1 = null;
                            ateVar3.V1 = false;
                            ateVar3.F1 = false;
                            ateVar3.J1 = null;
                            ateVar3.K1.clear();
                            textPaint2.setShader(null);
                            ateVar3.Y0 = 0L;
                            ateVar3.Z0 = 0.0f;
                            ateVar3.G0 = true;
                            ateVar3.d1 = 0.0f;
                            ateVar3.e1 = 0.0f;
                            ateVar3.f1 = true;
                            ateVar3.g1 = 1.0f;
                            ateVar3.h1 = 0.0f;
                            ateVar3.r1 = -1;
                            Arrays.fill(ateVar3.s1, 0.0f);
                            ateVar3.T = null;
                            ateVar3.U = 0.0f;
                            ateVar3.V = 0.0f;
                            ateVar3.e0 = false;
                            ateVar3.W.setEmpty();
                            ateVar3.Q = null;
                            rz rzVar = ateVar3.R;
                            if (rzVar == null) {
                                rzVar = new rz(ateVar3, textPaint.getTextSize());
                                ateVar3.R = rzVar;
                            }
                            rzVar.i(ateVar3.O, false);
                            ateVar3.v0 = true;
                            ateVar3.x0 = SystemClock.uptimeMillis();
                            ateVar3.z0 = 0L;
                            ateVar3.l0 = 0L;
                            ateVar3.setVisibility(0);
                            ateVar3.invalidate();
                            lk4.b("VoiceLive: overlay shown at index " + c5bVar.indexOfChild(this.h) + "/" + c5bVar.getChildCount());
                        }
                    }
                    ate ateVar4 = this.h;
                    if (ateVar4 != null) {
                        ateVar4.setDetected(this.P);
                    }
                    mse mseVar5 = this.R;
                    if (mseVar5 != null) {
                        mseVar5.setDetected(this.P);
                    }
                    mse mseVar6 = this.R;
                    if (mseVar6 != null && this.Q && (str = this.t0) != null) {
                        mseVar6.setLanguage(str);
                    }
                    b();
                    DictationAsr.t0(this.u0);
                    DictationAsr.p(this.u0);
                    x();
                    an.i3(this.r0, 1500L);
                }
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        ArrayList a = a();
        boolean[] d = d(a, this.W, this.X);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < a.size(); i++) {
            wse wseVar = (wse) a.get(i);
            long j4 = wseVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, wseVar.b - 900);
            }
            j3 = wseVar.b;
            if (!d[i]) {
                arrayList.add(A(wseVar.a));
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
                arrayList3.add(A(str.substring(i2, i3)));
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

    public final void x() {
        String a0 = DictationAsr.h0(new long[2]) ? oo6.a0(null, null, 2131744779, Long.valueOf(Math.round(r1[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(r1[1] / 1048576.0d)))) : null;
        ate ateVar = this.h;
        if (ateVar != null) {
            ateVar.setPlaceholder(a0);
        }
        mse mseVar = this.R;
        if (mseVar == null || !this.Q) {
            return;
        }
        mseVar.setPlaceholder(a0);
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
    public final void y(qu3 qu3Var, String str) {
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
        bt3 bt3Var = qu3Var.o;
        int i6 = bt3Var != null ? bt3Var.q : -1;
        if (i6 < 0) {
            dt3 dt3Var = this.d;
            if (dt3Var == null) {
                i = 0;
                long max2 = Math.max(0L, i - 350) + this.U;
                min = Math.min(this.T.size(), i5);
                int i7 = 1;
                if (min <= 0) {
                    max = ((wse) this.T.get(min - 1)).b;
                    j = 0;
                } else {
                    boolean isEmpty = this.S.isEmpty();
                    long j5 = this.U;
                    if (isEmpty) {
                        j = 0;
                        max = j5;
                    } else {
                        j = 0;
                        max = Math.max(j5, ((wse) w50.g(1, this.S)).b);
                    }
                }
                int i8 = i5 - min;
                while (this.T.size() > i5) {
                    jl4.v(1, this.T);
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
                            ((wse) this.T.get(i9)).a = str3;
                            j4 = max2;
                            i3 = i10;
                            i4 = length;
                        } else {
                            i3 = i10 + 1;
                            j4 = max2;
                            i4 = length;
                            this.T.add(new wse(str3, Math.max(max, (((Math.max(max2, max) - max) * i3) / Math.max(i7, i8)) + max)));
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
                bt3 bt3Var2 = qu3Var.o;
                iArr = bt3Var2 == null ? bt3Var2.g : null;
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
                        if (j7 < j6 || i13 >= this.T.size()) {
                            j2 = j6;
                        } else {
                            wse wseVar = (wse) this.T.get(i13);
                            long j9 = this.U;
                            wseVar.b = j7 + j9;
                            j2 = j6;
                            wseVar.c = Math.max(j2, j8) + j9;
                        }
                        i13++;
                        i12 = length3;
                    }
                    i11++;
                    j6 = j2;
                }
                return;
            }
            i6 = dt3Var.c();
        }
        i = i6 / 32;
        long max22 = Math.max(0L, i - 350) + this.U;
        min = Math.min(this.T.size(), i5);
        int i72 = 1;
        if (min <= 0) {
        }
        int i82 = i5 - min;
        while (this.T.size() > i5) {
        }
        length = split.length;
        i2 = 0;
        int i92 = 0;
        int i102 = 0;
        while (i2 < length) {
        }
        long j62 = j;
        bt3 bt3Var22 = qu3Var.o;
        if (bt3Var22 == null) {
        }
        if (iArr != null) {
        }
    }

    @Override // pu3
    public final void f(String[] strArr, float[] fArr, int i) {
    }
}
