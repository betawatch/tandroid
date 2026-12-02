// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class wfb extends neb {
    public final fa9 J;
    public final vfb K;
    public final z89 L;
    public final ImageReceiver M;
    public final tm N;
    public final tn O;
    public boolean P;

    public wfb(Context context, peb pebVar, TL_stories.TL_mediaAreaSuggestedReaction tL_mediaAreaSuggestedReaction, wx3 wx3Var) {
        super(context, pebVar, tL_mediaAreaSuggestedReaction);
        TLRPC.TL_availableReaction tL_availableReaction;
        ArrayList arrayList;
        vfb vfbVar = new vfb(this);
        this.K = vfbVar;
        z89 z89Var = new z89(this);
        this.L = z89Var;
        this.M = new ImageReceiver(this);
        this.N = new tm(this);
        this.O = new tn(false, false, false);
        fa9 d = fa9.d(tL_mediaAreaSuggestedReaction.reaction);
        this.J = d;
        if (tL_mediaAreaSuggestedReaction.flipped) {
            vfbVar.b(true, false);
        }
        vfbVar.c(getScaleX());
        z89Var.e(d);
        wx3Var.getClass();
        String str = d.f;
        str = str == null ? t87.U(dm.e(wx3Var.b, d.g)) : str;
        if (str != null && (arrayList = (ArrayList) wx3Var.e.get(str)) != null && !arrayList.isEmpty()) {
            int min = Math.min(1, arrayList.size());
            for (int i = 0; i < min; i++) {
                wx3Var.m((TLRPC.Document) arrayList.get(i));
            }
        }
        if (this.J.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) hw6.d0(ygc.t0).r.get(this.J.f)) != null) {
            this.M.d0(dr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", null, "webp", tL_availableReaction, 1);
        }
        tn tnVar = this.O;
        tnVar.b = 17;
        tnVar.x(ol.o1("fonts/rcondensedbold.ttf"));
        this.O.w(ol.M(18.0f));
        this.O.N = ol.q.x;
        if (tL_mediaAreaSuggestedReaction.dark) {
            this.K.a();
            this.O.u(-1);
        }
    }

    @Override // neb
    public final void a(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        vfb vfbVar = this.K;
        vfbVar.setBounds(0, 0, measuredWidth, measuredHeight);
        vfbVar.draw(canvas);
        float measuredWidth2 = ((int) (getMeasuredWidth() * 0.61f)) / 2.0f;
        float centerX = vfbVar.getBounds().centerX() - measuredWidth2;
        float centerY = vfbVar.getBounds().centerY() - measuredWidth2;
        float centerX2 = vfbVar.getBounds().centerX() + measuredWidth2;
        float centerY2 = vfbVar.getBounds().centerY() + measuredWidth2;
        float height = (vfbVar.getBounds().height() * 0.427f) + vfbVar.getBounds().top;
        float f = height - measuredWidth2;
        float f2 = height + measuredWidth2;
        float e = this.N.e(false, this.P ? 1.0f : 0.0f);
        Rect rect = ol.Q;
        rect.set((int) centerX, (int) ol.S1(centerY, f, e), (int) centerX2, (int) ol.S1(centerY2, f2, e));
        int i = vfbVar.a == 1 ? -1 : -16777216;
        z89 z89Var = this.L;
        z89Var.d(i);
        z89Var.c(rect);
        z89Var.a(canvas);
        float height2 = (vfbVar.getBounds().height() * 0.839f) + vfbVar.getBounds().top;
        tn tnVar = this.O;
        tnVar.setBounds(vfbVar.getBounds().left, (int) (height2 - ol.M(10.0f)), vfbVar.getBounds().right, (int) (ol.M(10.0f) + height2));
        canvas.save();
        canvas.scale(e, e, vfbVar.getBounds().centerX(), height2);
        tnVar.draw(canvas);
        canvas.restore();
    }

    public final void c(TL_stories.StoryViews storyViews, boolean z) {
        tm tmVar = this.N;
        if (storyViews != null) {
            for (int i = 0; i < storyViews.reactions.size(); i++) {
                if (ia9.c(storyViews.reactions.get(i).reaction, this.J)) {
                    boolean z2 = z && this.P;
                    this.P = storyViews.reactions.get(i).count > 0;
                    this.O.t(ol.p0(storyViews.reactions.get(i).count, 0), z2, true);
                    if (z) {
                        return;
                    }
                    tmVar.e(true, this.P ? 1.0f : 0.0f);
                    return;
                }
            }
        }
        this.P = false;
        invalidate();
        if (z) {
            return;
        }
        tmVar.e(true, this.P ? 1.0f : 0.0f);
    }

    public dm getAnimatedEmojiDrawable() {
        return this.L.b;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.b(true);
        this.M.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.b(false);
        this.M.K();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.O.w(Math.min(ol.M(18.0f), getMeasuredHeight() * 0.156f));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        if (getScaleX() != f) {
            this.K.c(f);
            super.setScaleX(f);
        }
    }
}
