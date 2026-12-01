// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class v6d {
    public static final int[] a = {ctb.ra, ctb.Vc, ctb.ee, ctb.Xc, ctb.Nd};
    public static final int[] b = {ctb.rb, ctb.Wc, ctb.jc, ctb.Yc, ctb.Tb};
    public static final int[] c = {ctb.ub, ctb.vb, ctb.wb};

    public static String a(ysb ysbVar, boolean z) {
        boolean b2 = ysbVar != null ? ysbVar.b() : ctb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = ctb.v(b2 ? -16777216 : -1, b(ysbVar, z));
            int v0 = ctb.v0(iArr[1], ysbVar);
            int v02 = ctb.v0(iArr[2], ysbVar);
            int v03 = ctb.v0(iArr[3], ysbVar);
            int v04 = ctb.v0(iArr[4], ysbVar);
            int v05 = ctb.v0(ctb.Fi, ysbVar);
            int v06 = ctb.v0(ctb.Ji, ysbVar);
            int v2 = ctb.v(v, ctb.p1(0.1f, v04));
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
            jSONObject.put("destructive_text_color", c(ctb.v0(ctb.p7, ysbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(ctb.p1(0.12f, v0), v));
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
            ae4.g(e, true);
            return m00.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(ysb ysbVar, boolean z) {
        int v0 = ctb.v0(z ? b[0] : a[0], ysbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((ysbVar != null ? ysbVar.k(i) : ctb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = ysbVar != null ? ysbVar.k(i3) : ctb.lm.get(i3);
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
        int v = ctb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return m00.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(ysb ysbVar, boolean z) {
        int i = (ysbVar == null ? !ctb.I.o() : !ysbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + ctb.v0(i2, ysbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (ysbVar != null ? ysbVar.k(i3) : ctb.lm.get(i3));
            }
        }
        int v0 = (((ctb.v0(ctb.p7, ysbVar) + ((ctb.v0(ctb.Ji, ysbVar) + ((ctb.v0(ctb.Fi, ysbVar) + (i * 31)) * 31)) * 31)) * 31) + vja.S0) * 31;
        TextPaint textPaint = ctb.o2;
        return gr9.k0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", vja.S0);
        TextPaint textPaint = ctb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(gr9.k0() / gl.p) + "px");
        return jSONObject;
    }
}
