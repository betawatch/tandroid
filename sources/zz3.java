// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class zz3 extends EditTextBoldCursor {
    public final Canvas Q1;
    public final TextPaint R1;
    public final Paint S1;
    public Bitmap T1;
    public boolean U1;
    public int V1;
    public float W1;
    public int X1;
    public final f13 Y1;
    public RectF[] Z1;
    public RectF a2;
    public boolean b2;
    public float c2;
    public boolean d2;
    public int[] e2;
    public long f2;
    public int g2;
    public Paint h2;
    private final Path i2;
    public final RectF j2;
    public final RectF k2;

    public zz3(Context context) {
        super(context);
        this.Q1 = new Canvas();
        TextPaint textPaint = new TextPaint(1);
        this.R1 = textPaint;
        this.S1 = new Paint(1);
        this.Y1 = new f13();
        this.g2 = TLObject.FLAG_31;
        this.i2 = new Path();
        this.j2 = new RectF();
        this.k2 = new RectF();
        this.V1 = 0;
        setInputType(getInputType() | 655360);
        this.U1 = true;
        this.b2 = true;
        setFrameRoundRadius(cm.M(16.0f));
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    private void setFrameRoundRadius(float f) {
        if (Math.abs(this.c2 - f) > 0.1f) {
            this.c2 = f;
            this.S1.setPathEffect(new CornerPathEffect(f));
        }
    }

    public final boolean B(long j) {
        this.f2 = j;
        if (this.e2 == null) {
            return false;
        }
        int C = C(j);
        if (C < 0) {
            C = -1;
        } else if (j - this.e2[(C << 2) + 2] < 240) {
            C = -2;
        }
        if (C == this.g2 && C != -2) {
            return false;
        }
        this.g2 = C;
        invalidate();
        return true;
    }

    public final int C(long j) {
        int i;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int i4 = i3;
            i = i2;
            i2 = i4;
            if ((i2 << 2) + 3 >= this.e2.length || r4[r2 + 2] > j) {
                break;
            }
            i3 = i2 + 1;
        }
        return i;
    }

    public final boolean D(Layout layout, int i, RectF rectF) {
        int[] iArr = this.e2;
        int i2 = i << 2;
        int i3 = iArr[i2];
        int i4 = iArr[i2 + 1];
        if (i3 >= 0 && i3 < i4 && i4 <= layout.getText().length()) {
            this.i2.rewind();
            layout.getSelectionPath(i3, i4, this.i2);
            this.i2.computeBounds(rectF, false);
            if (!rectF.isEmpty()) {
                Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
                float lineBaseline = layout.getLineBaseline(layout.getLineForOffset(i3));
                float textSize = getTextSize() * 0.14f;
                rectF.set(rectF.left - textSize, ((fontMetrics.ascent * 0.86f) + lineBaseline) - textSize, rectF.right + textSize, xv2.i(fontMetrics.descent, 0.9f, lineBaseline, textSize));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0457  */
    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int C;
        float f;
        float f2;
        Paint paint;
        boolean z;
        RectF rectF;
        int i = 0;
        if (this.T1 != null && this.V1 != 0) {
            boolean z2 = this.U1;
            TextPaint textPaint = this.R1;
            if (z2) {
                int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                int measuredHeight = getMeasuredHeight();
                Editable text = getText();
                Bitmap bitmap = this.T1;
                Canvas canvas2 = this.Q1;
                canvas2.setBitmap(bitmap);
                canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                float f3 = this.W1;
                if (f3 <= 0.0f) {
                    f3 = (float) Math.ceil(getTextSize() / 11.5f);
                }
                textPaint.setStrokeWidth(f3);
                textPaint.setColor(this.V1);
                textPaint.setTextSize(getTextSize());
                textPaint.setTypeface(getTypeface());
                textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                if (getLayout() != null) {
                    alignment = getLayout().getAlignment();
                }
                StaticLayout staticLayout = new StaticLayout(text, textPaint, measuredWidth, alignment, 1.0f, 0.0f, true);
                canvas2.save();
                canvas2.translate(getPaddingLeft(), ((((measuredHeight - getPaddingTop()) - getPaddingBottom()) - staticLayout.getHeight()) / 2.0f) + getPaddingTop());
                staticLayout.draw(canvas2);
                canvas2.restore();
                this.U1 = false;
            }
            canvas.drawBitmap(this.T1, 0.0f, 0.0f, textPaint);
        }
        float f4 = 1.0f;
        if (this.X1 != 0) {
            canvas.save();
            canvas.translate(getPaddingLeft(), getPaddingTop());
            int i2 = this.X1;
            Paint paint2 = this.S1;
            paint2.setColor(i2);
            Layout layout = getLayout();
            if (layout == null) {
                super.onDraw(canvas);
                return;
            }
            RectF[] rectFArr = this.Z1;
            if (rectFArr == null || rectFArr.length != layout.getLineCount()) {
                this.Z1 = new RectF[layout.getLineCount()];
                this.b2 = true;
            }
            if (this.b2) {
                this.b2 = false;
                for (int i3 = 0; i3 < layout.getLineCount(); i3++) {
                    RectF[] rectFArr2 = this.Z1;
                    if (rectFArr2[i3] == null) {
                        rectFArr2[i3] = new RectF();
                    }
                    this.Z1[i3].set(layout.getLineLeft(i3), layout.getLineTop(i3), layout.getLineRight(i3), layout.getLineBottom(i3));
                    float width = this.Z1[i3].width();
                    float M = cm.M(1.0f);
                    RectF[] rectFArr3 = this.Z1;
                    if (width > M) {
                        rectFArr3[i3].inset(this.d2 ? (-getTextSize()) * 0.26f : (-getTextSize()) / 3.0f, 0.0f);
                        RectF rectF2 = this.Z1[i3];
                        rectF2.top = cm.O(1.2f) + rectF2.top;
                        RectF rectF3 = this.Z1[i3];
                        rectF3.bottom = cm.O(1.0f) + rectF3.bottom;
                        this.Z1[i3].left = Math.max(getScrollX() - getPaddingLeft(), this.Z1[i3].left);
                        this.Z1[i3].right = Math.min((getWidth() + getScrollX()) - getPaddingLeft(), this.Z1[i3].right);
                    } else {
                        RectF rectF4 = rectFArr3[i3];
                        rectF4.left = rectF4.right;
                    }
                    if (this.d2 && this.Z1[i3].width() > 0.0f) {
                        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
                        float lineBaseline = layout.getLineBaseline(i3);
                        float textSize = getTextSize() * 0.26f;
                        this.Z1[i3].top = Math.max(-getPaddingTop(), ((fontMetrics.ascent * 0.86f) + lineBaseline) - textSize);
                        this.Z1[i3].bottom = Math.min(getHeight() - getPaddingTop(), (fontMetrics.descent * 0.9f) + lineBaseline + textSize);
                    }
                    if (i3 > 0) {
                        int i4 = i3 - 1;
                        if (this.Z1[i4].width() > 0.0f) {
                            RectF[] rectFArr4 = this.Z1;
                            rectFArr4[i4].bottom = rectFArr4[i3].top;
                        }
                    }
                }
                RectF rectF5 = this.a2;
                if (rectF5 == null) {
                    rectF5 = new RectF();
                    this.a2 = rectF5;
                }
                rectF5.left = getMeasuredWidth();
                this.a2.top = getMeasuredHeight();
                RectF rectF6 = this.a2;
                rectF6.bottom = 0.0f;
                rectF6.right = 0.0f;
                int i5 = 0;
                while (true) {
                    int length = this.Z1.length;
                    rectF = this.a2;
                    if (i5 >= length) {
                        break;
                    }
                    rectF.left = Math.min(rectF.left, getPaddingLeft() + this.Z1[i5].left);
                    RectF rectF7 = this.a2;
                    rectF7.top = Math.min(rectF7.top, getPaddingTop() + this.Z1[i5].top);
                    RectF rectF8 = this.a2;
                    rectF8.right = Math.max(rectF8.right, getPaddingLeft() + this.Z1[i5].right);
                    RectF rectF9 = this.a2;
                    rectF9.bottom = Math.max(rectF9.bottom, getPaddingTop() + this.Z1[i5].bottom);
                    i5++;
                }
                float measuredWidth2 = getMeasuredWidth();
                RectF rectF10 = this.a2;
                rectF.right = measuredWidth2 - rectF10.right;
                rectF10.bottom = getMeasuredHeight() - this.a2.bottom;
            }
            f13 f13Var = this.Y1;
            f13Var.rewind();
            float textSize2 = getTextSize() / 3.0f;
            float f5 = 1.5f * textSize2;
            int i6 = 1;
            while (true) {
                RectF[] rectFArr5 = this.Z1;
                if (i6 >= rectFArr5.length) {
                    break;
                }
                RectF rectF11 = rectFArr5[i6 - 1];
                RectF rectF12 = rectFArr5[i6];
                if (rectF11.width() >= cm.M(1.0f) && rectF12.width() >= cm.M(1.0f)) {
                    if (Math.abs(rectF11.left - rectF12.left) < f5) {
                        float min = Math.min(rectF12.left, rectF11.left);
                        rectF11.left = min;
                        rectF12.left = min;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Math.abs(rectF11.right - rectF12.right) < f5) {
                        float max = Math.max(rectF12.right, rectF11.right);
                        rectF11.right = max;
                        rectF12.right = max;
                        z = true;
                    }
                    if (z) {
                        for (int i7 = i6; i7 >= 1; i7--) {
                            RectF[] rectFArr6 = this.Z1;
                            RectF rectF13 = rectFArr6[i7 - 1];
                            RectF rectF14 = rectFArr6[i7];
                            if (rectF13.width() >= cm.M(1.0f) && rectF14.width() >= cm.M(1.0f)) {
                                if (Math.abs(rectF13.left - rectF14.left) < f5) {
                                    float min2 = Math.min(rectF14.left, rectF13.left);
                                    rectF13.left = min2;
                                    rectF14.left = min2;
                                }
                                if (Math.abs(rectF13.right - rectF14.right) < f5) {
                                    float max2 = Math.max(rectF14.right, rectF13.right);
                                    rectF13.right = max2;
                                    rectF14.right = max2;
                                }
                            }
                        }
                    }
                }
                i6++;
            }
            while (true) {
                RectF[] rectFArr7 = this.Z1;
                if (i >= rectFArr7.length) {
                    break;
                }
                if (rectFArr7[i].width() != 0.0f) {
                    f13Var.addRect(this.Z1[i], Path.Direction.CW);
                }
                i++;
            }
            f13Var.a();
            setFrameRoundRadius(textSize2);
            canvas.drawPath(f13Var, paint2);
            canvas.restore();
        } else {
            this.a2 = null;
        }
        Layout layout2 = getLayout();
        if (this.e2 != null && layout2 != null && (C = C(this.f2)) >= 0) {
            RectF rectF15 = this.j2;
            if (D(layout2, C, rectF15)) {
                long j = this.f2 - this.e2[(C << 2) + 2];
                if (C > 0) {
                    RectF rectF16 = this.k2;
                    if (D(layout2, C - 1, rectF16) && Math.abs(rectF16.centerY() - rectF15.centerY()) < 1.0f) {
                        if (j < 240) {
                            float interpolation = i83.h.getInterpolation(j / 240.0f);
                            rectF15.set(cm.U1(rectF16.left, rectF15.left, interpolation), cm.U1(rectF16.top, rectF15.top, interpolation), cm.U1(rectF16.right, rectF15.right, interpolation), cm.U1(rectF16.bottom, rectF15.bottom, interpolation));
                            f = 1.0f - (((float) Math.sin(interpolation * 3.141592653589793d)) * 0.2f);
                            float f6 = f4;
                            f4 = f;
                            f2 = f6;
                            paint = this.h2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.h2 = paint;
                            }
                            paint.setColor(j6c.p1(f2 * 0.3f, getCurrentTextColor()));
                            float textSize3 = getTextSize() * 0.25f;
                            canvas.save();
                            canvas.translate(getPaddingLeft(), getPaddingTop());
                            canvas.scale(f4, f4, rectF15.centerX(), rectF15.centerY());
                            canvas.drawRoundRect(rectF15, textSize3, textSize3, this.h2);
                            canvas.restore();
                        } else {
                            f2 = 1.0f;
                            paint = this.h2;
                            if (paint == null) {
                            }
                            paint.setColor(j6c.p1(f2 * 0.3f, getCurrentTextColor()));
                            float textSize32 = getTextSize() * 0.25f;
                            canvas.save();
                            canvas.translate(getPaddingLeft(), getPaddingTop());
                            canvas.scale(f4, f4, rectF15.centerX(), rectF15.centerY());
                            canvas.drawRoundRect(rectF15, textSize32, textSize32, this.h2);
                            canvas.restore();
                        }
                    }
                }
                f4 = i83.h.getInterpolation(Math.min(1.0f, j / 220.0f));
                f = 0.75f + (f4 * 0.25f);
                float f62 = f4;
                f4 = f;
                f2 = f62;
                paint = this.h2;
                if (paint == null) {
                }
                paint.setColor(j6c.p1(f2 * 0.3f, getCurrentTextColor()));
                float textSize322 = getTextSize() * 0.25f;
                canvas.save();
                canvas.translate(getPaddingLeft(), getPaddingTop());
                canvas.scale(f4, f4, rectF15.centerX(), rectF15.centerY());
                canvas.drawRoundRect(rectF15, textSize322, textSize322, this.h2);
                canvas.restore();
            }
        }
        super.onDraw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (i != i3) {
            this.b2 = true;
            invalidate();
        }
    }

    @Override // pz3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            this.T1 = null;
            return;
        }
        this.U1 = true;
        this.b2 = true;
        Bitmap bitmap = this.T1;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.T1 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        this.U1 = true;
        this.b2 = true;
    }

    public void setFrameColor(int i) {
        int i2 = this.X1;
        if (i2 == 0 && i != 0) {
            setPadding(cm.M(19.0f), cm.M(7.0f), cm.M(19.0f), cm.M(7.0f));
            setCursorColor(-1);
        } else if (i2 != 0 && i == 0) {
            setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
            setCursorColor(-1);
        }
        this.X1 = i;
        if (i != 0) {
            float B = cm.B(i);
            if (B == 0.0f) {
                B = Color.red(this.X1) / 255.0f;
            }
            if (B > 0.87d) {
                setTextColor(-16777216);
            } else {
                setTextColor(-1);
            }
            this.b2 = true;
        }
        this.U1 = true;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        super.setGravity(i);
        this.U1 = true;
        this.b2 = true;
        invalidate();
    }

    public void setSpokenWords(int[] iArr) {
        if (this.e2 == iArr) {
            return;
        }
        this.e2 = iArr;
        this.g2 = TLObject.FLAG_31;
        invalidate();
    }

    public void setStrokeColor(int i) {
        this.V1 = i;
        this.U1 = true;
        invalidate();
    }

    public void setStrokeWidth(float f) {
        this.W1 = f;
        this.U1 = true;
        invalidate();
    }

    public void setTallFrame(boolean z) {
        if (this.d2 == z) {
            return;
        }
        this.d2 = z;
        this.b2 = true;
        invalidate();
    }
}
