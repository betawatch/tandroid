// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vk3 {
    public long a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;
    public int f;
    public Integer g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public float l;
    public boolean m;
    public int n;
    public boolean o = false;
    public long p;
    public final /* synthetic */ yk3 q;

    public vk3(yk3 yk3Var) {
        this.q = yk3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x010c, code lost:
    
        if (ep7.s1(r2).m4.e(-r1.K0) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014b, code lost:
    
        if (android.text.TextUtils.isEmpty(r5.message) != false) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ff  */
    /* JADX WARN: Type inference failed for: r5v11, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        Integer num;
        int i;
        long j;
        boolean z;
        boolean z2;
        TLRPC.DraftMessage T;
        ?? r5;
        boolean z3;
        boolean B;
        boolean z4;
        int topicId;
        int topicId2;
        int topicId3;
        int topicId4;
        yk3 yk3Var = this.q;
        int i2 = yk3Var.I0;
        TLRPC.Dialog dialog = (TLRPC.Dialog) ep7.s1(i2).W.f(yk3Var.K0);
        if (dialog == null) {
            if (yk3Var.m1 == 3) {
                long j2 = this.a;
                long j3 = yk3Var.K0;
                if (j2 != j3) {
                    this.a = j3;
                    return true;
                }
            }
            return false;
        }
        ug7 ug7Var = yk3Var.i1;
        int hashCode = ug7Var == null ? 0 : yk3Var.i1.hashCode() + ug7Var.f1();
        long j4 = dialog.read_inbox_max_id + (dialog.read_outbox_max_id << 8) + ((dialog.unread_count + (dialog.unread_mark ? -1 : 0)) << 16) + (dialog.unread_reactions_count > 0 ? 262144 : 0) + (dialog.unread_mentions_count > 0 ? TLObject.FLAG_19 : 0) + (dialog.unread_poll_votes_count > 0 ? TLObject.FLAG_21 : 0);
        if (yk3Var.W()) {
            ep7.s1(i2).m4.h(-yk3Var.K0);
            int[] iArr = khc.w;
            if (iArr[2] > 0) {
                j4 |= 1048576;
            }
            if (iArr[4] > 0) {
                j4 |= 4194304;
            }
        }
        if (!yk3Var.W() && (yk3Var.Q0 || yk3Var.S)) {
            ep7 s1 = ep7.s1(i2);
            long j5 = yk3Var.K0;
            topicId3 = yk3Var.getTopicId();
            if (!TextUtils.isEmpty(s1.C1(j5, topicId3, true))) {
                ep7 s12 = ep7.s1(i2);
                long j6 = yk3Var.K0;
                topicId4 = yk3Var.getTopicId();
                num = s12.D1(j6, topicId4);
                int measuredWidth = yk3Var.getMeasuredWidth() + (yk3Var.getMeasuredHeight() << 16);
                if (yk3Var.W()) {
                    ArrayList l = ep7.s1(i2).m4.l(-yk3Var.K0);
                    i = l == null ? -1 : l.size();
                    if (i == -1) {
                    }
                    if (!yk3Var.S) {
                        j = j4;
                        z = false;
                        if (yk3Var.Q0) {
                            z2 = l47.d0(i2).U(yk3Var.K0, 0L) != null;
                            T = !z2 ? l47.d0(i2).T(yk3Var.K0, 0L) : null;
                            if (T == null) {
                            }
                            TLRPC.Chat chat = yk3Var.j2;
                            if (chat == null) {
                            }
                            B = ep7.s1(i2).o4.B(yk3Var.K0);
                            if (this.h != measuredWidth) {
                            }
                            if (this.a != yk3Var.K0) {
                            }
                            if (num != null) {
                            }
                            this.a = yk3Var.K0;
                            this.b = hashCode;
                            this.d = dialog.isFolder;
                            this.e = j;
                            this.g = num;
                            this.h = measuredWidth;
                            this.f = r5;
                            this.i = i;
                            this.j = yk3Var.D3;
                            this.k = z3;
                            this.c = B;
                            return true;
                        }
                        z2 = false;
                        T = null;
                        if (T == null) {
                        }
                        TLRPC.Chat chat2 = yk3Var.j2;
                        if (chat2 == null) {
                        }
                        B = ep7.s1(i2).o4.B(yk3Var.K0);
                        if (this.h != measuredWidth) {
                        }
                        if (this.a != yk3Var.K0) {
                        }
                        if (num != null) {
                        }
                        this.a = yk3Var.K0;
                        this.b = hashCode;
                        this.d = dialog.isFolder;
                        this.e = j;
                        this.g = num;
                        this.h = measuredWidth;
                        this.f = r5;
                        this.i = i;
                        this.j = yk3Var.D3;
                        this.k = z3;
                        this.c = B;
                        return true;
                    }
                    l47 d0 = l47.d0(i2);
                    long j7 = yk3Var.K0;
                    topicId = yk3Var.getTopicId();
                    z = false;
                    z2 = d0.U(j7, (long) topicId) != null;
                    if (z2) {
                        j = j4;
                        T = null;
                    } else {
                        l47 d02 = l47.d0(i2);
                        long j8 = yk3Var.K0;
                        topicId2 = yk3Var.getTopicId();
                        j = j4;
                        T = d02.T(j8, topicId2);
                    }
                    if (T != null) {
                    }
                    if (T == null) {
                        r5 = z;
                    } else {
                        int hashCode2 = T.message.hashCode();
                        TLRPC.InputReplyTo inputReplyTo = T.reply_to;
                        r5 = (inputReplyTo != null ? inputReplyTo.reply_to_msg_id << 16 : z) + hashCode2;
                    }
                    TLRPC.Chat chat22 = yk3Var.j2;
                    z3 = (chat22 == null && chat22.call_active && chat22.call_not_empty) ? true : z;
                    B = ep7.s1(i2).o4.B(yk3Var.K0);
                    if (this.h != measuredWidth && this.b == hashCode && this.c == B && this.a == yk3Var.K0 && this.d == dialog.isFolder && this.e == j && Objects.equals(this.g, num) && this.i == i && r5 == this.f && this.j == yk3Var.D3 && this.k == z3 && yk3Var.n2 == z2) {
                        return z;
                    }
                    if (this.a != yk3Var.K0) {
                        this.l = num == null ? 0.0f : 1.0f;
                        this.o = z;
                    } else if (!Objects.equals(this.g, num) || this.o) {
                        if (this.o) {
                            if (this.b != hashCode) {
                                z4 = false;
                                this.o = false;
                                if (this.b == hashCode) {
                                    this.m = z4;
                                } else {
                                    this.m = true;
                                }
                            }
                        } else if (num == null) {
                            this.o = true;
                            this.p = System.currentTimeMillis();
                        }
                        z4 = false;
                        if (this.b == hashCode) {
                        }
                    }
                    if (num != null) {
                        this.n = num.intValue();
                    }
                    this.a = yk3Var.K0;
                    this.b = hashCode;
                    this.d = dialog.isFolder;
                    this.e = j;
                    this.g = num;
                    this.h = measuredWidth;
                    this.f = r5;
                    this.i = i;
                    this.j = yk3Var.D3;
                    this.k = z3;
                    this.c = B;
                    return true;
                }
                i = 0;
                if (!yk3Var.S) {
                }
            }
        }
        num = null;
        int measuredWidth2 = yk3Var.getMeasuredWidth() + (yk3Var.getMeasuredHeight() << 16);
        if (yk3Var.W()) {
        }
        i = 0;
        if (!yk3Var.S) {
        }
    }

    public final void b() {
        boolean z = this.o;
        yk3 yk3Var = this.q;
        if (z) {
            if (System.currentTimeMillis() - this.p > 100) {
                this.o = false;
            }
            yk3Var.invalidate();
            return;
        }
        Integer num = this.g;
        if (num != null && yk3Var.i3 != null) {
            float f = this.l;
            if (f != 1.0f) {
                this.l = f + 0.08f;
                yk3Var.invalidate();
                this.l = Utilities.i(this.l, 1.0f, 0.0f);
            }
        }
        if (num == null) {
            float f2 = this.l;
            if (f2 != 0.0f) {
                this.l = f2 - 0.08f;
                yk3Var.invalidate();
            }
        }
        this.l = Utilities.i(this.l, 1.0f, 0.0f);
    }
}
