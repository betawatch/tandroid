// default package

import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
