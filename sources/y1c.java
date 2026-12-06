// default package

import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum y1c extends m4c {
    public y1c() {
        super("RcdataLessthanSign", 10);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.m('/')) {
            w1cVar.e();
            w1cVar.a(m4c.w);
            return;
        }
        if (pl1Var.o() && w1cVar.o != null) {
            String str = "</" + w1cVar.o;
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            String upperCase = str.toUpperCase(locale);
            if (pl1Var.p(lowerCase) <= -1 && pl1Var.p(upperCase) <= -1) {
                r1c d = w1cVar.d(false);
                String str2 = w1cVar.o;
                d.e = str2;
                d.f = str2 != null ? str2.toLowerCase(locale) : "";
                w1cVar.i = d;
                w1cVar.k();
                pl1Var.q();
                w1cVar.c = m4c.a;
                return;
            }
        }
        w1cVar.h("<");
        w1cVar.c = m4c.c;
    }
}
