// default package

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class vbd {
    public static final int[] a = {vxb.la, vxb.Pc, vxb.Yd, vxb.Rc, vxb.Hd};
    public static final int[] b = {vxb.lb, vxb.Qc, vxb.dc, vxb.Sc, vxb.Nb};
    public static final int[] c = {vxb.ob, vxb.pb, vxb.qb};

    public static String a(rxb rxbVar, boolean z) {
        boolean a2 = rxbVar != null ? rxbVar.a() : vxb.I.o();
        int[] iArr = z ? b : a;
        try {
            int s = vxb.s(a2 ? -16777216 : -1, b(rxbVar, z));
            int u0 = vxb.u0(iArr[1], rxbVar);
            int u02 = vxb.u0(iArr[2], rxbVar);
            int u03 = vxb.u0(iArr[3], rxbVar);
            int u04 = vxb.u0(iArr[4], rxbVar);
            int u05 = vxb.u0(vxb.xi, rxbVar);
            int u06 = vxb.u0(vxb.Bi, rxbVar);
            int s2 = vxb.s(s, vxb.p1(0.1f, u04));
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
            jSONObject.put("destructive_text_color", c(vxb.u0(vxb.j7, rxbVar), s));
            jSONObject.put("section_bg_color", c(s, s));
            jSONObject.put("section_header_text_color", c(u04, s));
            jSONObject.put("section_separator_color", c(vxb.p1(0.12f, u0), s));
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
            zf4.g(e, true);
            return o40.l(new StringBuilder("{\"colorScheme\":\""), a2 ? "dark" : "light", "\"}");
        }
    }

    public static int b(rxb rxbVar, boolean z) {
        int u0 = vxb.u0(z ? b[0] : a[0], rxbVar);
        if (z) {
            int[] iArr = c;
            int i = iArr[0];
            if ((rxbVar != null ? rxbVar.k(i) : vxb.dm.get(i)) != 0) {
                int red = Color.red(u0);
                int green = Color.green(u0);
                int blue = Color.blue(u0);
                int i2 = 1;
                for (int i3 : iArr) {
                    int k = rxbVar != null ? rxbVar.k(i3) : vxb.dm.get(i3);
                    if (k != 0) {
                        int red2 = Color.red(k) + red;
                        int green2 = Color.green(k) + green;
                        i2++;
                        blue = Color.blue(k) + blue;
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
        int s = vxb.s(i2, i);
        return String.format(Locale.US, "#%02x%02x%02x", Integer.valueOf(Color.red(s)), Integer.valueOf(Color.green(s)), Integer.valueOf(Color.blue(s)));
    }

    public static String d(boolean z) {
        return o40.l(new StringBuilder("{\"colorScheme\":\""), z ? "dark" : "light", "\"}");
    }

    public static int e(rxb rxbVar, boolean z) {
        int i = (rxbVar == null ? !vxb.I.o() : !rxbVar.a()) ? 0 : 1;
        for (int i2 : z ? b : a) {
            i = (i * 31) + vxb.u0(i2, rxbVar);
        }
        if (z) {
            for (int i3 : c) {
                i = (i * 31) + (rxbVar != null ? rxbVar.k(i3) : vxb.dm.get(i3));
            }
        }
        int u0 = (((vxb.u0(vxb.j7, rxbVar) + ((vxb.u0(vxb.Bi, rxbVar) + ((vxb.u0(vxb.xi, rxbVar) + (i * 31)) * 31)) * 31)) * 31) + doa.S0) * 31;
        TextPaint textPaint = vxb.i2;
        return gv9.k0() + ((u0 + (textPaint != null ? Float.floatToIntBits(textPaint.getTextSize()) : 0)) * 31);
    }

    public static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fontSize", doa.S0);
        TextPaint textPaint = vxb.i2;
        if (textPaint != null && textPaint.getTextSize() > 0.0f) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            jSONObject.put("lineHeight", Math.round(Math.max(1.0f, Math.min(3.0f, ((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / textPaint.getTextSize())) * 100.0f) / 100.0d);
        }
        jSONObject.put("padding", "8px " + Math.round(gv9.k0() / bm.p) + "px");
        return jSONObject;
    }
}
