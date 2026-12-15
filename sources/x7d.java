// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qmc
    public final void a(Object obj) {
        kjc kjcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                a8d a8dVar = (a8d) obj2;
                a8dVar.r = ((ArrayList) obj).size();
                za zaVar = a8dVar.a;
                if (zaVar != null && (kjcVar = zaVar.h3) != null && zaVar.H) {
                    kjcVar.O(true);
                    break;
                }
                break;
            default:
                mdd mddVar = (mdd) obj2;
                if (((c46) obj) == c46.d && ((b = mddVar.s) == 2 || b == 3)) {
                    mddVar.s = (byte) 1;
                }
                mddVar.h.run();
                break;
        }
    }
}
