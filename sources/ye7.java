// default package

import android.util.SparseIntArray;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye7 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;

    public /* synthetic */ ye7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r13 instanceof kyb) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if ((r13 instanceof kyb) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if ((r13 instanceof kyb) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c8, code lost:
    
        if ((r13 instanceof kyb) == false) goto L57;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        yxb yxbVar;
        int i;
        int i2;
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                yxb yxbVar2 = (yxb) obj;
                yxb yxbVar3 = (yxb) obj2;
                ni7 ni7Var = gj7Var.x4;
                int i3 = ni7Var == null ? Integer.MIN_VALUE : ni7Var.j.get(yxbVar2.id, TLObject.FLAG_31);
                ni7 ni7Var2 = gj7Var.x4;
                int i4 = ni7Var2 == null ? Integer.MIN_VALUE : ni7Var2.j.get(yxbVar3.id, TLObject.FLAG_31);
                if (!(yxbVar2 instanceof kyb)) {
                    break;
                } else {
                    break;
                }
                if (i3 != Integer.MIN_VALUE) {
                    if (i4 != Integer.MIN_VALUE) {
                        if (i3 <= i4) {
                            if (i3 >= i4) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (i4 == Integer.MIN_VALUE) {
                    sy6 mediaDataController = gj7Var.getMediaDataController();
                    long i5 = fj3.i(yxbVar2, mediaDataController.U(yxbVar2.id, 0L));
                    long i6 = fj3.i(yxbVar3, mediaDataController.U(yxbVar3.id, 0L));
                    if (i5 >= i6) {
                        if (i5 <= i6) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 1:
                yxb yxbVar4 = (yxb) obj;
                yxb yxbVar5 = (yxb) obj2;
                if (!(yxbVar4 instanceof kyb)) {
                    break;
                } else {
                    break;
                }
                if (yxbVar4.pinned) {
                    if (yxbVar5.pinned) {
                        int i7 = yxbVar4.pinnedNum;
                        int i8 = yxbVar5.pinnedNum;
                        if (i7 >= i8) {
                            if (i7 <= i8) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (!yxbVar5.pinned) {
                    sy6 mediaDataController2 = gj7Var.getMediaDataController();
                    long i9 = fj3.i(yxbVar4, mediaDataController2.U(yxbVar4.id, 0L));
                    long i10 = fj3.i(yxbVar5, mediaDataController2.U(yxbVar5.id, 0L));
                    if (i9 >= i10) {
                        if (i9 <= i10) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 2:
                mi7 mi7Var = (mi7) obj2;
                yxb yxbVar6 = ((mi7) obj).d;
                if (yxbVar6 != null && (yxbVar = mi7Var.d) != null) {
                    return gj7Var.z4.compare(yxbVar6, yxbVar);
                }
                if (mi7Var.d != null) {
                    return 1;
                }
                return yxbVar6 != null ? -1 : 0;
            case 3:
                SparseIntArray sparseIntArray = gj7Var.K0;
                i = sparseIntArray.get(((gu8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray.get(((gu8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
            default:
                SparseIntArray sparseIntArray2 = gj7Var.J0;
                i = sparseIntArray2.get(((gu8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray2.get(((gu8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
        }
        return i - i2;
    }
}
