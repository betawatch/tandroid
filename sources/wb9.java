// default package

import android.text.TextUtils;
import j$.util.Objects;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wb9 {
    public boolean a;
    public boolean b;
    public long c;
    public boolean d;
    public boolean e;
    public String f;
    public long g;
    public long h;

    public static wb9 b(String str) {
        if (str == null) {
            str = "";
        }
        wb9 wb9Var = new wb9();
        if (!str.startsWith("animated_")) {
            wb9Var.f = str;
            wb9Var.h = str.hashCode();
            return wb9Var;
        }
        try {
            long parseLong = Long.parseLong(str.substring(9));
            wb9Var.g = parseLong;
            wb9Var.h = parseLong;
            return wb9Var;
        } catch (Exception unused) {
            wb9Var.f = str;
            wb9Var.h = str.hashCode();
            return wb9Var;
        }
    }

    public static wb9 c(TLRPC.TL_availableReaction tL_availableReaction) {
        wb9 wb9Var = new wb9();
        wb9Var.f = tL_availableReaction.reaction;
        wb9Var.h = r3.hashCode();
        return wb9Var;
    }

    public static wb9 d(TLRPC.Reaction reaction) {
        wb9 wb9Var = new wb9();
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            wb9Var.a = true;
            return wb9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionEmoji) {
            wb9Var.f = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
            wb9Var.h = r3.hashCode();
            return wb9Var;
        }
        if (reaction instanceof TLRPC.TL_reactionCustomEmoji) {
            long j = ((TLRPC.TL_reactionCustomEmoji) reaction).document_id;
            wb9Var.g = j;
            wb9Var.h = j;
        }
        return wb9Var;
    }

    public static wb9 e(TLRPC.TL_availableEffect tL_availableEffect) {
        wb9 wb9Var = new wb9();
        wb9Var.b = true;
        long j = tL_availableEffect.id;
        wb9Var.c = j;
        wb9Var.e = tL_availableEffect.effect_animation_id == 0;
        wb9Var.g = tL_availableEffect.effect_sticker_id;
        wb9Var.h = j;
        wb9Var.d = tL_availableEffect.premium_required;
        wb9Var.f = tL_availableEffect.emoticon;
        return wb9Var;
    }

    public final wb9 a() {
        String V;
        long j = this.g;
        return (j == 0 || (V = k97.V(jm.e(uic.t0, j), null, null)) == null) ? this : b(V);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wb9.class == obj.getClass()) {
            wb9 wb9Var = (wb9) obj;
            if (this.g == wb9Var.g && Objects.equals(this.f, wb9Var.f)) {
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
        if (j != 0 && (e = jm.e(uic.t0, j)) != null) {
            return k97.V(e, null, null);
        }
        StringBuilder sb = new StringBuilder("VisibleReaction{");
        sb.append(this.g);
        sb.append(", ");
        return f10.k(sb, this.f, "}");
    }
}
