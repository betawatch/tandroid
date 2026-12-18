// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yga implements sm9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ f6c c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ iia e;

    public yga(iia iiaVar, int i, Context context, f6c f6cVar, Integer num) {
        this.e = iiaVar;
        this.a = i;
        this.b = context;
        this.c = f6cVar;
        this.d = num;
    }

    @Override // sm9
    public final void e() {
        iia iiaVar = this.e;
        if (iiaVar.W0 != null) {
            iiaVar.X0 = true;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(iiaVar.Y0, 0.0f);
            ofFloat.addUpdateListener(new v79(this, (byte) 29));
            ofFloat.addListener(new t79((Object) this, (byte) 15));
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(i83.f);
            ofFloat.start();
        }
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, View view) {
        iia iiaVar = this.e;
        int i2 = iiaVar.c0;
        int i3 = this.a;
        if (i3 != 11 && i3 != 13 && iiaVar.l1 && (view instanceof rha)) {
            if (i3 == 1 || i3 == 8) {
                iiaVar.j();
                try {
                    iiaVar.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                rha rhaVar = (rha) view;
                if (!rhaVar.r && !ztc.h(i2).p()) {
                    cn cnVar = rhaVar.e;
                    TLRPC.Document document = cnVar.document;
                    if (document == null) {
                        document = rm.e(i2, cnVar.documentId);
                    }
                    iiaVar.n(rhaVar, Long.valueOf(rhaVar.e.documentId), document, rhaVar.s, null);
                    return true;
                }
                iiaVar.W0 = rhaVar;
                iiaVar.Y0 = 0.0f;
                iiaVar.X0 = false;
                if (rhaVar.r) {
                    iiaVar.setBigReactionAnimatedEmoji(null);
                    TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i2).r.get(iiaVar.W0.x.f);
                    if (tL_availableReaction != null) {
                        iiaVar.Z0.Y(qy5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, null, 0L, "tgs", iiaVar.W0.x, 0);
                    }
                } else {
                    iiaVar.setBigReactionAnimatedEmoji(new rm(4, i2, iiaVar.W0.e.documentId));
                }
                iiaVar.l0.invalidate();
                iiaVar.k();
                return true;
            }
            rha rhaVar2 = (rha) view;
            if (rhaVar2.e != null && (i3 == 0 || i3 == 12 || i3 == 9 || i3 == 10)) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = rhaVar2.s;
                xga xgaVar = new xga(this, this.b, iiaVar.Y1, iiaVar, rhaVar2, this.c, view, tL_starGiftUnique);
                iiaVar.b1 = xgaVar;
                xgaVar.show();
                try {
                    view.performHapticFeedback(0, 1);
                } catch (Exception unused2) {
                }
                return true;
            }
        }
        return false;
    }

    @Override // sm9
    public final void j(float f) {
    }
}
