// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xb0 extends FrameLayout {
    public final yoa a;
    public final df0 b;
    public final Switch c;
    public final vh2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public xb0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        yoa yoaVar = new yoa(context);
        this.a = yoaVar;
        op7.i(yoaVar);
        asb.W(yoaVar, brb.G6, null);
        yoaVar.setTextSize(16);
        yoaVar.setTypeface(hm.o());
        yoaVar.setMaxLines(1);
        yoaVar.setMaxLines(1);
        yoaVar.setGravity(dve.y() | 16);
        addView(yoaVar, dve.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setAspectFit(true);
        df0Var.setLayerNum(1);
        addView(df0Var, dve.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            vh2 vh2Var = new vh2(26, null, context);
            this.d = vh2Var;
            vh2Var.setDrawUnchecked(false);
            vh2Var.b(-1, -1, brb.h7);
            vh2Var.setDrawBackgroundAsArc(-1);
            addView(vh2Var, dve.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(brb.M6, brb.N6, brb.Q6, brb.R6);
            addView(r14, dve.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(brb.L0(false));
        addView(view, dve.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_availableReaction tL_availableReaction, boolean z, int i) {
        TLRPC.TL_availableReaction tL_availableReaction2 = this.f;
        boolean z2 = tL_availableReaction2 != null && tL_availableReaction.reaction.equals(tL_availableReaction2.reaction);
        this.f = tL_availableReaction;
        String str = tL_availableReaction.title;
        yoa yoaVar = this.a;
        yoaVar.l(b10.f(yoaVar, str, false, null, 0), false);
        this.b.o(ep5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", sq3.f(tL_availableReaction.static_icon, brb.a7, 1.0f, null), tL_availableReaction);
        boolean z3 = this.h && tL_availableReaction.premium && !aec.h(i).p();
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
            asb.x(this, drawable, brb.Li, null, PorterDuff.Mode.MULTIPLY);
            yoaVar.i(drawable);
        } else {
            yoaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            vh2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float strokeWidth = brb.j0.getStrokeWidth();
        int L = hm.L(81.0f);
        int i = 0;
        if (nd6.a0) {
            i = L;
            L = 0;
        }
        canvas.drawLine(getPaddingLeft() + L, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, brb.j0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        vh2 vh2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (vh2Var != null) {
                z = vh2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (vh2Var != null) {
                z = vh2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (brb.j0.getStrokeWidth() + hm.L(58.0f)), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        vh2 vh2Var = this.d;
        if (vh2Var != null) {
            vh2Var.a(z, false);
        }
    }
}
