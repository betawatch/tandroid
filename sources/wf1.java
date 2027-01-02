// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg1 b;

    public /* synthetic */ wf1(pg1 pg1Var, byte b) {
        this.a = b;
        this.b = pg1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 0;
        final pg1 pg1Var = this.b;
        switch (b) {
            case 0:
                if (tLObject != null) {
                    final ihd ihdVar = (ihd) tLObject;
                    final byte b3 = 1;
                    pm.h3(new Runnable() { // from class: yf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            ihd ihdVar2 = ihdVar;
                            pg1 pg1Var2 = pg1Var;
                            switch (b4) {
                                case 0:
                                    pg1Var2.d1(ihdVar2);
                                    break;
                                default:
                                    pg1Var2.e1(ihdVar2);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 1:
                pg1Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList = ((Vector) tLObject).objects;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (arrayList.get(i) instanceof w8d) {
                            arrayList2.add((w8d) arrayList.get(i));
                        }
                    }
                    pg1Var.getMessagesController().o4(arrayList2, false);
                    break;
                }
                break;
            case 2:
                pg1Var.getClass();
                pm.h3(new k11(pg1Var, tLObject, (byte) 22));
                break;
            case 3:
                if (tLObject != null) {
                    final ihd ihdVar2 = (ihd) tLObject;
                    pm.h3(new Runnable() { // from class: yf1
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b2;
                            ihd ihdVar22 = ihdVar2;
                            pg1 pg1Var2 = pg1Var;
                            switch (b4) {
                                case 0:
                                    pg1Var2.d1(ihdVar22);
                                    break;
                                default:
                                    pg1Var2.e1(ihdVar22);
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            default:
                pm.h3(new vv0(pg1Var, bvbVar, tLObject, (byte) 16));
                break;
        }
    }
}
