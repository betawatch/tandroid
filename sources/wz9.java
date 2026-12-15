// default package

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wz9 implements b55, sm0 {
    public final RenderNode a;
    public final qn9 b;
    public boolean c;

    public wz9(qn9 qn9Var) {
        RenderNode renderNode = new RenderNode("rtmpStreamGlass");
        this.a = renderNode;
        this.b = qn9Var;
        float max = Math.max(0.0f, ((((bm.O(9.0f) * 0.57735f) + 0.5f) / 5.0f) - 0.5f) / 0.57735f);
        renderNode.setRenderEffect(RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP));
        renderNode.setPivotX(0.0f);
        renderNode.setPivotY(0.0f);
        renderNode.setScaleX(5.0f);
        renderNode.setScaleY(5.0f);
    }

    @Override // b55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        if (j45.f().a && canvas.isHardwareAccelerated()) {
            canvas.drawRenderNode(this.a);
        } else {
            canvas.drawColor(-14933463);
        }
        canvas.restore();
    }

    public final void a(int i, int i2) {
        if (this.c || i <= 0 || i2 <= 0 || !j45.f().a) {
            return;
        }
        int i3 = (i + 4) / 5;
        int i4 = (i2 + 4) / 5;
        this.a.setPosition(0, 0, i3, i4);
        this.c = true;
        RecordingCanvas beginRecording = this.a.beginRecording(i3, i4);
        try {
            beginRecording.scale(0.2f, 0.2f);
            this.b.k(beginRecording);
        } finally {
            this.a.endRecording();
            this.c = false;
        }
    }

    @Override // sm0
    public final rm0 b() {
        return new vz9(this);
    }

    @Override // sm0
    public final void c(rm0 rm0Var) {
    }
}
