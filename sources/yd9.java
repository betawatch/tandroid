// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yd9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static yd9 b(String str) {
        if (str == null) {
            str = "";
        }
        yd9 yd9Var = new yd9();
        if (!str.startsWith("animated_")) {
            yd9Var.f = str;
            yd9Var.h = str.hashCode();
            return yd9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            yd9Var.g = parseLong;
            yd9Var.h = parseLong;
            return yd9Var;
        } catch (Exception unused) {
            yd9Var.f = str;
            yd9Var.h = str.hashCode();
            return yd9Var;
        }
    }

    public static yd9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        yd9 yd9Var = new yd9();
        yd9Var.f = tL_availableReaction.reaction;
        yd9Var.h = r3.hashCode();
        return yd9Var;
    }

    public static yd9 d(TLRPC.Reaction reaction) {
        yd9 yd9Var = new yd9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            yd9Var.a = true;
            return yd9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            yd9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            yd9Var.h = r3.hashCode();
            return yd9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            yd9Var.g = j;
            yd9Var.h = j;
        }
        return yd9Var;
    }

    public static yd9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        yd9 yd9Var = new yd9();
        yd9Var.b = true;
        long j = tL_availableEffect.id;
        yd9Var.c = j;
        yd9Var.e = tL_availableEffect.effect_animation_id == 0;
        yd9Var.g = tL_availableEffect.effect_sticker_id;
        yd9Var.h = j;
        yd9Var.d = tL_availableEffect.premium_required;
        yd9Var.f = tL_availableEffect.emoticon;
        return yd9Var;
    }

    public final yd9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = bb7.V(qm.e(glc.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yd9.class == obj.getClass()) {
            yd9 yd9Var = (yd9) obj;
            if (this.g == yd9Var.g && Objects.equals(this.f, yd9Var.f)) {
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
        if (j != 0 && (e = qm.e(glc.t0, j)) != null) {
            return bb7.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return o40.l(sb, this.f, "}");
    }
}
