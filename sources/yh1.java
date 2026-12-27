// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti1 b;

    public /* synthetic */ yh1(ti1 ti1Var, byte b) {
        this.a = b;
        this.b = ti1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final ti1 ti1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final fhc fhcVar = (fhc) tLObject;
                    final byte b3 = 1;
                    an.h3(new Runnable() { // from class: wh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            fhc fhcVar2 = fhcVar;
                            ti1 ti1Var2 = ti1Var;
                            switch (b4) {
                                case 0:
                                    ti1Var2.d1(fhcVar2);
                                    break;
                                default:
                                    ti1Var2.e1(fhcVar2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                ti1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof TLRPC.User) {
                            arrayList2.add((TLRPC.User) arrayList.get(i));
                        }
                    }
                    ti1Var.getMessagesController().q4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                ti1Var.getClass();
                an.h3(new a31(ti1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final fhc fhcVar2 = (fhc) tLObject;
                    an.h3(new Runnable() { // from class: wh1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            fhc fhcVar22 = fhcVar2;
                            ti1 ti1Var2 = ti1Var;
                            switch (b4) {
                                case 0:
                                    ti1Var2.d1(fhcVar22);
                                    break;
                                default:
                                    ti1Var2.e1(fhcVar22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                an.h3(new fy0(ti1Var, tL_error, tLObject, (byte) 15));
                break;
        }
    }
}
