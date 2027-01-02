// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class zlh {
    public static c21 a(int i, a21 a21Var, int i2) {
        int i3 = i2 & 2;
        a21 a21Var2 = a21.a;
        if (i3 != 0) {
            a21Var = a21Var2;
        }
        if (i == -2) {
            if (a21Var != a21Var2) {
                return new ds2(1, a21Var);
            }
            uf1.p.getClass();
            return new c21(tf1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? a21Var == a21Var2 ? new c21(i) : new ds2(i, a21Var) : new c21(ConnectionsManager.DEFAULT_DATACENTER_ID) : a21Var == a21Var2 ? new c21(0) : new ds2(1, a21Var);
        }
        if (a21Var == a21Var2) {
            return new ds2(1, a21.b);
        }
        ld6.l("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
