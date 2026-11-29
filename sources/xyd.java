// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class xyd {
    public static z11 a(int i, x11 x11Var, int i2) {
        int i3 = i2 & 2;
        x11 x11Var2 = x11.a;
        if (i3 != 0) {
            x11Var = x11Var2;
        }
        if (i == -2) {
            if (x11Var != x11Var2) {
                return new vt2(1, x11Var);
            }
            xf1.p.getClass();
            return new z11(wf1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? x11Var == x11Var2 ? new z11(i) : new vt2(i, x11Var) : new z11(ConnectionsManager.DEFAULT_DATACENTER_ID) : x11Var == x11Var2 ? new z11(0) : new vt2(1, x11Var);
        }
        if (x11Var == x11Var2) {
            return new vt2(1, x11.b);
        }
        no5.i("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
