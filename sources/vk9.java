// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vk9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static vk9 b(String str) {
        if (str == null) {
            str = "";
        }
        vk9 vk9Var = new vk9();
        if (!str.startsWith("animated_")) {
            vk9Var.f = str;
            vk9Var.h = str.hashCode();
            return vk9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            vk9Var.g = parseLong;
            vk9Var.h = parseLong;
            return vk9Var;
        } catch (Exception unused) {
            vk9Var.f = str;
            vk9Var.h = str.hashCode();
            return vk9Var;
        }
    }

    public static vk9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        vk9 vk9Var = new vk9();
        vk9Var.f = tL_availableReaction.reaction;
        vk9Var.h = r3.hashCode();
        return vk9Var;
    }

    public static vk9 d(TLRPC.Reaction reaction) {
        vk9 vk9Var = new vk9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            vk9Var.a = true;
            return vk9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            vk9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            vk9Var.h = r3.hashCode();
            return vk9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            vk9Var.g = j;
            vk9Var.h = j;
        }
        return vk9Var;
    }

    public static vk9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        vk9 vk9Var = new vk9();
        vk9Var.b = true;
        long j = tL_availableEffect.id;
        vk9Var.c = j;
        vk9Var.e = tL_availableEffect.effect_animation_id == 0;
        vk9Var.g = tL_availableEffect.effect_sticker_id;
        vk9Var.h = j;
        vk9Var.d = tL_availableEffect.premium_required;
        vk9Var.f = tL_availableEffect.emoticon;
        return vk9Var;
    }

    public final vk9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = ug7.V(rm.e(ztc.w0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vk9.class == obj.getClass()) {
            vk9 vk9Var = (vk9) obj;
            if (this.g == vk9Var.g && Objects.equals(this.f, vk9Var.f)) {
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
        if (j != 0 && (e = rm.e(ztc.w0, j)) != null) {
            return ug7.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return y40.k(sb, this.f, "}");
    }
}
