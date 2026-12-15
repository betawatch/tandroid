// default package

import android.graphics.Canvas;
import android.graphics.Picture;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wad extends xad {
    public final Picture e;
    public boolean f;

    public wad(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.e = new Picture();
    }

    @Override // xad
    public final Canvas a() {
        this.f = true;
        return this.e.beginRecording(Math.max(1, this.c - this.a), Math.max(1, this.d - this.b));
    }

    @Override // xad
    public final void b() {
        if (this.f) {
            d();
        }
    }

    @Override // xad
    public final void c(Canvas canvas, float f) {
        Canvas canvas2;
        int save;
        if (this.f || f <= 0.0f) {
            return;
        }
        int i = this.b;
        int i2 = this.a;
        if (f < 1.0f) {
            canvas2 = canvas;
            save = canvas2.saveLayerAlpha(i2, i, this.c, this.d, Math.round(f * 255.0f));
        } else {
            canvas2 = canvas;
            save = canvas2.save();
        }
        canvas2.translate(i2, i);
        canvas2.drawPicture(this.e);
        canvas2.restoreToCount(save);
    }

    @Override // xad
    public final void d() {
        this.e.endRecording();
        this.f = false;
    }
}
