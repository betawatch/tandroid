// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class yqd {
    public static final /* synthetic */ int a = 0;

    static {
        int i = drd.D;
    }

    public static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            String str = simpleName + ":" + message;
            int i = xod.a;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }

    public static fpe b(int i, int i2, gj0 gj0Var, String str, dse dseVar) {
        try {
            mqe s = fre.s();
            int i3 = gj0Var.a;
            s.b();
            fre.r((fre) s.b, i3);
            String str2 = gj0Var.c;
            s.b();
            fre.o((fre) s.b, str2);
            int i4 = gj0Var.b;
            if (i4 != 0) {
                s.b();
                fre.p((fre) s.b, i4);
            }
            if (i != 0) {
                s.b();
                fre.q((fre) s.b, i);
            }
            if (str != null) {
                s.b();
                fre.n((fre) s.b, str);
            }
            toe u = fpe.u();
            u.c(s);
            u.b();
            fpe.t((fpe) u.b, i2);
            if (!dseVar.equals(dse.b)) {
                u.b();
                fpe.p((fpe) u.b, dseVar);
            }
            return (fpe) u.a();
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    public static fqe c(int i, dse dseVar) {
        try {
            npe s = fqe.s();
            s.b();
            fqe.r((fqe) s.b, i);
            if (!dseVar.equals(dse.b)) {
                s.b();
                fqe.o((fqe) s.b, dseVar);
            }
            return (fqe) s.a();
        } catch (Exception e) {
            xod.i("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }
}
