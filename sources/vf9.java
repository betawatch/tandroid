// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vf9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static vf9 b(String str) {
        if (str == null) {
            str = "";
        }
        vf9 vf9Var = new vf9();
        if (!str.startsWith("animated_")) {
            vf9Var.f = str;
            vf9Var.h = str.hashCode();
            return vf9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            vf9Var.g = parseLong;
            vf9Var.h = parseLong;
            return vf9Var;
        } catch (Exception unused) {
            vf9Var.f = str;
            vf9Var.h = str.hashCode();
            return vf9Var;
        }
    }

    public static vf9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        vf9 vf9Var = new vf9();
        vf9Var.f = tL_availableReaction.reaction;
        vf9Var.h = r3.hashCode();
        return vf9Var;
    }

    public static vf9 d(TLRPC.Reaction reaction) {
        vf9 vf9Var = new vf9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            vf9Var.a = true;
            return vf9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            vf9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            vf9Var.h = r3.hashCode();
            return vf9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            vf9Var.g = j;
            vf9Var.h = j;
        }
        return vf9Var;
    }

    public static vf9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        vf9 vf9Var = new vf9();
        vf9Var.b = true;
        long j = tL_availableEffect.id;
        vf9Var.c = j;
        vf9Var.e = tL_availableEffect.effect_animation_id == 0;
        vf9Var.g = tL_availableEffect.effect_sticker_id;
        vf9Var.h = j;
        vf9Var.d = tL_availableEffect.premium_required;
        vf9Var.f = tL_availableEffect.emoticon;
        return vf9Var;
    }

    public final vf9 a() {
        String W;
        long j = this.g;
        return (j == 0 || (W = fc7.W(qm.e(znc.t0, j), null, null)) == null) ? this : b(W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vf9.class == obj.getClass()) {
            vf9 vf9Var = (vf9) obj;
            if (this.g == vf9Var.g && Objects.equals(this.f, vf9Var.f)) {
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
        if (j != 0 && (e = qm.e(znc.t0, j)) != null) {
            return fc7.W(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return o40.l(sb, this.f, "}");
    }
}
