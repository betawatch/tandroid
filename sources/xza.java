// default package

import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xza {
    public final long a;
    public final int b;

    public xza(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static xza a(int i, long j) {
        return new xza(j, i);
    }

    public static xza b(s67 s67Var) {
        if (s67Var == null) {
            return null;
        }
        TLRPC.Message message = s67Var.k;
        return (message == null || !(message.isThreadMessage || s67Var.k3()) || s67Var.k.fwd_from == null) ? new xza(s67.B0(s67Var.k), s67Var.e1()) : new xza(s67Var.Z0(), s67Var.k.fwd_from.saved_from_msg_id);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xza) {
            xza xzaVar = (xza) obj;
            if (xzaVar.a == this.a && xzaVar.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Integer.valueOf(this.b));
    }
}
