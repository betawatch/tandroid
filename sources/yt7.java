// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt7 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;

    public /* synthetic */ yt7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        su7 su7Var;
        byte b = this.a;
        byte b2 = 4;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue() && !xu7Var.h) {
                    nm.i3(new xt7(xu7Var, b2), 420L);
                    break;
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue() && !xu7Var.h) {
                    nm.i3(new xt7(xu7Var, b2), 420L);
                    xu7Var.y1(1, true);
                    break;
                }
                break;
            case 2:
                Integer num = (Integer) obj;
                num.getClass();
                HashSet hashSet = xu7Var.d;
                if (!xu7Var.f) {
                    if (!hashSet.remove(num)) {
                        hashSet.add(num);
                    }
                    xu7Var.g2(xu7Var.b[0]);
                    xu7Var.h2(true);
                    break;
                }
                break;
            case 3:
                xu7Var.u1((String) obj);
                break;
            case 4:
                xu7Var.getClass();
                Integer A = Utilities.A((String) obj);
                HashSet hashSet2 = xu7Var.o0;
                if (!hashSet2.remove(A)) {
                    hashSet2.add(A);
                }
                xu7Var.g2(xu7Var.b[1]);
                xu7Var.h2(true);
                break;
            case 5:
                TLRPC.Message message = (TLRPC.Message) obj;
                if (!xu7Var.h && (su7Var = xu7Var.b[0].h) != null) {
                    for (int i = 0; i < su7Var.getChildCount(); i++) {
                        View childAt = su7Var.getChildAt(i);
                        if (childAt instanceof yd4) {
                            yd4 yd4Var = (yd4) childAt;
                            if (yd4Var.getMessage() != null && yd4Var.getMessage().k == message) {
                                yd4Var.D(true);
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                HashSet hashSet3 = xu7Var.x0;
                hashSet3.clear();
                hashSet3.addAll((HashSet) obj);
                xu7Var.g2(xu7Var.b[0]);
                xu7Var.h2(true);
                break;
        }
    }
}
