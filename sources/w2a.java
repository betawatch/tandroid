// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w2a implements l99 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ wqb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ g4a e;

    public w2a(g4a g4aVar, int i, Context context, wqb wqbVar, Integer num) {
        this.e = g4aVar;
        this.a = i;
        this.b = context;
        this.c = wqbVar;
        this.d = num;
    }

    @Override // l99
    public final void g() {
        g4a g4aVar = this.e;
        if (g4aVar.T0 != null) {
            g4aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(g4aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new o69(this, (byte) 19));
            ofFloat.addListener(new z89((Object) this, (byte) 8));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(r53.f);
            ofFloat.start();
        }
    }

    @Override // l99
    public final boolean h(float f, float f2, int i, View view) {
        g4a g4aVar = this.e;
        int i2 = g4aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && g4aVar.i1 && (view instanceof p3a)) {
            if (i3 == 1 || i3 == 8) {
                g4aVar.k();
                try {
                    g4aVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                p3a p3aVar = (p3a) view;
                if (!p3aVar.s && !aec.h(i2).p()) {
                    hn hnVar = p3aVar.e;
                    TLRPC.Document document = hnVar.document;
                    if (document == null) {
                        document = wm.e(i2, hnVar.documentId);
                    }
                    g4aVar.o(p3aVar, Long.valueOf(p3aVar.e.documentId), document, p3aVar.w, null);
                    return true;
                }
                g4aVar.T0 = p3aVar;
                g4aVar.V0 = 0.0f;
                g4aVar.U0 = false;
                if (p3aVar.s) {
                    g4aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i2).r.get(g4aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        g4aVar.W0.Z(ep5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", g4aVar.T0.y, 0);
                    }
                } else {
                    g4aVar.setBigReactionAnimatedEmoji(new wm(4, i2, g4aVar.T0.e.documentId));
                }
                g4aVar.i0.invalidate();
                g4aVar.l();
                return true;
            }
            p3a p3aVar2 = (p3a) view;
            if (p3aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = p3aVar2.w;
                v2a v2aVar = new v2a(this, this.b, g4aVar.V1, g4aVar, p3aVar2, this.c, view, tL_starGiftUnique);
                g4aVar.Y0 = v2aVar;
                v2aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // l99
    public final void i(float f) {
    }
}
