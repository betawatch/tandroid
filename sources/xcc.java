// default package

import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum xcc extends lfc {
    public xcc() {
        super("RcdataLessthanSign", 10);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.m('/')) {
            vccVar.e();
            vccVar.a(lfc.w);
            return;
        }
        if (qm1Var.o() && vccVar.o != null) {
            String str = "</" + vccVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (qm1Var.p(lowerCase) <= -1 && qm1Var.p(upperCase) <= -1) {
                qcc d = vccVar.d(false);
                String str2 = vccVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                vccVar.i = d;
                vccVar.k();
                qm1Var.q();
                vccVar.c = lfc.a;
                return;
            }
        }
        vccVar.h("<");
        vccVar.c = lfc.c;
    }
}
