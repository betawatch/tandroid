// default package

import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class vdd {
    public static final nv5 a;
    public static final no b;

    static {
        lo loVar = new lo();
        nv5 nv5Var = new nv5((byte) 2);
        a = nv5Var;
        new Scope(1, "profile");
        new Scope(1, "email");
        b = new no("SignIn.API", nv5Var, loVar);
    }
}
