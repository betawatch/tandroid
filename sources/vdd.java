// default package

import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class vdd {
    public static final lv5 a;
    public static final mo b;

    static {
        ko koVar = new ko();
        lv5 lv5Var = new lv5((byte) 2);
        a = lv5Var;
        new Scope(1, "profile");
        new Scope(1, "email");
        b = new mo("SignIn.API", lv5Var, koVar);
    }
}
