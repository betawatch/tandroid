// default package

import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class wcd {
    public static final su5 a;
    public static final yn b;

    static {
        wn wnVar = new wn();
        su5 su5Var = new su5((byte) 2);
        a = su5Var;
        new Scope(1, "profile");
        new Scope(1, "email");
        b = new yn("SignIn.API", su5Var, wnVar);
    }
}
