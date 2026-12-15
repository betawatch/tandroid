// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class zbd extends Layout {
    public final ybd a;

    public zbd(ybd ybdVar) {
        super(ybdVar.a, acd.b, Math.max(1, ybdVar.d), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f);
        this.a = ybdVar;
    }

    @Override // android.text.Layout
    public final int getBottomPadding() {
        return 0;
    }

    @Override // android.text.Layout
    public final int getEllipsisCount(int i) {
        return 0;
    }

    @Override // android.text.Layout
    public final int getEllipsisStart(int i) {
        return 0;
    }

    @Override // android.text.Layout
    public final boolean getLineContainsTab(int i) {
        return false;
    }

    @Override // android.text.Layout
    public final int getLineCount() {
        return this.a.g.length;
    }

    @Override // android.text.Layout
    public final int getLineDescent(int i) {
        return 0;
    }

    @Override // android.text.Layout
    public final Layout.Directions getLineDirections(int i) {
        return null;
    }

    @Override // android.text.Layout
    public final int getLineForOffset(int i) {
        int i2 = 0;
        while (true) {
            ybd ybdVar = this.a;
            if (i2 >= ybdVar.g.length) {
                return r2.length - 1;
            }
            int i3 = i2 + 1;
            if (i < ybdVar.e[i3]) {
                return i2;
            }
            i2 = i3;
        }
    }

    @Override // android.text.Layout
    public final float getLineLeft(int i) {
        return this.a.g[Math.max(0, Math.min(i, r1.length - 1))][0];
    }

    @Override // android.text.Layout
    public final float getLineMax(int i) {
        return getLineRight(i);
    }

    @Override // android.text.Layout
    public final float getLineRight(int i) {
        return this.a.g[Math.max(0, Math.min(i, r1.length - 1))][r1.length - 1];
    }

    @Override // android.text.Layout
    public final int getLineStart(int i) {
        ybd ybdVar = this.a;
        return ybdVar.e[Math.max(0, Math.min(i, ybdVar.g.length))];
    }

    @Override // android.text.Layout
    public final int getLineTop(int i) {
        ybd ybdVar = this.a;
        return ybdVar.f[Math.max(0, Math.min(i, ybdVar.g.length))];
    }

    @Override // android.text.Layout
    public final float getLineWidth(int i) {
        return getLineRight(i) - getLineLeft(i);
    }

    @Override // android.text.Layout
    public final int getOffsetForHorizontal(int i, float f) {
        ybd ybdVar = this.a;
        int max = Math.max(0, Math.min(i, ybdVar.g.length - 1));
        float[] fArr = ybdVar.g[max];
        int[] iArr = ybdVar.e;
        int i2 = iArr[max + 1] - iArr[max];
        int i3 = 0;
        for (int i4 = 0; i4 <= i2 && i4 < fArr.length; i4++) {
            if (i4 < i2) {
                int i5 = i4 + 1;
                if (f >= (fArr[i4] + fArr[i5]) / 2.0f) {
                    i3 = i5;
                }
            }
        }
        if (i3 == i2 && i2 > 0 && max < r1.length - 1 && Character.isWhitespace(ybdVar.a.charAt((iArr[max] + i2) - 1))) {
            i3--;
        }
        return iArr[max] + i3;
    }

    @Override // android.text.Layout
    public final int getParagraphDirection(int i) {
        return 1;
    }

    @Override // android.text.Layout
    public final float getPrimaryHorizontal(int i) {
        int lineForOffset = getLineForOffset(i);
        ybd ybdVar = this.a;
        return ybdVar.g[lineForOffset][Math.max(0, Math.min(i - ybdVar.e[lineForOffset], r1.length - 1))];
    }

    @Override // android.text.Layout
    public final float getSecondaryHorizontal(int i) {
        return getPrimaryHorizontal(i);
    }

    @Override // android.text.Layout
    public final void getSelectionPath(int i, int i2, Path path) {
        Path path2;
        path.reset();
        if (i != i2) {
            if (i2 < i) {
                i2 = i;
                i = i2;
            }
            int lineForOffset = getLineForOffset(i);
            int lineForOffset2 = getLineForOffset(i2);
            int i3 = lineForOffset;
            while (i3 <= lineForOffset2) {
                float primaryHorizontal = i3 == lineForOffset ? getPrimaryHorizontal(i) : getLineLeft(i3);
                float primaryHorizontal2 = i3 == lineForOffset2 ? getPrimaryHorizontal(i2) : getLineRight(i3);
                if (primaryHorizontal2 > primaryHorizontal) {
                    path2 = path;
                    path2.addRect(primaryHorizontal, getLineTop(i3), primaryHorizontal2, getLineTop(i3 + 1), Path.Direction.CW);
                } else {
                    path2 = path;
                }
                i3++;
                path = path2;
            }
        }
    }

    @Override // android.text.Layout
    public final int getTopPadding() {
        return 0;
    }

    @Override // android.text.Layout
    public final boolean isRtlCharAt(int i) {
        return false;
    }

    @Override // android.text.Layout
    public final void draw(Canvas canvas, Path path, Paint paint, int i) {
    }

    @Override // android.text.Layout
    public final void draw(Canvas canvas) {
    }
}
