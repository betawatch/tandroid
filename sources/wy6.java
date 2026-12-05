// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wy6 implements Comparator {
    public static final wy6 b = new wy6(0);
    public static final wy6 c = new wy6(1);
    public static final wy6 d = new wy6(2);
    public static final /* synthetic */ wy6 e = new wy6(3);
    public static final /* synthetic */ wy6 f = new wy6(12);
    public static final /* synthetic */ wy6 h = new wy6(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ wy6(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c6, code lost:
    
        if (r5 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cf, code lost:
    
        if (r5 != false) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((r07) obj).d.compareToIgnoreCase(((r07) obj2).d);
            case 1:
                return ((r07) obj).d.compareToIgnoreCase(((r07) obj2).d);
            case 2:
                return ((r07) obj).d.compareToIgnoreCase(((r07) obj2).d);
            case 3:
                ((sgd) obj2).getClass();
                ((sgd) obj).getClass();
                return 0;
            case 4:
                return ((qn2) obj2).b() - ((qn2) obj).b();
            case 5:
                nq3 nq3Var = (nq3) obj;
                nq3 nq3Var2 = (nq3) obj2;
                int i = nq3Var.a - nq3Var2.a;
                return i == 0 ? nq3Var.b - nq3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof zq3 ? ((zq3) runnable2).a : 1) - (runnable instanceof zq3 ? ((zq3) runnable).a : 1);
            case 7:
                tx4 tx4Var = (tx4) obj;
                tx4 tx4Var2 = (tx4) obj2;
                RecyclerView recyclerView = tx4Var.d;
                if ((recyclerView == null) == (tx4Var2.d == null)) {
                    boolean z = tx4Var.a;
                    if (z == tx4Var2.a) {
                        int i2 = tx4Var2.b - tx4Var.b;
                        if (i2 == 0 && (i2 = tx4Var.c - tx4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((n7b) obj).d - ((n7b) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((rpc) obj).b - ((rpc) obj2).b;
            case 11:
                spc spcVar = (spc) ((View) obj).getLayoutParams();
                spc spcVar2 = (spc) ((View) obj2).getLayoutParams();
                boolean z2 = spcVar.a;
                return z2 != spcVar2.a ? z2 ? 1 : -1 : spcVar.e - spcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                ab4 ab4Var = (ab4) obj2;
                ab4 ab4Var2 = (ab4) obj;
                return !ab4Var2.a.equals(ab4Var.a) ? ab4Var2.a.compareTo(ab4Var.a) : Long.compare(ab4Var2.b(), ab4Var.b());
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            default:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                Comparable comparable = (Comparable) entry.getKey();
                Comparable comparable2 = (Comparable) entry2.getKey();
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
        }
    }
}
