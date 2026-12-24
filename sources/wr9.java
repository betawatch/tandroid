// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wr9 {
    public final RenderNode a;
    public final n61 b;
    public final zyb c = new zyb();
    public long d = 0;
    public int e;
    public int f;

    public wr9(RenderNode renderNode, n61 n61Var) {
        this.a = renderNode;
        this.b = n61Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        zyb zybVar = this.c;
        zybVar.a = 0L;
        int i = 0;
        zybVar.b = false;
        n61 n61Var = this.b;
        boolean z = n61Var.b;
        sw6 sw6Var = (sw6) n61Var.c;
        int themedColor = sw6Var.getThemedColor(l8c.X5);
        RectF rectF = sw6Var.c0;
        zybVar.a(themedColor);
        zybVar.b(yxa.f());
        SparseArray sparseArray = sw6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((k5d) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && c6d.c(view, sw6Var.b, rectF) && rectF.right > 0.0f && rectF.left < sw6Var.fragmentView.getMeasuredWidth()) {
                rw6 rw6Var = (rw6) eVar;
                if ((z ? rw6Var.k() : rw6Var.F()) != null) {
                    zybVar.c(rectF.left);
                    zybVar.c(rectF.top);
                    zybVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = zybVar.b ? -1L : zybVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = sw6Var.fragmentView;
            SparseArray sparseArray2 = sw6Var.a;
            RectF rectF2 = sw6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = sw6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(sw6Var.getThemedColor(l8c.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((k5d) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && c6d.c(view3, sw6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < sw6Var.fragmentView.getMeasuredWidth()) {
                    rw6 rw6Var2 = (rw6) eVar2;
                    lb5 k = z ? rw6Var2.k() : rw6Var2.F();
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
