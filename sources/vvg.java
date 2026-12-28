// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vvg {
    public static s21 a(int i, q21 q21Var, int i2) {
        int i3 = i2 & 2;
        q21 q21Var2 = q21.a;
        if (i3 != 0) {
            q21Var = q21Var2;
        }
        if (i == -2) {
            if (q21Var != q21Var2) {
                return new ou2(1, q21Var);
            }
            og1.p.getClass();
            return new s21(ng1.b);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? q21Var == q21Var2 ? new s21(i) : new ou2(i, q21Var) : new s21(ConnectionsManager.DEFAULT_DATACENTER_ID) : q21Var == q21Var2 ? new s21(0) : new ou2(1, q21Var);
        }
        if (q21Var == q21Var2) {
            return new ou2(1, q21.b);
        }
        ji6.l("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        return null;
    }
}
