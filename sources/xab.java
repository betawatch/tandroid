// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xab extends LinearLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pcb b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xab(pcb pcbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pcbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                if (pcbVar.a3.c(0)) {
                    break;
                }
                break;
            case 1:
                if (pcbVar.a3.c(1)) {
                    break;
                }
                break;
            case 2:
                if (pcbVar.a3.c(2)) {
                    break;
                }
                break;
            default:
                if (pcbVar.a3.c(3)) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
