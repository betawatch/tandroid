// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class za2 extends xf0 {
    public final ya2 K;
    public final /* synthetic */ e L;
    public final /* synthetic */ boolean M;
    public final /* synthetic */ f6c N;
    public final /* synthetic */ db2 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za2(db2 db2Var, Context context, e eVar, boolean z, f6c f6cVar) {
        super(context);
        this.O = db2Var;
        this.L = eVar;
        this.M = z;
        this.N = f6cVar;
        this.K = new ya2(this);
    }

    @Override // xf0, android.view.View
    public final void onDraw(Canvas canvas) {
        long j;
        db2 db2Var = this.O;
        if (!db2Var.b || this.e != null) {
            super.onDraw(canvas);
            return;
        }
        ya2 ya2Var = this.K;
        ya2Var.F.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        ya2Var.a = true;
        ya2Var.v = true;
        ya2Var.J = this.N;
        Integer num = db2Var.c;
        if (num != null) {
            ya2Var.z = num.intValue();
        }
        zw1 zw1Var = db2Var.K;
        if (zw1Var != null) {
            j = zw1Var.a();
        } else {
            e eVar = this.L;
            j = eVar instanceof lic ? -((lic) eVar).a : 0L;
        }
        mob.h(j, canvas, this.a, ya2Var);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.M || !getImageReceiver().D()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        } else {
            accessibilityNodeInfo.setText(on6.M0(2131754793, null));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, on6.M0(2131747423, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.O.b && this.K.a(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
