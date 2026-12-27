// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui1 b;

    public /* synthetic */ zh1(ui1 ui1Var, byte b) {
        this.a = b;
        this.b = ui1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ui1 ui1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final nic nicVar = (nic) tLObject;
                    final byte b3 = 1;
                    an.h3(new Runnable() { // from class: xh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            nic nicVar2 = nicVar;
                            ui1 ui1Var2 = ui1Var;
                            switch (b4) {
                                case 0:
                                    ui1Var2.d1(nicVar2);
                                    break;
                                default:
                                    ui1Var2.e1(nicVar2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                ui1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    ui1Var.getMessagesController().q4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                ui1Var.getClass();
                an.h3(new b31(ui1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final nic nicVar2 = (nic) tLObject;
                    an.h3(new Runnable() { // from class: xh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            nic nicVar22 = nicVar2;
                            ui1 ui1Var2 = ui1Var;
                            switch (b4) {
                                case 0:
                                    ui1Var2.d1(nicVar22);
                                    break;
                                default:
                                    ui1Var2.e1(nicVar22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                an.h3(new fy0(ui1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
