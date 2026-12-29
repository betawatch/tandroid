// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk6 b;
    public final /* synthetic */ mq5 c;

    public /* synthetic */ wj6(lk6 lk6Var, mq5 mq5Var, byte b) {
        this.a = b;
        this.b = lk6Var;
        this.c = mq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lk6 lk6Var = this.b;
                mq5 mq5Var = this.c;
                if (lk6Var.K != null && lk6Var.getParentActivity() != null) {
                    try {
                        ((vn2) mq5Var).z();
                        ((jbi) a.j()).initializeMaps(a.b);
                        ((vn2) lk6Var.K).q(new px(lk6Var, (byte) 9));
                        lk6Var.A0 = true;
                        if (lk6Var.B0) {
                            ((vn2) lk6Var.K).D();
                            break;
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                lk6 lk6Var2 = this.b;
                mq5 mq5Var2 = this.c;
                try {
                    ((vn2) mq5Var2).z();
                } catch (Exception unused) {
                }
                nm.h3(new wj6(lk6Var2, mq5Var2, (byte) 0));
                break;
        }
    }
}
