// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class y17 implements Comparator {
    public static final y17 b = new y17(0);
    public static final y17 c = new y17(1);
    public static final y17 d = new y17(2);
    public static final /* synthetic */ y17 e = new y17(3);
    public static final /* synthetic */ y17 f = new y17(12);
    public static final /* synthetic */ y17 h = new y17(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ y17(byte b2) {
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
                return ((s37) obj).d.compareToIgnoreCase(((s37) obj2).d);
            case 1:
                return ((s37) obj).d.compareToIgnoreCase(((s37) obj2).d);
            case 2:
                return ((s37) obj).d.compareToIgnoreCase(((s37) obj2).d);
            case 3:
                ((ymd) obj2).getClass();
                ((ymd) obj).getClass();
                return 0;
            case 4:
                return ((jo2) obj2).b() - ((jo2) obj).b();
            case 5:
                or3 or3Var = (or3) obj;
                or3 or3Var2 = (or3) obj2;
                int i = or3Var.a - or3Var2.a;
                return i == 0 ? or3Var.b - or3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof as3 ? ((as3) runnable2).a : 1) - (runnable instanceof as3 ? ((as3) runnable).a : 1);
            case 7:
                yy4 yy4Var = (yy4) obj;
                yy4 yy4Var2 = (yy4) obj2;
                RecyclerView recyclerView = yy4Var.d;
                if ((recyclerView == null) == (yy4Var2.d == null)) {
                    boolean z = yy4Var.a;
                    if (z == yy4Var2.a) {
                        int i2 = yy4Var2.b - yy4Var.b;
                        if (i2 == 0 && (i2 = yy4Var.c - yy4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return ((zbb) obj).d - ((zbb) obj2).d;
            case 9:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 10:
                return ((uvc) obj).b - ((uvc) obj2).b;
            case 11:
                vvc vvcVar = (vvc) ((View) obj).getLayoutParams();
                vvc vvcVar2 = (vvc) ((View) obj2).getLayoutParams();
                boolean z2 = vvcVar.a;
                return z2 != vvcVar2.a ? z2 ? 1 : -1 : vvcVar.e - vvcVar2.e;
            case 12:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 13:
                vb4 vb4Var = (vb4) obj2;
                vb4 vb4Var2 = (vb4) obj;
                return !vb4Var2.a.equals(vb4Var.a) ? vb4Var2.a.compareTo(vb4Var.a) : Long.compare(vb4Var2.b(), vb4Var.b());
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
