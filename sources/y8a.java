// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y8a implements rf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ rxb c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ jaa e;

    public y8a(jaa jaaVar, int i, Context context, rxb rxbVar, Integer num) {
        this.e = jaaVar;
        this.a = i;
        this.b = context;
        this.c = rxbVar;
        this.d = num;
    }

    @Override // rf9
    public final void e() {
        jaa jaaVar = this.e;
        if (jaaVar.T0 != null) {
            jaaVar.U0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(jaaVar.V0, 0.0f);
            ofFloat.addUpdateListener(new b29(this, (byte) 28));
            ofFloat.addListener(new w09((Object) this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
        }
    }

    @Override // rf9
    public final boolean g(float f, float f2, int i, View view) {
        jaa jaaVar = this.e;
        int i2 = jaaVar.W;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && jaaVar.i1 && (view instanceof r9a)) {
            if (i3 == 1 || i3 == 8) {
                jaaVar.k();
                try {
                    jaaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                r9a r9aVar = (r9a) view;
                if (!r9aVar.s && !wkc.h(i2).p()) {
                    bn bnVar = r9aVar.e;
                    TLRPC.Document document = bnVar.document;
                    if (document == null) {
                        document = qm.e(i2, bnVar.documentId);
                    }
                    jaaVar.o(r9aVar, Long.valueOf(r9aVar.e.documentId), document, r9aVar.w, null);
                    return true;
                }
                jaaVar.T0 = r9aVar;
                jaaVar.V0 = 0.0f;
                jaaVar.U0 = false;
                if (r9aVar.s) {
                    jaaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) my6.d0(i2).r.get(jaaVar.T0.y.f);
                    if (tL_availableReaction != null) {
                        jaaVar.W0.Z(qt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", jaaVar.T0.y, 0);
                    }
                } else {
                    jaaVar.setBigReactionAnimatedEmoji(new qm(4, i2, jaaVar.T0.e.documentId));
                }
                jaaVar.i0.invalidate();
                jaaVar.l();
                return true;
            }
            r9a r9aVar2 = (r9a) view;
            if (r9aVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = r9aVar2.w;
                x8a x8aVar = new x8a(this, this.b, jaaVar.V1, jaaVar, r9aVar2, this.c, view, tL_starGiftUnique);
                jaaVar.Y0 = x8aVar;
                x8aVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // rf9
    public final void h(float f) {
    }
}
