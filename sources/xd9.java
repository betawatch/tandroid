// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xd9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static xd9 b(String str) {
        if (str == null) {
            str = "";
        }
        xd9 xd9Var = new xd9();
        if (!str.startsWith("animated_")) {
            xd9Var.f = str;
            xd9Var.h = str.hashCode();
            return xd9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            xd9Var.g = parseLong;
            xd9Var.h = parseLong;
            return xd9Var;
        } catch (Exception unused) {
            xd9Var.f = str;
            xd9Var.h = str.hashCode();
            return xd9Var;
        }
    }

    public static xd9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        xd9 xd9Var = new xd9();
        xd9Var.f = tL_availableReaction.reaction;
        xd9Var.h = r3.hashCode();
        return xd9Var;
    }

    public static xd9 d(TLRPC.Reaction reaction) {
        xd9 xd9Var = new xd9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            xd9Var.a = true;
            return xd9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            xd9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            xd9Var.h = r3.hashCode();
            return xd9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            xd9Var.g = j;
            xd9Var.h = j;
        }
        return xd9Var;
    }

    public static xd9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        xd9 xd9Var = new xd9();
        xd9Var.b = true;
        long j = tL_availableEffect.id;
        xd9Var.c = j;
        xd9Var.e = tL_availableEffect.effect_animation_id == 0;
        xd9Var.g = tL_availableEffect.effect_sticker_id;
        xd9Var.h = j;
        xd9Var.d = tL_availableEffect.premium_required;
        xd9Var.f = tL_availableEffect.emoticon;
        return xd9Var;
    }

    public final xd9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = ab7.V(qm.e(dlc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xd9.class == obj.getClass()) {
            xd9 xd9Var = (xd9) obj;
            if (this.g == xd9Var.g && Objects.equals(this.f, xd9Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(TLRPC.Reaction reaction) {
        return reaction instanceof TLRPC.TL_reactionEmoji ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, this.f) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == this.g;
    }

    public final TLRPC.Reaction g() {
        if (this.a) {
            return new TLRPC.TL_reactionPaid();
        }
        if (this.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = this.f;
            return tL_reactionEmoji;
        }
        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
        tL_reactionCustomEmoji.document_id = this.g;
        return tL_reactionCustomEmoji;
    }

    public final int hashCode() {
        return Objects.hash(this.f, Long.valueOf(this.g));
    }

    public final String toString() {
        TLRPC.Document e;
        if (!TextUtils.isEmpty(this.f)) {
            return this.f;
        }
        long j = this.g;
        if (j != 0 && (e = qm.e(dlc.t0, j)) != null) {
            return ab7.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return o40.l(sb, this.f, "}");
    }
}
