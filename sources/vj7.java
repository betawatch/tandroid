// default package

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vj7 {
    public static int q = 10;
    public int a;
    public String b;
    public int d;
    public volatile int e;
    public int f;
    public int g;
    public int m;
    public boolean n;
    public final int o;
    public boolean p;
    public ArrayList c = new ArrayList();
    public ArrayList h = new ArrayList();
    public ArrayList i = new ArrayList();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public vj7() {
        int i = q;
        q = i + 1;
        this.o = i;
    }

    public final boolean a(k5 k5Var, long j) {
        TLRPC.Dialog dialog = (TLRPC.Dialog) pk7.u1(k5Var.a).T.f(j);
        if (dialog == null) {
            return false;
        }
        return b(k5Var, j, dialog, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if ((r13 instanceof org.telegram.tgnet.TLRPC.TL_dialogCommunity ? r3.V0(r13) == 0 && !r13.unread_mark && r13.unread_mentions_count == 0 : !r3.u2(r13)) == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(k5 k5Var, long j, TLRPC.Dialog dialog, boolean z) {
        TLRPC.Chat M0;
        int i = k5Var.a;
        if (!pk7.u1(i).E2(j) && !this.i.contains(Long.valueOf(j))) {
            if (!this.h.contains(Long.valueOf(j))) {
                if (dialog.folder_id == 0 || (this.g & 128) == 0) {
                    pk7 u1 = pk7.u1(i);
                    yx2 r = yx2.r(i);
                    if ((this.g & 32) == 0 || !u1.r2(dialog.id, 0L, null) || dialog.unread_mentions_count != 0) {
                        if (!z && (this.g & 64) != 0) {
                        }
                        if (j > 0) {
                            TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
                            if (Z1 != null) {
                                if (!Z1.bot) {
                                }
                            }
                        } else if (j < 0 && (M0 = u1.M0(Long.valueOf(-j))) != null) {
                            if (bf2.Y(M0)) {
                                int i2 = this.g;
                                int i3 = pk7.x5;
                                if ((i2 & i3) == i3) {
                                }
                            } else if (bf2.X(i, M0) || (!bf2.T(M0) || M0.megagroup ? (this.g & 4) == 0 : (this.g & 8) == 0)) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean c() {
        int i = this.g;
        int i2 = pk7.w5;
        return (i & 512) > 0;
    }

    public final boolean d() {
        return this.a == 0;
    }

    public final boolean e() {
        if (!c()) {
            return false;
        }
        int i = this.g;
        int i2 = pk7.w5;
        return (i & 1024) > 0;
    }
}
