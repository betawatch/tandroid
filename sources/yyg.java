// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class yyg {
    public static t21 a(int i, r21 r21Var, int i2) {
        int i3 = i2 & 2;
        r21 r21Var2 = r21.a;
        if (i3 != 0) {
            r21Var = r21Var2;
        }
        if (i == -2) {
            if (r21Var != r21Var2) {
                return new pu2(1, r21Var);
            }
            pg1.p.getClass();
            return new t21(og1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? r21Var == r21Var2 ? new t21(i) : new pu2(i, r21Var) : new t21(ConnectionsManager.DEFAULT_DATACENTER_ID) : r21Var == r21Var2 ? new t21(0) : new pu2(1, r21Var);
        }
        if (r21Var == r21Var2) {
            return new pu2(1, r21.b);
        }
        ej6.j("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
