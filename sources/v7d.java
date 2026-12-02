// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class v7d {
    public static final int[] a = {xtb.ra, xtb.Vc, xtb.ee, xtb.Xc, xtb.Nd};
    public static final int[] b = {xtb.rb, xtb.Wc, xtb.jc, xtb.Yc, xtb.Tb};
    public static final int[] c = {xtb.ub, xtb.vb, xtb.wb};

    public static String a(stb stbVar, boolean z) {
        boolean b2 = stbVar != null ? stbVar.b() : xtb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = xtb.v(b2 ? -16777216 : -1, b(stbVar, z));
            int v0 = xtb.v0(iArr[1], stbVar);
            int v02 = xtb.v0(iArr[2], stbVar);
            int v03 = xtb.v0(iArr[3], stbVar);
            int v04 = xtb.v0(iArr[4], stbVar);
            int v05 = xtb.v0(xtb.Fi, stbVar);
            int v06 = xtb.v0(xtb.Ji, stbVar);
            int v2 = xtb.v(v, xtb.p1(0.1f, v04));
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
            jSONObject.put("destructive_text_color", c(xtb.v0(xtb.p7, stbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(xtb.p1(0.12f, v0), v));
            jSONObject.put("header_bg_color", c(v2, v));
            jSONObject.put("bottom_bar_bg_color", c(v2, v));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("text", c(v04, v));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("colorScheme", b2 ? "dark" : "light");
            jSONObject3.put("params", jSONObject);
            jSONObject3.put("button", jSONObject2);
            jSONObject3.put("text", f());
            return jSONObject3.toString();
        } catch (Exception e) {
            ve4.g(e, true);
            return z00.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(stb stbVar, boolean z) {
        int v0 = xtb.v0(z ? b[0] : a[0], stbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((stbVar != null ? stbVar.k(i) : xtb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = stbVar != null ? stbVar.k(i3) : xtb.lm.get(i3);
                    if (k != 0) {
                        int red2 = Color.red(k) + red;
                        int green2 = Color.green(k) + green;
                        i2++;
                        blue = Color.blue(k) + blue;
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
        int v = xtb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return z00.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(stb stbVar, boolean z) {
        int i = (stbVar == null ? !xtb.I.o() : !stbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + xtb.v0(i2, stbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (stbVar != null ? stbVar.k(i3) : xtb.lm.get(i3));
            }
        }
        int v0 = (((xtb.v0(xtb.p7, stbVar) + ((xtb.v0(xtb.Ji, stbVar) + ((xtb.v0(xtb.Fi, stbVar) + (i * 31)) * 31)) * 31)) * 31) + mka.R0) * 31;
        TextPaint textPaint = xtb.o2;
        return xr9.k0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", mka.R0);
        TextPaint textPaint = xtb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(xr9.k0() / ol.p) + "px");
        return jSONObject;
    }
}
