// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public abstract class w6d {
    public static final int[] a = {etb.ra, etb.Vc, etb.ee, etb.Xc, etb.Nd};
    public static final int[] b = {etb.rb, etb.Wc, etb.jc, etb.Yc, etb.Tb};
    public static final int[] c = {etb.ub, etb.vb, etb.wb};

    public static String a(atb atbVar, boolean z) {
        boolean b2 = atbVar != null ? atbVar.b() : etb.I.o();
        int[] iArr = z ? b : a;
        try {
            int v = etb.v(b2 ? -16777216 : -1, b(atbVar, z));
            int v0 = etb.v0(iArr[1], atbVar);
            int v02 = etb.v0(iArr[2], atbVar);
            int v03 = etb.v0(iArr[3], atbVar);
            int v04 = etb.v0(iArr[4], atbVar);
            int v05 = etb.v0(etb.Fi, atbVar);
            int v06 = etb.v0(etb.Ji, atbVar);
            int v2 = etb.v(v, etb.p1(0.1f, v04));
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
            jSONObject.put("destructive_text_color", c(etb.v0(etb.p7, atbVar), v));
            jSONObject.put("section_bg_color", c(v, v));
            jSONObject.put("section_header_text_color", c(v04, v));
            jSONObject.put("section_separator_color", c(etb.p1(0.12f, v0), v));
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
            zd4.g(e, true);
            return m00.k(new StringBuilder("{\"colorScheme\":\""), b2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(atb atbVar, boolean z) {
        int v0 = etb.v0(z ? b[0] : a[0], atbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((atbVar != null ? atbVar.k(i) : etb.lm.get(i)) != 0) {
                int red = Color.red(v0);
                int green = Color.green(v0);
                int blue = Color.blue(v0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = atbVar != null ? atbVar.k(i3) : etb.lm.get(i3);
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
        int v = etb.v(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(v)), Integer.valueOf(Color.green(v)), Integer.valueOf(Color.blue(v)));
    }

    public static String d(boolean z) {
        return m00.k(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(atb atbVar, boolean z) {
        int i = (atbVar == null ? !etb.I.o() : !atbVar.b()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + etb.v0(i2, atbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (atbVar != null ? atbVar.k(i3) : etb.lm.get(i3));
            }
        }
        int v0 = (((etb.v0(etb.p7, atbVar) + ((etb.v0(etb.Ji, atbVar) + ((etb.v0(etb.Fi, atbVar) + (i * 31)) * 31)) * 31)) * 31) + wja.S0) * 31;
        TextPaint textPaint = etb.o2;
        return hr9.k0() + ((v0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", wja.S0);
        TextPaint textPaint = etb.o2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(hr9.k0() / gl.p) + "px");
        return jSONObject;
    }
}
