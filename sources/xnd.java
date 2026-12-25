// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class xnd {
    public static final int[] a = {d7c.la, d7c.Pc, d7c.Yd, d7c.Rc, d7c.Hd};
    public static final int[] b = {d7c.lb, d7c.Qc, d7c.dc, d7c.Sc, d7c.Nb};
    public static final int[] c = {d7c.ob, d7c.pb, d7c.qb};

    public static String a(z6c z6cVar, boolean z) {
        boolean a2 = z6cVar != null ? z6cVar.a() : d7c.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = d7c.s(a2 ? -16777216 : -1, b(z6cVar, z));
            int u0 = d7c.u0(iArr[1], z6cVar);
            int u02 = d7c.u0(iArr[2], z6cVar);
            int u03 = d7c.u0(iArr[3], z6cVar);
            int u04 = d7c.u0(iArr[4], z6cVar);
            int u05 = d7c.u0(d7c.xi, z6cVar);
            int u06 = d7c.u0(d7c.Bi, z6cVar);
            int s2 = d7c.s(s, d7c.q1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(d7c.u0(d7c.j7, z6cVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(d7c.q1(0.12f, u0), s));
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
            rk4.g(e, true);
            return y50.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(z6c z6cVar, boolean z) {
        int u0 = d7c.u0(z ? b[0] : a[0], z6cVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((z6cVar != null ? z6cVar.j(i) : d7c.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = z6cVar != null ? z6cVar.j(i3) : d7c.dm.get(i3);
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
        int s = d7c.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return y50.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(z6c z6cVar, boolean z) {
        int i = (z6cVar == null ? !d7c.I.o() : !z6cVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + d7c.u0(i2, z6cVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (z6cVar != null ? z6cVar.j(i3) : d7c.dm.get(i3));
            }
        }
        int u0 = (((d7c.u0(d7c.j7, z6cVar) + ((d7c.u0(d7c.Bi, z6cVar) + ((d7c.u0(d7c.xi, z6cVar) + (i * 31)) * 31)) * 31)) * 31) + xwa.S0) * 31;
        TextPaint textPaint = d7c.i2;
        return y2a.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", xwa.S0);
        TextPaint textPaint = d7c.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(y2a.k0() / cn.p) + "px");
        return jSONObject;
    }
}
