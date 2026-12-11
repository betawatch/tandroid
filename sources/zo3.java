// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zo3 {
    public final bp3 a;
    public final uo3 b;
    public final String c;
    public final vf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public yo3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public dq3 s;

    public zo3(bp3 bp3Var, wo3 wo3Var, yo3 yo3Var, vf vfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = bp3Var;
        this.b = (uo3) wo3Var.b;
        this.c = (String) wo3Var.c;
        this.d = vfVar;
        if (yo3Var != null && !TextUtils.isEmpty(yo3Var.a)) {
            sb.append(yo3Var.a);
            int[] iArr = yo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ah4.g(iArr[i], i, 1, this.f);
            }
            this.g = yo3Var.b;
            this.h = yo3Var;
            this.q = yo3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        boolean z;
        if (str == null || str.length() <= 2) {
            return;
        }
        boolean z2 = false;
        try {
            JSONArray jSONArray = new JSONArray(str);
            z = false;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String optString = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
                    switch (optString.hashCode()) {
                        case -1613589672:
                            if (!optString.equals("language")) {
                                break;
                            } else {
                                String optString2 = jSONObject.optString("lang");
                                lf4.b("Dictation: tinyasr: language → " + optString2);
                                if (TextUtils.isEmpty(optString2)) {
                                    break;
                                } else {
                                    this.r = DictationAsr.o(optString2);
                                    continue;
                                }
                            }
                        case -1354815177:
                            if (optString.equals("commit")) {
                                DictationAsr.n(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                                break;
                            } else {
                                break;
                            }
                        case -792934015:
                            if (optString.equals("partial")) {
                                StringBuilder sb = new StringBuilder();
                                this.n = DictationAsr.y(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                                DictationAsr.n(sb, jSONObject.optJSONArray("open"), null, 0);
                                this.m = sb.length();
                                DictationAsr.n(sb, jSONObject.optJSONArray("tail"), null, 0);
                                this.l = sb.toString();
                                break;
                            } else {
                                break;
                            }
                        case 1094496948:
                            if (optString.equals("replace")) {
                                this.e.setLength(this.j);
                                while (this.f.size() > this.k) {
                                    ArrayList arrayList = this.f;
                                    arrayList.remove(arrayList.size() - 1);
                                }
                                DictationAsr.n(this.e, jSONObject.optJSONArray("words"), this.f, this.i);
                                break;
                            } else {
                                break;
                            }
                    }
                    z = true;
                } catch (Exception e) {
                    e = e;
                    z2 = z;
                    lf4.d("Dictation: tinyasr: unreadable events (" + str.length() + " chars): " + e.getClass().getSimpleName());
                    z = z2;
                    if (z) {
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (z) {
            return;
        }
        b(null);
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String q = DictationAsr.q(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        am.f3(new Runnable() { // from class: xo3
            @Override // java.lang.Runnable
            public final void run() {
                zo3 zo3Var = zo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str2 = q;
                String str3 = sb;
                String str4 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (zo3Var.p) {
                    return;
                }
                zo3Var.g = iArr2;
                if (i3 > 0 && !str2.isEmpty()) {
                    zo3Var.h = new yo3(i3, str2, iArr2);
                }
                vf vfVar = zo3Var.d;
                lq3 lq3Var = (lq3) vfVar.c;
                int i5 = vfVar.b;
                wo3 wo3Var = (wo3) vfVar.d;
                if (!lq3Var.i && i5 == lq3Var.s) {
                    String q2 = DictationAsr.q(str3, str4, z2);
                    lq3Var.r = q2;
                    if (!q2.trim().isEmpty()) {
                        zo3 zo3Var2 = lq3Var.o;
                        String str5 = zo3Var2 != null ? zo3Var2.r : null;
                        if (str5 == null) {
                            str5 = wo3Var.t();
                        }
                        lq3Var.m(str5);
                    }
                    int length = i4 <= 0 ? str3.length() : DictationAsr.q(str3, str4.substring(0, i4), z2).length();
                    if (!lq3Var.h) {
                        lq3Var.d.j(length, lq3Var.r);
                    }
                }
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
