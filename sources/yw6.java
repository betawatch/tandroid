// default package

import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class yw6 {
    public byte a;
    public String b;
    public fwb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, l55 l55Var, int i) {
        zvb d;
        fwb fwbVar = (fwb) this.g.get(str);
        if (fwbVar != null) {
            Object c = fwbVar.c(l55Var);
            if (c instanceof zvb) {
                return ((zvb) c).a;
            }
            if ((c instanceof String) && (d = fwb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, l55 l55Var, float f) {
        fwb fwbVar = (fwb) this.g.get(str);
        return fwbVar == null ? f : fwb.f(fwbVar.c(l55Var), f);
    }

    public final String c(String str, l55 l55Var, String str2) {
        fwb fwbVar = (fwb) this.g.get(str);
        if (fwbVar != null) {
            Object c = fwbVar.c(l55Var);
            String g = c == null ? null : fwb.g(c);
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
