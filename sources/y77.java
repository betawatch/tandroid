// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class y77 implements Comparator {
    public static final y77 b = new y77(0);
    public static final y77 c = new y77(1);
    public static final y77 d = new y77(2);
    public static final /* synthetic */ y77 e = new y77(3);
    public static final /* synthetic */ y77 f = new y77(12);
    public static final /* synthetic */ y77 h = new y77(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ y77(byte b2) {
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
                return ((t97) obj).d.compareToIgnoreCase(((t97) obj2).d);
            case 1:
                return ((t97) obj).d.compareToIgnoreCase(((t97) obj2).d);
            case 2:
                return ((t97) obj).d.compareToIgnoreCase(((t97) obj2).d);
            case 3:
                ((rwd) obj2).getClass();
                ((rwd) obj).getClass();
                return 0;
            case 4:
                return ((qq2) obj2).b() - ((qq2) obj).b();
            case 5:
                gv3 gv3Var = (gv3) obj;
                gv3 gv3Var2 = (gv3) obj2;
                int i = gv3Var.a - gv3Var2.a;
                return i == 0 ? gv3Var.b - gv3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof tv3 ? ((tv3) runnable2).a : 1) - (runnable instanceof tv3 ? ((tv3) runnable).a : 1);
            case 7:
                z35 z35Var = (z35) obj;
                z35 z35Var2 = (z35) obj2;
                RecyclerView recyclerView = z35Var.d;
                if ((recyclerView == null) == (z35Var2.d == null)) {
                    boolean z = z35Var.a;
                    if (z == z35Var2.a) {
                        int i2 = z35Var2.b - z35Var.b;
                        if (i2 == 0 && (i2 = z35Var.c - z35Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((xjb) obj).d - ((xjb) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((f5d) obj).b - ((f5d) obj2).b;
            case 11:
                g5d g5dVar = (g5d) ((View) obj).getLayoutParams();
                g5d g5dVar2 = (g5d) ((View) obj2).getLayoutParams();
                boolean z2 = g5dVar.a;
                return z2 != g5dVar2.a ? z2 ? 1 : -1 : g5dVar.e - g5dVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                pg4 pg4Var = (pg4) obj2;
                pg4 pg4Var2 = (pg4) obj;
                return !pg4Var2.a.equals(pg4Var.a) ? pg4Var2.a.compareTo(pg4Var.a) : Long.compare(pg4Var2.b(), pg4Var.b());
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
