// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ze9 {
    public final RenderNode a;
    public final z31 b;
    public final tjb c = new tjb();
    public long d = 0;
    public int e;
    public int f;

    public ze9(RenderNode renderNode, z31 z31Var) {
        this.a = renderNode;
        this.b = z31Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        tjb tjbVar = this.c;
        tjbVar.a = 0L;
        int i = 0;
        tjbVar.b = false;
        z31 z31Var = this.b;
        boolean z = z31Var.b;
        mm6 mm6Var = (mm6) z31Var.c;
        int themedColor = mm6Var.getThemedColor(ctb.d6);
        RectF rectF = mm6Var.Z;
        tjbVar.a(themedColor);
        tjbVar.b(vja.f());
        SparseArray sparseArray = mm6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((inc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && aoc.c(view, mm6Var.b, rectF) && rectF.right > 0.0f && rectF.left < mm6Var.fragmentView.getMeasuredWidth()) {
                lm6 lm6Var = (lm6) eVar;
                if ((z ? lm6Var.j() : lm6Var.A()) != null) {
                    tjbVar.c(rectF.left);
                    tjbVar.c(rectF.top);
                    tjbVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = tjbVar.b ? -1L : tjbVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = mm6Var.fragmentView;
            SparseArray sparseArray2 = mm6Var.a;
            RectF rectF2 = mm6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = mm6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(mm6Var.getThemedColor(ctb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((inc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && aoc.c(view3, mm6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < mm6Var.fragmentView.getMeasuredWidth()) {
                    lm6 lm6Var2 = (lm6) eVar2;
                    h25 j2 = z ? lm6Var2.j() : lm6Var2.A();
                    if (j2 != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        j2.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
