// default package

import android.content.Context;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class wn3 {
    public boolean a;
    public boolean b;
    public long c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;

    public wn3(Context context, bkc bkcVar) {
        this.d = context.getApplicationContext();
        this.e = bkcVar;
        this.c = 15000L;
        this.h = new ckc();
        this.g = ylb.a;
    }

    public static wn3 c(un3 un3Var, xb6 xb6Var) {
        long nativeSessionNew;
        sn3 sn3Var = (sn3) un3Var.b;
        long h = DictationAsr.h(sn3Var);
        if (h == 0) {
            return null;
        }
        wn3 wn3Var = new wn3(un3Var, xb6Var);
        String a = sn3Var.a((String) un3Var.c);
        nativeSessionNew = DictationAsr.nativeSessionNew(h, a, a.split(",")[0], wja.o() == 0 ? 2 : 4);
        wn3Var.c = nativeSessionNew;
        if (nativeSessionNew != 0) {
            return wn3Var;
        }
        DictationAsr.V(sn3Var);
        return null;
    }

    public final void a() {
        String nativeSessionFinish;
        long j = this.c;
        if (j == 0) {
            return;
        }
        nativeSessionFinish = DictationAsr.nativeSessionFinish(j);
        b(nativeSessionFinish);
        DictationAsr.nativeSessionFree(this.c);
        this.c = 0L;
        DictationAsr.V((sn3) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        xb6 xb6Var = (xb6) this.f;
        StringBuilder sb = (StringBuilder) this.g;
        if (str == null || str.length() <= 2) {
            return;
        }
        boolean z4 = this.b;
        try {
            JSONArray jSONArray = new JSONArray(str);
            z2 = false;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String optString = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
                    int hashCode = optString.hashCode();
                    z = true;
                    if (hashCode != -1354815177) {
                        if (hashCode != -792934015) {
                            if (hashCode == 100619) {
                                try {
                                    if (optString.equals("eou") && jSONObject.optDouble("p") > 0.5d) {
                                        z4 = true;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    Log.e("Dictation", "tinyasr: unreadable events (" + str.length() + " chars)", e);
                                    z3 = z4;
                                    if (z2) {
                                    }
                                    i = 0;
                                    this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                                    if (z3) {
                                    }
                                }
                            } else {
                                continue;
                            }
                        } else if (optString.equals("partial")) {
                            StringBuilder sb2 = new StringBuilder();
                            this.a = DictationAsr.w(jSONObject.optJSONArray("open"), jSONObject.optJSONArray("tail"));
                            DictationAsr.m(sb2, jSONObject.optJSONArray("open"), null);
                            DictationAsr.m(sb2, jSONObject.optJSONArray("tail"), null);
                            this.h = sb2.toString();
                            z2 = true;
                        }
                    } else if (optString.equals("commit")) {
                        DictationAsr.m(sb, jSONObject.optJSONArray("words"), null);
                        z2 = true;
                    }
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                }
            }
            z = true;
        } catch (Exception e3) {
            e = e3;
            z = true;
            z2 = false;
        }
        z3 = z4;
        if (z2) {
            String sb3 = sb.toString();
            String str2 = (String) this.h;
            boolean z5 = this.a;
            xb6Var.w++;
            if (xb6Var.g > sb3.length()) {
                xb6Var.g = 0;
            }
            xb6Var.h = sb3.length();
            xb6Var.i = str2.isEmpty();
            String trim = sb3.substring(xb6Var.g).trim();
            if (trim.length() > 180 && str2.isEmpty()) {
                gl.d3(new v61((Object) xb6Var, xb6Var.f, (Object) trim, z, (byte) 2));
                yb6 yb6Var = xb6Var.x;
                long j = yb6Var.f;
                yb6Var.f = 1 + j;
                xb6Var.f = j;
                xb6Var.g = sb3.length();
                xb6Var.q.reset();
                trim = "";
            }
            String p = DictationAsr.p(trim, str2, z5);
            if (!p.equals(xb6Var.j)) {
                xb6Var.j = p;
                boolean z6 = 0;
                gl.d3(new v61((Object) xb6Var, xb6Var.f, (Object) p, z6, (byte) 2));
                i = z6;
                this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
                if (z3 && ((String) this.h).isEmpty() && sb.length() > 0) {
                    sb.setLength(i);
                    xb6Var.b();
                    xb6Var.h = i;
                    xb6Var.g = i;
                    return;
                }
                return;
            }
        }
        i = 0;
        this.b = (z3 || ((String) this.h).isEmpty()) ? i : z;
        if (z3) {
        }
    }

    public wn3(un3 un3Var, xb6 xb6Var) {
        this.g = new StringBuilder();
        this.h = "";
        this.d = un3Var;
        this.e = (sn3) un3Var.b;
        this.f = xb6Var;
    }
}
