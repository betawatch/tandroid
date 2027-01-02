// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import j$.util.Objects;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Map;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wv6 implements Comparator {
    public static final wv6 b = new wv6((byte) 0);
    public static final wv6 c = new wv6((byte) 1);
    public static final wv6 d = new wv6((byte) 2);
    public static final /* synthetic */ wv6 e = new wv6((byte) 3);
    public static final /* synthetic */ wv6 f = new wv6((byte) 14);
    public static final /* synthetic */ wv6 h = new wv6((byte) 15);
    public final /* synthetic */ byte a;

    public wv6(i48 i48Var) {
        this.a = (byte) 10;
    }

    public static String b(TLObject tLObject) {
        if (!(tLObject instanceof w8d)) {
            return tLObject instanceof jlb ? ((jlb) tLObject).title : "";
        }
        w8d w8dVar = (w8d) tLObject;
        return wu2.m(0, w8dVar.first_name, w8dVar.last_name);
    }

    public final int a(ztc ztcVar) {
        if (ztcVar instanceof auc) {
            return 0;
        }
        if (ztcVar instanceof euc) {
            return 1;
        }
        if (ztcVar instanceof fuc) {
            return 2;
        }
        if (ztcVar instanceof guc) {
            return 3;
        }
        if (ztcVar instanceof huc) {
            return 4;
        }
        if (ztcVar instanceof iuc) {
            return 5;
        }
        if (ztcVar instanceof cuc) {
            return 6;
        }
        if (ztcVar instanceof duc) {
            return 7;
        }
        if (ztcVar instanceof buc) {
            return i48.p1(((buc) ztcVar).field);
        }
        return 100;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if (r5 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f4, code lost:
    
        if (r5 != false) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return ((qx6) obj).d.compareToIgnoreCase(((qx6) obj2).d);
            case 1:
                return ((qx6) obj).d.compareToIgnoreCase(((qx6) obj2).d);
            case 2:
                return ((qx6) obj).d.compareToIgnoreCase(((qx6) obj2).d);
            case 3:
                ((khg) obj2).getClass();
                ((khg) obj).getClass();
                return 0;
            case 4:
                return ((kl2) obj2).b() - ((kl2) obj).b();
            case 5:
                bp3 bp3Var = (bp3) obj;
                bp3 bp3Var2 = (bp3) obj2;
                int i = bp3Var.a - bp3Var2.a;
                return i == 0 ? bp3Var.b - bp3Var2.b : i;
            case 6:
                Runnable runnable = (Runnable) obj;
                Runnable runnable2 = (Runnable) obj2;
                return (runnable2 instanceof op3 ? ((op3) runnable2).a : 1) - (runnable instanceof op3 ? ((op3) runnable).a : 1);
            case 7:
                kv4 kv4Var = (kv4) obj;
                kv4 kv4Var2 = (kv4) obj2;
                RecyclerView recyclerView = kv4Var.d;
                if ((recyclerView == null) == (kv4Var2.d == null)) {
                    boolean z = kv4Var.a;
                    if (z == kv4Var2.a) {
                        int i2 = kv4Var2.b - kv4Var.b;
                        if (i2 == 0 && (i2 = kv4Var.c - kv4Var2.c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 8:
                return b((TLObject) obj).compareTo(b((TLObject) obj2));
            case 9:
                return ((iya) obj).d - ((iya) obj2).d;
            case 10:
                int a = a((ztc) obj);
                int a2 = a((ztc) obj2);
                if (a < a2) {
                    return -1;
                }
                return a > a2 ? 1 : 0;
            case 11:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress.getClass() != ((InetAddress) obj2).getClass()) {
                    return inetAddress instanceof Inet6Address ? -1 : 1;
                }
                return 0;
            case 12:
                return ((zqf) obj).b - ((zqf) obj2).b;
            case 13:
                arf arfVar = (arf) ((View) obj).getLayoutParams();
                arf arfVar2 = (arf) ((View) obj2).getLayoutParams();
                boolean z2 = arfVar.a;
                return z2 != arfVar2.a ? z2 ? 1 : -1 : arfVar.e - arfVar2.e;
            case 14:
                return ((Scope) obj).b.compareTo(((Scope) obj2).b);
            case 15:
                a94 a94Var = (a94) obj2;
                a94 a94Var2 = (a94) obj;
                return !a94Var2.a.equals(a94Var.a) ? a94Var2.a.compareTo(a94Var.a) : Long.compare(a94Var2.b(), a94Var.b());
            case 16:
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

    public /* synthetic */ wv6(byte b2) {
        this.a = b2;
    }
}
