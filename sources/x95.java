// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class x95 {
    public final RenderNode e;
    public final RenderNode f;
    public final RenderNode g;
    public final RenderNode h;
    public final RenderNode i;
    public ColorMatrixColorFilter j;
    public int k;
    public int l;
    public int m;
    public int n;
    public byte o;
    public byte p;
    public float s;
    public float t;
    public int u;
    public int v;
    public int w;
    public int x;
    public final RectF a = new RectF();
    public final Rect b = new Rect();
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public int q = 1;
    public final RectF r = new RectF();

    public x95(int i) {
        ay1.l();
        RenderNode renderNode = new RenderNode("cap-" + i);
        this.e = renderNode;
        renderNode.setUseCompositingLayer(true, null);
        ay1.l();
        RenderNode renderNode2 = new RenderNode("glass-" + i);
        this.f = renderNode2;
        renderNode2.setRenderEffect(m00.o());
        ay1.l();
        this.g = new RenderNode("glass-frosted-" + i);
        ay1.l();
        RenderNode renderNode3 = new RenderNode("filtered-" + i);
        this.h = renderNode3;
        renderNode3.setRenderEffect(RenderEffect.createColorFilterEffect(z95.v));
        ay1.l();
        this.i = new RenderNode("frosted-filtered-" + i);
    }

    public final RenderNode a(int i) {
        int F = j19.F(i);
        if (F == 0) {
            return this.e;
        }
        if (F == 1) {
            return this.f;
        }
        if (F == 2) {
            return this.g;
        }
        if (F == 3) {
            return this.i;
        }
        wo6.j("Unknown source index: ".concat(rl4.A(i)));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, int i2, int i3) {
        if (this.o != i) {
            this.o = i;
            float O = cn.O(7.0f);
            float max = O <= 0.0f ? 0.0f : Math.max(0.0f, ((((O * 0.57735f) + 0.5f) / i) - 0.5f) / 0.57735f);
            this.s = max;
            this.e.setRenderEffect(RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP));
        }
        if (this.p != i2) {
            this.p = i2;
            float O2 = cn.O(36.0f);
            float max2 = O2 > 0.0f ? Math.max(0.0f, ((((O2 * 0.57735f) + 0.5f) / i2) - 0.5f) / 0.57735f) : 0.0f;
            this.t = max2;
            RenderNode renderNode = this.g;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            renderNode.setRenderEffect(RenderEffect.createBlurEffect(max2, max2, tileMode));
            RenderNode renderNode2 = this.i;
            float f = this.t;
            renderNode2.setRenderEffect(RenderEffect.createBlurEffect(f, f, tileMode));
        }
        this.q = i3;
    }

    public final void c(ColorMatrixColorFilter colorMatrixColorFilter) {
        if (this.j != colorMatrixColorFilter) {
            this.j = colorMatrixColorFilter;
            RenderNode renderNode = this.h;
            if (colorMatrixColorFilter == null) {
                colorMatrixColorFilter = z95.v;
            }
            renderNode.setRenderEffect(RenderEffect.createColorFilterEffect(colorMatrixColorFilter));
        }
    }
}
