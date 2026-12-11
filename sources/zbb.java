// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zbb extends Drawable {
    public final int a;
    public final int b;
    public final pm[] c;
    public final boolean e;
    public int d = ru7.d4;
    public final RectF f = new RectF();
    public boolean g = false;

    public zbb(int i, ArrayList arrayList, boolean z) {
        this.e = z;
        int max = (int) Math.max(1.0d, Math.sqrt(arrayList.size()));
        this.a = max;
        int min = Math.min(max * max, arrayList.size());
        this.b = min;
        this.c = new pm[min];
        if (!arrayList.isEmpty()) {
            ca7.I2((TLRPC.Document) arrayList.get(0));
        }
        int i2 = max < 2 ? 1 : 0;
        for (int i3 = 0; i3 < this.b; i3++) {
            this.c[i3] = pm.l(i, i2, (TLRPC.Document) arrayList.get(i3));
        }
    }

    public final void a(td2 td2Var) {
        for (int i = 0; i < this.b; i++) {
            this.c[i].o(td2Var);
        }
    }

    public final boolean b(ArrayList arrayList) {
        pm[] pmVarArr = this.c;
        if (pmVarArr.length == arrayList.size()) {
            for (int i = 0; i < pmVarArr.length; i++) {
                TLRPC.Document document = pmVarArr[i].e;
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
        pm pmVar;
        if (this.d <= 0) {
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        float centerX = rectF.centerX() - (am.M(48.0f) / 2.0f);
        float centerY = rectF.centerY() - (am.M(48.0f) / 2.0f);
        int M = am.M(48.0f);
        int i = this.a;
        float f = M / i;
        float M2 = am.M(48.0f) / i;
        canvas.save();
        canvas.clipRect(centerX, centerY, am.M(48.0f) + centerX, am.M(48.0f) + centerY);
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = (i2 * i) + i3;
                if (i4 >= 0) {
                    pm[] pmVarArr = this.c;
                    if (i4 < pmVarArr.length && (pmVar = pmVarArr[i4]) != null) {
                        pmVar.setBounds((int) ((i3 * f) + centerX), (int) ((i2 * M2) + centerY), (int) (((i3 + 1) * f) + centerX), (int) (((i2 + 1) * M2) + centerY));
                        pmVarArr[i4].setAlpha(this.d);
                        pmVarArr[i4].setColorFilter(this.e ? jwb.w3 : jwb.v3);
                        pmVarArr[i4].draw(canvas);
                    }
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return am.M(48.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return am.M(48.0f);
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
