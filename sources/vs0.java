// default package

import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vs0 extends ii0 {
    public static volatile vs0[] b = new vs0[4];
    public final LongSparseLongArray a;

    public vs0(int i) {
        super(i);
        this.a = new LongSparseLongArray();
    }

    public static vs0 b(int i) {
        vs0 vs0Var;
        vs0 vs0Var2 = b[i];
        if (vs0Var2 != null) {
            return vs0Var2;
        }
        synchronized (qs0.class) {
            vs0Var = b[i];
            if (vs0Var == null) {
                vs0[] vs0VarArr = b;
                vs0 vs0Var3 = new vs0(i);
                vs0VarArr[i] = vs0Var3;
                vs0Var = vs0Var3;
            }
        }
        return vs0Var;
    }

    public final void a(long j, long j2, g4c g4cVar) {
        this.a.get(j2, 0L);
        getNotificationCenter().k(q28.Z5, new us0(j, g4cVar));
        HashSet hashSet = nz0.e1;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                nz0 nz0Var = (nz0) it.next();
                z4f z4fVar = nz0Var.A0;
                if (z4fVar != null && z4fVar.g == 5) {
                    long j3 = z4fVar.b;
                    if (j3 == j || j3 == 0) {
                        TLObject tLObject = z4fVar.q;
                        if ((tLObject instanceof TLRPC.TL_webViewResultUrl) && ((TLRPC.TL_webViewResultUrl) tLObject).query_id == j2) {
                            nz0Var.m(false);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, long j2, long j3, boolean z) {
        e R;
        if (LaunchActivity.N1 == null || (R = LaunchActivity.R()) == null) {
            return;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        if (!z) {
            if (k5h.b(this.currentAccount, j2) || getMessagesController().Y3.contains(Long.valueOf(j2))) {
                c(j, j2, j3, true);
                return;
            } else {
                dl.n(R, b2, new ts0(this, j, j2, j3), new wd((byte) 10));
                return;
            }
        }
        this.a.put(j3, j2);
        e R2 = LaunchActivity.R();
        z4f b3 = z4f.b(this.currentAccount, j, j2, null, null, 5, 0, 0L, null, false, null, null, 0, false, false);
        b3.d = j3;
        nz0 nz0Var = new nz0(LaunchActivity.N1, null);
        nz0Var.B(false);
        nz0Var.F0 = true;
        nz0Var.p0 = LaunchActivity.N1;
        nz0Var.x(R2, b3);
        nz0Var.show();
    }
}
