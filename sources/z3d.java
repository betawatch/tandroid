// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class z3d {
    public static final int[] a = {pqb.ra, pqb.Vc, pqb.ee, pqb.Xc, pqb.Nd};
    public static final int[] b = {pqb.rb, pqb.Wc, pqb.jc, pqb.Yc, pqb.Tb};
    public static final int[] c = {pqb.ub, pqb.vb, pqb.wb};

    public static String a(kqb kqbVar, boolean z) {
        boolean a2 = kqbVar != null ? kqbVar.a() : pqb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = pqb.v(a2 ? -16777216 : -1, b(kqbVar, z));
            int v0 = pqb.v0(iArr[1], kqbVar);
            int v02 = pqb.v0(iArr[2], kqbVar);
            int v03 = pqb.v0(iArr[3], kqbVar);
            int v04 = pqb.v0(iArr[4], kqbVar);
            int v05 = pqb.v0(pqb.Fi, kqbVar);
            int v06 = pqb.v0(pqb.Ji, kqbVar);
            int v2 = pqb.v(v, pqb.p1(0.1f, v04));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bg_color", c(v, v));
            jSONObject.put("text_color", c(v0, v));
            jSONObject.put("hint_color", c(v02, v));
            jSONObject.put("link_color", c(v03, v));
            jSONObject.put("button_color", c(v05, v));
            jSONObject.put("button_text_color", c(v06, v05));
            jSONObject.put("secondary_bg_color", c(v2, v));
            jSONObject.put("accent_text_color", c(v04, v));
            jSONObject.put("subtitle_text_color", c(v02, v));
            jSONObject.put("destructive_text_color", c(pqb.v0(pqb.p7, kqbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(pqb.p1(0.12f, v0), v));
            jSONObject.put("header_bg_color", c(v2, v));
            jSONObject.put("bottom_bar_bg_color", c(v2, v));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(v04, v));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", a2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            yc4.g(e, true);
            return b00.k(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(kqb kqbVar, boolean z) {
        int v0 = pqb.v0(z ? b[0] : a[0], kqbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((kqbVar != null ? kqbVar.j(i) : pqb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int j = kqbVar != null ? kqbVar.j(i3) : pqb.lm.get(i3);
                    if (j != 0) {
                        int red2 = Color.red(j) + red;
                        int green2 = Color.green(j) + green;
                        i2++;
                        blue = Color.blue(j) + blue;
                        green = green2;
                        red = red2;
                    }
                }
                return Color.argb(Color.alpha(v0), red / i2, green / i2, blue / i2);
            }
        }
        return v0;
    }

    public static String c(int i, int i2) {
        int v = pqb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return b00.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(kqb kqbVar, boolean z) {
        int i = (kqbVar == null ? !pqb.I.o() : !kqbVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + pqb.v0(i2, kqbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (kqbVar != null ? kqbVar.j(i3) : pqb.lm.get(i3));
            }
        }
        int v0 = (((pqb.v0(pqb.p7, kqbVar) + ((pqb.v0(pqb.Ji, kqbVar) + ((pqb.v0(pqb.Fi, kqbVar) + (i * 31)) * 31)) * 31)) * 31) + kha.S0) * 31;
        TextPaint textPaint = pqb.o2;
        return vo9.i0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", kha.S0);
        TextPaint textPaint = pqb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(vo9.i0() / gl.p) + "px");
        return jSONObject;
    }
}
