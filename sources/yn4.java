// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yn4 extends FrameLayout {
    public final xo a;
    public final xo b;

    public yn4(Context context) {
        super(context);
        xo xoVar = new xo(context, true, true, false);
        this.a = xoVar;
        xoVar.setTextSize(pm.M(15.0f));
        xoVar.setTypeface(pm.o());
        int i = eve.F6;
        fwe.U(xoVar, i, null);
        xoVar.setGravity(md6.a0 ? 5 : 3);
        addView(xoVar, f2i.d(-1, 20.0f, (md6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        xo xoVar2 = new xo(context, true, true, true);
        this.b = xoVar2;
        xoVar2.b(0.45f, 250L, q33.h);
        xoVar2.setTextSize(pm.M(15.0f));
        fwe.U(xoVar2, i, null);
        xoVar2.setGravity(md6.a0 ? 3 : 5);
        addView(xoVar2, f2i.d(-2, 20.0f, (md6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = eqf.a;
        new spf(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !md6.a0;
        xo xoVar = this.b;
        xoVar.c(str, z, true);
        xoVar.setOnClickListener(new ll3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        xo xoVar = this.a;
        if (z) {
            xoVar.a();
            if (!md6.a0) {
                z2 = true;
                xoVar.c(str, z2, true);
            }
        }
        z2 = false;
        xoVar.c(str, z2, true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setText(this.a.getText());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}
