// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zab extends Drawable {
    public final int a;
    public final int b;
    public final em[] c;
    public final boolean e;
    public int d = rt7.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public zab(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new em[min];
        if (!arrayList.isEmpty()) {
            e97.I2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = em.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(ld2 ld2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(ld2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        em[] emVarArr = this.c;
        if (emVarArr.length == arrayList.size()) {
            for (int i = 0; i < emVarArr.length; i++) {
                TLRPC.Document document = emVarArr[i].e;
                if ((document == null ? 0L : document.id) == ((TLRPC.Document) arrayList.get(i)).id) {
                }
            }
            return true;
        }
        return false;
    }

    public final void c() {
        this.g = false;
    }

    public final void d() {
        this.g = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        em emVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (pl.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (pl.M(48.0f) / 2.0f);
        int M = pl.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = pl.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, pl.M(48.0f) + centerX, pl.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    em[] emVarArr = this.c;
                    if (i4 < emVarArr.length && (emVar = emVarArr[i4]) != null) {
                        emVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        emVarArr[i4].setAlpha(this.d);
                        emVarArr[i4].setColorFilter(this.e ? lvb.w3 : lvb.v3);
                        emVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pl.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d = i;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
