// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v92 extends mf0 {
    public final u92 H;
    public final /* synthetic */ e I;
    public final /* synthetic */ boolean J;
    public final /* synthetic */ k0c K;
    public final /* synthetic */ z92 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(z92 z92Var, Context context, e eVar, boolean z, k0c k0cVar) {
        super(context);
        this.L = z92Var;
        this.I = eVar;
        this.J = z;
        this.K = k0cVar;
        this.H = new u92(this);
    }

    @Override // mf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        z92 z92Var = this.L;
        if (!z92Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        u92 u92Var = this.H;
        u92Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        u92Var.a = true;
        u92Var.v = true;
        u92Var.J = this.K;
        Integer num = z92Var.c;
        if (num != null) {
            u92Var.z = num.intValue();
        }
        zv1 zv1Var = z92Var.H;
        if (zv1Var != null) {
            j = zv1Var.a();
        } else {
            e eVar = this.I;
            j = eVar instanceof scc ? -((scc) eVar).a : 0L;
        }
        oib.h(j, canvas, this.a, u92Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.J || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(wi6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, wi6.M0(2131747410, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L.b && this.H.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
