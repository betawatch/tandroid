// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv0 b;

    public /* synthetic */ vu0(bv0 bv0Var, byte b) {
        this.a = b;
        this.b = bv0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bv0 bv0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                nm.h3(new Runnable() { // from class: tu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var2 = bv0Var;
                        switch (b3) {
                            case 0:
                                bv0Var2.j = new ArrayList();
                                bv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bv0Var2.j.add((k2d) vector.objects.get(i));
                                    }
                                    mk7.w1(bv0Var2.a).o4(bv0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = bv0Var2.a;
                                bv0Var2.l = new ArrayList();
                                bv0Var2.k = false;
                                if (tLObject2 instanceof odd) {
                                    odd oddVar = (odd) tLObject2;
                                    mk7.w1(i2).h4(oddVar.chats, false);
                                    bv0Var2.l.addAll(oddVar.chats);
                                }
                                ex7.f(i2).k(ex7.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                nm.h3(new Runnable() { // from class: tu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var2 = bv0Var;
                        switch (b32) {
                            case 0:
                                bv0Var2.j = new ArrayList();
                                bv0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bv0Var2.j.add((k2d) vector.objects.get(i));
                                    }
                                    mk7.w1(bv0Var2.a).o4(bv0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = bv0Var2.a;
                                bv0Var2.l = new ArrayList();
                                bv0Var2.k = false;
                                if (tLObject2 instanceof odd) {
                                    odd oddVar = (odd) tLObject2;
                                    mk7.w1(i2).h4(oddVar.chats, false);
                                    bv0Var2.l.addAll(oddVar.chats);
                                }
                                ex7.f(i2).k(ex7.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
