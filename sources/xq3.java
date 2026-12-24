// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq3 implements mq3, kj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xq3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x012a, code lost:
    
        if (r14 >= 1000) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0145, code lost:
    
        if (((java.lang.String) r4.c).equals((java.lang.String) r11.c) != false) goto L71;
     */
    @Override // mq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        String str;
        fr3 fr3Var = (fr3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (fr3Var.i || i2 != fr3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            fr3Var.d.d(DictationLid.d, fArr, i);
        }
        nq3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        ue3 ue3Var = null;
        if (n != null && n.c) {
            boolean z2 = fr3Var.u;
            String str2 = n.a;
            ue3 ue3Var2 = fr3Var.m;
            ue3 z0 = z2 ? DictationAsr.z0(str2, ue3Var2) : DictationAsr.A0(str2, ue3Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(pk7.e1().getString("tinylid_lang", null))) {
                    pk7.e1().edit().putString("tinylid_lang", str).apply();
                }
                fr3Var.n(n.a);
            }
            ue3Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            ue3 x0 = DictationAsr.x0(fr3Var.m, fArr, DictationLid.d);
            ue3Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new ue3((np3) x0.b, x0.s(), (List) x0.d, r3);
            if (ue3Var != null) {
                fr3Var.n(ue3Var.s());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? o40.l(new StringBuilder(" (recheck of "), fr3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(ue3Var != null ? ue3Var : "-");
        zf4.b(sb.toString());
        r3 = (n == null || !"other".equals(n.a) || n.b < 0.6f) ? (byte) 0 : (byte) 1;
        if (ue3Var != null) {
            if (fr3Var.u) {
                np3 np3Var = (np3) ue3Var.b;
                ue3 ue3Var3 = fr3Var.m;
                if (np3Var == ((np3) ue3Var3.b)) {
                }
                fr3Var.j(ue3Var);
                return;
            }
        }
        if (fr3Var.u || r3 != 0) {
            fr3Var.e();
            return;
        }
        ue3 h = fr3Var.h();
        if (h == null) {
            fr3Var.e();
        } else {
            fr3Var.n(h.s());
            fr3Var.j(h);
        }
    }

    @Override // kj5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
        boolean[] zArr = privacyControlActivity.G;
        int i = privacyControlActivity.V;
        int i2 = this.a;
        boolean z3 = this.b;
        int i3 = 0;
        if (i2 == i) {
            privacyControlActivity.J = arrayList;
            zArr[privacyControlActivity.K] = z3 && z2;
            while (i3 < privacyControlActivity.J.size()) {
                privacyControlActivity.I.remove(privacyControlActivity.J.get(i3));
                i3++;
            }
        } else {
            boolean[] zArr2 = privacyControlActivity.F;
            byte b = privacyControlActivity.K;
            zArr2[b == 2 ? (char) 0 : (char) 1] = z;
            zArr[b] = z3 && z2;
            privacyControlActivity.I = arrayList;
            while (i3 < privacyControlActivity.I.size()) {
                privacyControlActivity.J.remove(privacyControlActivity.I.get(i3));
                i3++;
            }
        }
        privacyControlActivity.P0();
        privacyControlActivity.a.f();
    }
}
