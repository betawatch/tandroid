// default package

import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0189, code lost:
    
        if (r14.b != 0) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r12v41, types: [int] */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v63 */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int a;
        int a2;
        byte b = this.a;
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((j01) obj3).H;
                return Integer.compare(((g01) arrayList.get(((Integer) obj).intValue())).b, ((g01) arrayList.get(((Integer) obj2).intValue())).b);
            case 1:
                g02 g02Var = (g02) obj3;
                return Integer.compare(g02Var.d((v77) obj), g02Var.d((v77) obj2));
            case 2:
                List list = (List) obj3;
                iv4 iv4Var = (iv4) obj;
                iv4 iv4Var2 = (iv4) obj2;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                if (iv4Var.b == 0) {
                    break;
                } else if (iv4Var2.b == 0) {
                    return 1;
                }
                int indexOf = list.indexOf(iv4Var);
                int indexOf2 = list.indexOf(iv4Var2);
                if (indexOf > indexOf2) {
                    return 1;
                }
                if (indexOf >= indexOf2) {
                    return 0;
                }
                return -1;
            case 3:
                ArrayList arrayList2 = ((k14) obj3).H0.e1;
                int indexOf3 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf4 = arrayList2.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf3 < 0 || indexOf4 < 0) {
                    return 0;
                }
                return indexOf3 - indexOf4;
            case 4:
                SparseIntArray sparseIntArray = (SparseIntArray) obj3;
                return sparseIntArray.get(((ra4) obj).e, ConnectionsManager.DEFAULT_DATACENTER_ID) - sparseIntArray.get(((ra4) obj2).e, ConnectionsManager.DEFAULT_DATACENTER_ID);
            case 5:
                bq6 bq6Var = (bq6) obj3;
                a = bq6Var.a(obj2);
                a2 = bq6Var.a(obj);
                break;
            case 6:
                int[] iArr = (int[]) obj3;
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int i2 = iArr[num.intValue()] < 0 ? Integer.MAX_VALUE : iArr[num.intValue()];
                if (iArr[num2.intValue()] >= 0) {
                    i = iArr[num2.intValue()];
                }
                return i2 != i ? Integer.compare(i2, i) : Integer.compare(num.intValue(), num2.intValue());
            case 7:
                float[] fArr = ((pya) obj3).r;
                return Float.compare(fArr[((Integer) obj).intValue()], fArr[((Integer) obj2).intValue()]);
            case 8:
                StickersActivity stickersActivity = (StickersActivity) obj3;
                int indexOf5 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj);
                int indexOf6 = stickersActivity.d.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                if (indexOf5 < 0 || indexOf6 < 0) {
                    return 0;
                }
                return indexOf5 - indexOf6;
            case 9:
                dbb dbbVar = (dbb) obj3;
                int i3 = dbbVar.a;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) obj;
                TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) obj2;
                long n = bh3.n(peerStories.peer);
                long n2 = bh3.n(peerStories2.peer);
                boolean L = dbbVar.L(n);
                boolean L2 = dbbVar.L(n2);
                boolean K = dbbVar.K(n);
                boolean K2 = dbbVar.K(n2);
                boolean G = dbbVar.G(n);
                boolean G2 = dbbVar.G(n2);
                if (G != G2) {
                    return (G2 ? 1 : 0) - (G ? 1 : 0);
                }
                if (L != L2) {
                    return (L2 ? 1 : 0) - (L ? 1 : 0);
                }
                if (K != K2) {
                    return (K2 ? 1 : 0) - (K ? 1 : 0);
                }
                boolean C = ogc.C(n);
                boolean C2 = ogc.C(n2);
                if (C != C2) {
                    return (C2 ? 1 : 0) - (C ? 1 : 0);
                }
                TLRPC.User X1 = fg7.s1(i3).X1(Long.valueOf(n));
                ?? r12 = X1 == null ? 0 : X1.premium;
                TLRPC.User X12 = fg7.s1(i3).X1(Long.valueOf(n2));
                ?? r0 = X12 == null ? 0 : X12.premium;
                if (r12 == r0) {
                    return (peerStories2.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) m00.g(1, peerStories2.stories)).date) - (peerStories.stories.isEmpty() ? 0 : ((TL_stories.StoryItem) m00.g(1, peerStories.stories)).date);
                }
                return r0 - r12;
            case 10:
                dob dobVar = (dob) obj3;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) obj;
                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj2;
                int b2 = dobVar.b(pagetablecell);
                int b3 = dobVar.b(pagetablecell2);
                return b2 != b3 ? Integer.compare(b2, b3) : Integer.compare(dobVar.a(pagetablecell), dobVar.a(pagetablecell2));
            default:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                a = spannableStringBuilder.getSpanStart((jrb) obj2);
                a2 = spannableStringBuilder.getSpanStart((jrb) obj);
                break;
        }
        return a - a2;
    }
}
