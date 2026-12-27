// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw0 b;

    public /* synthetic */ vv0(bw0 bw0Var, byte b) {
        this.a = b;
        this.b = bw0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bw0 bw0Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 1;
                an.h3(new Runnable() { // from class: tv0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        bw0 bw0Var2 = bw0Var;
                        switch (b3) {
                            case 0:
                                bw0Var2.j = new ArrayList();
                                bw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    kq7.w1(bw0Var2.a).q4(bw0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = bw0Var2.a;
                                bw0Var2.l = new ArrayList();
                                bw0Var2.k = false;
                                if (tLObject2 instanceof glc) {
                                    glc glcVar = (glc) tLObject2;
                                    kq7.w1(i2).j4(glcVar.chats, false);
                                    bw0Var2.l.addAll(glcVar.chats);
                                }
                                e38.f(i2).k(e38.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 0;
                an.h3(new Runnable() { // from class: tv0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        bw0 bw0Var2 = bw0Var;
                        switch (b32) {
                            case 0:
                                bw0Var2.j = new ArrayList();
                                bw0Var2.i = false;
                                if (tLObject2 instanceof Vector) {
                                    Vector vector = (Vector) tLObject2;
                                    for (int i = 0; i < vector.objects.size(); i++) {
                                        bw0Var2.j.add((TLRPC.User) vector.objects.get(i));
                                    }
                                    kq7.w1(bw0Var2.a).q4(bw0Var2.j, false);
                                    break;
                                }
                                break;
                            default:
                                int i2 = bw0Var2.a;
                                bw0Var2.l = new ArrayList();
                                bw0Var2.k = false;
                                if (tLObject2 instanceof glc) {
                                    glc glcVar = (glc) tLObject2;
                                    kq7.w1(i2).j4(glcVar.chats, false);
                                    bw0Var2.l.addAll(glcVar.chats);
                                }
                                e38.f(i2).k(e38.T3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
