// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class x6f {
    public static final int[] a = {fqd.la, fqd.Pc, fqd.Yd, fqd.Rc, fqd.Hd};
    public static final int[] b = {fqd.lb, fqd.Qc, fqd.dc, fqd.Sc, fqd.Nb};
    public static final int[] c = {fqd.ob, fqd.pb, fqd.qb};

    public static String a(bqd bqdVar, boolean z) {
        boolean a2 = bqdVar != null ? bqdVar.a() : fqd.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = fqd.s(a2 ? -16777216 : -1, b(bqdVar, z));
            int u0 = fqd.u0(iArr[1], bqdVar);
            int u02 = fqd.u0(iArr[2], bqdVar);
            int u03 = fqd.u0(iArr[3], bqdVar);
            int u04 = fqd.u0(iArr[4], bqdVar);
            int u05 = fqd.u0(fqd.xi, bqdVar);
            int u06 = fqd.u0(fqd.Bi, bqdVar);
            int s2 = fqd.s(s, fqd.q1(0.1f, u04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(s, s));
            jSONObject.put("text_color", c(u0, s));
            jSONObject.put("hint_color", c(u02, s));
            jSONObject.put("link_color", c(u03, s));
            jSONObject.put("button_color", c(u05, s));
            jSONObject.put("button_text_color", c(u06, u05));
            jSONObject.put("secondary_bg_color", c(s2, s));
            jSONObject.put("accent_text_color", c(u04, s));
            jSONObject.put("subtitle_text_color", c(u02, s));
            jSONObject.put("destructive_text_color", c(fqd.u0(fqd.j7, bqdVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(fqd.q1(0.12f, u0), s));
            jSONObject.put("header_bg_color", c(s2, s));
            jSONObject.put("bottom_bar_bg_color", c(s2, s));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(u04, s));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", a2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            lk4.g(e, true);
            return w50.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(bqd bqdVar, boolean z) {
        int u0 = fqd.u0(z ? b[0] : a[0], bqdVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((bqdVar != null ? bqdVar.j(i) : fqd.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = bqdVar != null ? bqdVar.j(i3) : fqd.dm.get(i3);
                    if (j != 0) {
                        int red2 = Color.red(j) + red;
                        int green2 = Color.green(j) + green;
                        i2++;
                        blue = Color.blue(j) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(u0), red / i2, green / i2, blue / i2);
            }
        }
        return u0;
    }

    public static String c(int i, int i2) {
        int s = fqd.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return w50.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(bqd bqdVar, boolean z) {
        int i = (bqdVar == null ? !fqd.I.o() : !bqdVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + fqd.u0(i2, bqdVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (bqdVar != null ? bqdVar.j(i3) : fqd.dm.get(i3));
            }
        }
        int u0 = (((fqd.u0(fqd.j7, bqdVar) + ((fqd.u0(fqd.Bi, bqdVar) + ((fqd.u0(fqd.xi, bqdVar) + (i * 31)) * 31)) * 31)) * 31) + pwa.S0) * 31;
        TextPaint textPaint = fqd.i2;
        return t2a.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", pwa.S0);
        TextPaint textPaint = fqd.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(t2a.k0() / an.p) + "px");
        return jSONObject;
    }
}
