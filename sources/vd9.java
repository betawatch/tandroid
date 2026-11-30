// default package

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vd9 {
    public final RenderNode a;
    public final o31 b;
    public final oib c = new oib();
    public long d = 0;
    public int e;
    public int f;

    public vd9(RenderNode renderNode, o31 o31Var) {
        this.a = renderNode;
        this.b = o31Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        RecordingCanvas recordingCanvas;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        oib oibVar = this.c;
        oibVar.a = 0L;
        int i = 0;
        oibVar.b = false;
        o31 o31Var = this.b;
        boolean z = o31Var.b;
        ol6 ol6Var = (ol6) o31Var.c;
        int themedColor = ol6Var.getThemedColor(xrb.d6);
        RectF rectF = ol6Var.Z;
        oibVar.a(themedColor);
        oibVar.b(qia.f());
        SparseArray sparseArray = ol6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((fmc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && xmc.c(view, ol6Var.b, rectF) && rectF.right > 0.0f && rectF.left < ol6Var.fragmentView.getMeasuredWidth()) {
                nl6 nl6Var = (nl6) eVar;
                if ((z ? nl6Var.j() : nl6Var.z()) != null) {
                    oibVar.c(rectF.left);
                    oibVar.c(rectF.top);
                    oibVar.a(eVar.getClassGuid());
                }
            }
        }
        long j = oibVar.b ? -1L : oibVar.a;
        boolean z2 = (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) ? false : true;
        this.e = width;
        this.f = height;
        this.d = j;
        if (z2) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = ol6Var.fragmentView;
            SparseArray sparseArray2 = ol6Var.a;
            RectF rectF2 = ol6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = ol6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(ol6Var.getThemedColor(xrb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((fmc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && xmc.c(view3, ol6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < ol6Var.fragmentView.getMeasuredWidth()) {
                    nl6 nl6Var2 = (nl6) eVar2;
                    j15 j2 = z ? nl6Var2.j() : nl6Var2.z();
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
