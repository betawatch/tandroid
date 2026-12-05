// default package

import android.util.SparseIntArray;
import java.util.Comparator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd7 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;

    public /* synthetic */ yd7(kh7 kh7Var, byte b) {
        this.a = b;
        this.b = kh7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0062, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c8, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogFolder) == false) goto L57;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        TLRPC.Dialog dialog;
        int i;
        int i2;
        byte b = this.a;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) obj;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) obj2;
                qg7 qg7Var = kh7Var.t4;
                int i3 = qg7Var == null ? Integer.MIN_VALUE : qg7Var.j.get(dialog2.id, TLObject.FLAG_31);
                qg7 qg7Var2 = kh7Var.t4;
                int i4 = qg7Var2 == null ? Integer.MIN_VALUE : qg7Var2.j.get(dialog3.id, TLObject.FLAG_31);
                if (!(dialog2 instanceof TLRPC.TL_dialogFolder)) {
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
                    sw6 mediaDataController = kh7Var.getMediaDataController();
                    long i5 = uh3.i(dialog2, mediaDataController.T(dialog2.id, 0L));
                    long i6 = uh3.i(dialog3, mediaDataController.T(dialog3.id, 0L));
                    if (i5 >= i6) {
                        if (i5 <= i6) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 1:
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) obj;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) obj2;
                if (!(dialog4 instanceof TLRPC.TL_dialogFolder)) {
                    break;
                } else {
                    break;
                }
                if (dialog4.pinned) {
                    if (dialog5.pinned) {
                        int i7 = dialog4.pinnedNum;
                        int i8 = dialog5.pinnedNum;
                        if (i7 >= i8) {
                            if (i7 <= i8) {
                                return 0;
                            }
                        }
                        return 1;
                    }
                    return -1;
                }
                if (!dialog5.pinned) {
                    sw6 mediaDataController2 = kh7Var.getMediaDataController();
                    long i9 = uh3.i(dialog4, mediaDataController2.T(dialog4.id, 0L));
                    long i10 = uh3.i(dialog5, mediaDataController2.T(dialog5.id, 0L));
                    if (i9 >= i10) {
                        if (i9 <= i10) {
                            return 0;
                        }
                        return -1;
                    }
                }
                return 1;
            case 2:
                pg7 pg7Var = (pg7) obj2;
                TLRPC.Dialog dialog6 = ((pg7) obj).d;
                if (dialog6 != null && (dialog = pg7Var.d) != null) {
                    return kh7Var.v4.compare(dialog6, dialog);
                }
                if (pg7Var.d != null) {
                    return 1;
                }
                return dialog6 != null ? -1 : 0;
            case 3:
                SparseIntArray sparseIntArray = kh7Var.H0;
                i = sparseIntArray.get(((is8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray.get(((is8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
            default:
                SparseIntArray sparseIntArray2 = kh7Var.G0;
                i = sparseIntArray2.get(((is8) obj).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                i2 = sparseIntArray2.get(((is8) obj2).a, ConnectionsManager.DEFAULT_DATACENTER_ID);
                break;
        }
        return i - i2;
    }
}
