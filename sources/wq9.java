// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wq9 {
    public final RenderNode a;
    public final l61 b;
    public final txb c = new txb();
    public long d = 0;
    public int e;
    public int f;

    public wq9(RenderNode renderNode, l61 l61Var) {
        this.a = renderNode;
        this.b = l61Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        txb txbVar = this.c;
        txbVar.a = 0L;
        int i = 0;
        txbVar.b = false;
        l61 l61Var = this.b;
        boolean z = l61Var.b;
        pw6 pw6Var = (pw6) l61Var.c;
        int themedColor = pw6Var.getThemedColor(d7c.X5);
        RectF rectF = pw6Var.c0;
        txbVar.a(themedColor);
        txbVar.b(xwa.f());
        SparseArray sparseArray = pw6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((z3d) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && r4d.c(view, pw6Var.b, rectF) && rectF.right > 0.0f && rectF.left < pw6Var.fragmentView.getMeasuredWidth()) {
                ow6 ow6Var = (ow6) eVar;
                if ((z ? ow6Var.k() : ow6Var.F()) != null) {
                    txbVar.c(rectF.left);
                    txbVar.c(rectF.top);
                    txbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = txbVar.b ? -1L : txbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = pw6Var.fragmentView;
            SparseArray sparseArray2 = pw6Var.a;
            RectF rectF2 = pw6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = pw6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(pw6Var.getThemedColor(d7c.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((z3d) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && r4d.c(view3, pw6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < pw6Var.fragmentView.getMeasuredWidth()) {
                    ow6 ow6Var2 = (ow6) eVar2;
                    jb5 k = z ? ow6Var2.k() : ow6Var2.F();
                    if (k != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k.h(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
                        recordingCanvas.restore();
                        i++;
                        beginRecording = recordingCanvas;
                    }
                }
                recordingCanvas = beginRecording;
                i++;
                beginRecording = recordingCanvas;
            }
            this.a.endRecording();
        }
    }
}
