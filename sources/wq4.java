// default package

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wq4 extends FrameLayout {
    public final io a;
    public final io b;

    public wq4(Context context) {
        super(context);
        io ioVar = new io(context, true, true, false);
        this.a = ioVar;
        ioVar.setTextSize(bm.M(15.0f));
        ioVar.setTypeface(bm.o());
        int i = nwb.L6;
        lxb.U(ioVar, i, null);
        ioVar.setGravity(kh6.a0 ? 5 : 3);
        addView(ioVar, k1f.d(-1, 20.0f, (kh6.a0 ? 5 : 3) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        io ioVar2 = new io(context, true, true, true);
        this.b = ioVar2;
        ioVar2.b(0.45f, 250L, t63.h);
        ioVar2.setTextSize(bm.M(15.0f));
        lxb.U(ioVar2, i, null);
        ioVar2.setGravity(kh6.a0 ? 3 : 5);
        addView(ioVar2, k1f.d(-2, 20.0f, (kh6.a0 ? 3 : 5) | 80, 21.0f, 15.0f, 21.0f, 2.0f));
        WeakHashMap weakHashMap = aqc.a;
        new opc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(String str, Runnable runnable) {
        boolean z = !kh6.a0;
        io ioVar = this.b;
        ioVar.c(str, z, true);
        ioVar.setOnClickListener(new ln3(runnable, (byte) 3));
    }

    public final void b(String str, boolean z) {
        boolean z2;
        io ioVar = this.a;
        if (z) {
            ioVar.a();
            if (!kh6.a0) {
                z2 = true;
                ioVar.c(str, z2, true);
            }
        }
        z2 = false;
        ioVar.c(str, z2, true);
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
