// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zw8 extends vw8 {
    public final f17 b;
    public final woa c;

    public zw8(woa woaVar) {
        mz5 mz5Var;
        this.c = woaVar;
        f17 f17Var = woaVar.y;
        this.b = f17Var;
        this.a.p0(an.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.n0(0, 0, true);
        String str = f17Var.g;
        int i = f17Var.C;
        if (str != null) {
            mz5Var = mz5.g(str);
        } else {
            String str2 = f17Var.c;
            if (str2 != null) {
                mz5Var = mz5.g(str2);
            } else if (f17Var.I == null) {
                imageReceiver.f();
                mz5Var = null;
            } else if (!f17Var.b || f17Var.d()) {
                StringBuilder l = uwb.l(i, "thumb://", ":");
                l.append(f17Var.I);
                mz5Var = mz5.g(l.toString());
                imageReceiver.n0(f17Var.J, f17Var.K, true);
            } else {
                StringBuilder l2 = uwb.l(i, "vthumb://", ":");
                l2.append(f17Var.I);
                mz5Var = mz5.g(l2.toString());
            }
        }
        mz5 mz5Var2 = mz5Var;
        if (mz5Var2 != null) {
            imageReceiver.c0(mz5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}
