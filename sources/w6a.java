// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w6a implements kd9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ hvb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ g8a e;

    public w6a(g8a g8aVar, int i, Context context, hvb hvbVar, Integer num) {
        this.e = g8aVar;
        this.a = i;
        this.b = context;
        this.c = hvbVar;
        this.d = num;
    }

    @Override // kd9
    public final boolean f(float f, float f2, int i, View view) {
        g8a g8aVar = this.e;
        int i2 = g8aVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && g8aVar.i1 && (view instanceof p7a)) {
            if (i3 == 1 || i3 == 8) {
                g8aVar.k();
                try {
                    g8aVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                p7a p7aVar = (p7a) view;
                if (!p7aVar.s && !nic.h(i2).p()) {
                    pm pmVar = p7aVar.e;
                    TLRPC.Document document = pmVar.document;
                    if (document == null) {
                        document = em.e(i2, pmVar.documentId);
                    }
                    g8aVar.o(p7aVar, Long.valueOf(p7aVar.e.documentId), document, p7aVar.w, null);
                    return true;
                }
                g8aVar.T0 = p7aVar;
                g8aVar.V0 = 0.0f;
                g8aVar.U0 = false;
                if (p7aVar.s) {
                    g8aVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sw6.d0(i2).r.get(g8aVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        g8aVar.W0.Z(lr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", g8aVar.T0.y, 0);
                    }
                } else {
                    g8aVar.setBigReactionAnimatedEmoji(new em(4, i2, g8aVar.T0.e.documentId));
                }
                g8aVar.i0.invalidate();
                g8aVar.l();
                return true;
            }
            p7a p7aVar2 = (p7a) view;
            if (p7aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = p7aVar2.w;
                v6a v6aVar = new v6a(this, this.b, g8aVar.V1, g8aVar, p7aVar2, this.c, view, tL_starGiftUnique);
                g8aVar.Y0 = v6aVar;
                v6aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // kd9
    public final void k() {
        g8a g8aVar = this.e;
        if (g8aVar.T0 != null) {
            g8aVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(g8aVar.V0, 0.0f);
            ofFloat.addUpdateListener(new e49(this, (byte) 25));
            ofFloat.addListener(new x49((Object) this, (byte) 12));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(j63.f);
            ofFloat.start();
        }
    }

    @Override // kd9
    public final void l(float f) {
    }
}
